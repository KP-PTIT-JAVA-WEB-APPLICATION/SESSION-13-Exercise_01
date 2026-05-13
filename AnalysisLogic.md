# Phần 1 - Phân tích

## 1. Vì sao thiếu `hibernate.dialect` khiến Hibernate không khởi động?

`hibernate.dialect` dùng để cho Hibernate biết hệ quản trị cơ sở dữ liệu đang sử dụng là gì, ví dụ:

- MySQL
- PostgreSQL
- Oracle
- SQL Server

Mỗi Database có cú pháp SQL khác nhau.

| Chức năng | MySQL | PostgreSQL |
|---|---|---|
| Auto Increment | `AUTO_INCREMENT` | `SERIAL` |
| Kiểu Boolean | `TINYINT(1)` | `BOOLEAN` |
| Giới hạn dòng | `LIMIT` | `LIMIT` |

Hibernate cần `Dialect` để:

- Sinh SQL đúng chuẩn Database
- Mapping kiểu dữ liệu Java ↔ SQL
- Tạo bảng tự động
- Tối ưu Query

Nếu thiếu `hibernate.dialect` thì Hibernate:

- Không biết phải generate SQL theo Database nào
- Không thể build `SessionFactory`
- Ứng dụng sẽ báo lỗi:

```text
Hibernate Dialect must be explicitly set
```

---

## 2. Thuộc tính nào giúp Hibernate tự động tạo bảng?

Thuộc tính:

```properties
hibernate.hbm2ddl.auto
```

### Các giá trị phổ biến

| Giá trị | Ý nghĩa |
|---|---|
| `create` | Xóa bảng cũ và tạo mới |
| `update` | Cập nhật bảng nếu thiếu |
| `create-drop` | Tạo khi start và xóa khi stop |
| `validate` | Kiểm tra cấu trúc Database |
| `none` | Không thực hiện gì |

Ví dụ:

```properties
hibernate.hbm2ddl.auto=update
```

Hibernate sẽ tự động tạo hoặc cập nhật các bảng như:

- `medicines`
- `prescriptions`

dựa trên các class Entity Java.

---