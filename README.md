# 📚 Dự án Học Tập và Thực Hành (Learning & Practice Repository)

[![Status](https://img.shields.io/badge/Trạng%20thái-Học%20tập-blue.svg)](/)

Đây chỉ là repo học tập
---

## 📌 Triết lý Nhánh (Branching Policy)

**Nhánh `main` này chỉ được sử dụng để cung cấp thông tin chung về repository.**

### Quy tắc quan trọng:

1.  **Nhánh `main`:**
    * Chỉ chứa các file thông tin như `README.md` và `.gitignore`.
    * **Không chứa code thực thi, bài tập, hoặc bất kỳ công việc đang tiến hành nào.**

2.  **Bài tập & Thực hành:**
    * Mọi bài tập, dự án nhỏ, hoặc code thực hành cụ thể sẽ được thực hiện trên **các nhánh riêng biệt**.
    * **Cấu trúc đặt tên nhánh**
        * `Ex1` (Bài tập)

---

## 🛠 Hướng dẫn Khai thác Repository

Để xem hoặc thực hành một bài tập cụ thể, vui lòng chuyển sang nhánh tương ứng:

```bash
# Xem danh sách các nhánh bài tập
git branch -r

# Chuyển sang một bài tập cụ thể (Ví dụ: Bài tập về Vòng lặp)
git checkout ex3
