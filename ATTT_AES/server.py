#!/usr/bin/env python3
# server_with_input.py
import socketserver
import string
import random
from Crypto.Cipher import AES
from Crypto.Util.Padding import pad
import binascii
import getpass   # dùng để nhập flag mà không hiển thị trên console

# --------- Cấu hình (test local) ---------
HOST = "127.0.0.1"   # đổi nếu cần bind ra LAN
PORT = 8000
# -----------------------------------------

def ask_flag():
    """
    Yêu cầu người dùng nhập flag khi khởi động server.
    Sử dụng getpass để không in flag ra console.
    Nếu muốn hiện khi gõ, dùng input() thay getpass().
    """
    print("Nhập flag sẽ được sử dụng (không hiển thị khi gõ). Nhấn Enter khi xong.")
    f = getpass.getpass(prompt="Flag: ")
    # loại bỏ khoảng trắng đầu/cuối, đảm bảo là bytes
    return f.encode().strip()

def gen_secret_key(length=16):
    chars = string.ascii_letters + string.digits
    return ''.join(random.choice(chars) for _ in range(length)).encode()

def aes_ecb_encrypt(plaintext: bytes, key: bytes) -> bytes:
    cipher = AES.new(key, AES.MODE_ECB)
    return cipher.encrypt(pad(plaintext, AES.block_size))

class OracleHandler(socketserver.BaseRequestHandler):
    # lấy FLAG từ biến toàn cục khi server chạy
    def handle(self):
        secret_key = gen_secret_key(16)
        try:
            # Gửi flag đã mã hoá ngay khi kết nối
            flag_ct = aes_ecb_encrypt(FLAG, secret_key)
            self.request.sendall(b"Flag encrypt: " + binascii.hexlify(flag_ct) + b"\n")

            # Lặp: gửi prompt "encode: ", chờ payload (1 line), trả "Cipher: <hex>\n"
            while True:
                self.request.sendall(b"encode: ")
                data = self._recv_line()
                if data is None:
                    break  # client đóng
                payload = data  # bytes
                plaintext = payload + secret_key
                ct = aes_ecb_encrypt(plaintext, secret_key)
                self.request.sendall(b"Cipher: " + binascii.hexlify(ct) + b"\n")

        except Exception as e:
            try:
                self.request.sendall(b"Error: " + str(e).encode() + b"\n")
            except Exception:
                pass

    def _recv_line(self):
        data = b""
        while True:
            chunk = self.request.recv(1)
            if not chunk:
                return None
            if chunk == b"\n":
                return data
            if chunk == b"\r":
                continue
            data += chunk

if __name__ == "__main__":
    # Hỏi flag trước khi server bắt đầu accept kết nối
    FLAG = ask_flag()
    with socketserver.ThreadingTCPServer((HOST, PORT), OracleHandler) as server:
        print(f"Oracle server listening on {HOST}:{PORT} (flag đã được nhập).")
        server.serve_forever()
