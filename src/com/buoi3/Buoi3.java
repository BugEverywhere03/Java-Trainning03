package com.buoi3;

public class Buoi3 {
    //args => arguments
    public static void main(String[] args) {
        // System.out.println("Buoi 3");
        /*
            <Nội dung comment
         */
        // Khai báo một biến
        // Cú pháp
        // <Kiểu dữ liệu> <Tên biến>;
        // Example:
        // Khai báo
        int number2;
        // Cú pháp khai báo và khởi tạo giá trị cho biến
        // <Kiểu dữ liệu> <Tên biến> = <Giá trị khởi tạo>;
        int number = 10;
        String chuoiKiTu = "abcdef";
        // Dấu bằng đựợc gọi là phép gán
        // Tức là ta gán giá trị phía bên phải dấu bằng cho biến
        // Các quy tắc về biến trong Java
        // Các biến trong cùng một phạm vi (scope) thì không được trùng tên
        // Chuẩn coding convention
        // Cách đặt tên biến
        // Tên biến được đặt theo quy tắc camel case
        // Nếu tên biến mà có từ 2 trở lên thì
        // Từ đầu tiên viết thường
        // Kể từ word thứ 2 thì viết hoa chữ cái đầu của từ đó
        // Ví dụ:
        String myName = "Dương";
        String myBirthDay;
        // Tên biến thì phân biệt chữ hoa và chữ thường
        String a;
        String A;
        // Đặt tên có ý nghĩa để người đọc dễ hiểu luồng hoạt động của code
        // Tên biến có thể chứa số, ký tự, _, $
        // Tên biến chỉ được bắt đầu bằng chữ cái, _, $ => Tên biến bắt đầu bằng số và các ký tự đặt biệt
        // khác là không hợp lệ
        // Tên biến do người lập trình định nghĩa chỉ cần tuân thủ các quy tắc
        String abc;
        String _123456;
        String $1234;
        // int 123abc;
        // int %1234;
        // Tên biến không được chứa khoảng trắng
        // double PI = 3.14;
        // ****************** DATA TYPES ************//
        // Các dữ liệu trong Java
        // Thì trong Java có 2 loại kiểu dữ liệu được phân biệt
        // Kiểu primitive: Kiểu dữ liệu nguyên thủy (số, ký tự , đúng/sai)
        // Kiểu references: Kiểu tham chiếu ( Kiểu làm việc trên các đối tượng)
        // # KIỂU DỮ LIỆU NGUYÊN THỦY
        // DANH SÁCH CÁC KIỂU DỮ LIỆU NGUYÊN THỦY
        // BYTE, SHORT, INT, LONG, DOUBLE, CHAR, BOOLEAN
        // # Kiểu Byte (Phạm vi giá trị là từ -128 -> 127)
        byte varByteType = 127;
        System.out.println(varByteType);
        // Kiểu short: Kiểu dữ liệu số nguyên phạm vi từ -32 ngàn -> 32 ngàn
        short varShortType = 32767;
        System.out.println(varShortType);
        // Kiểu int: Kiểu dữ liệu số nguyên phạm vi từ -2,3 tỷ - > 2,3 tỷ
        int varIntegerType = 1234567890;
        System.out.println(varIntegerType);
        // Kiểu long: Kiểu số nguyên có phạm vi giá trị từ -9 triệu tỷ -> 9 triệu tỷ
        // Khi khai báo giá trị cho kiểu long thì phải thêm Ký tự L hoặc l vào cuối giá trị đó
        long bienLong = 12345678900L;
        System.out.println(bienLong);
        // Kiểu dữ liệu số thực
        // Tức là kiểu dữ liệu số có phần thập phân
        // Có 2 loại kiểu dữ liệu là float và double
        // # float chỉ có phạm vi chính xác 7 chữ số phần thập phân
        // Khi sử dụng biến float thì phải thêm  ở cuối giá trị kí tụ f hoặc F
        float bienFloat = 3.141526789F;
        System.out.println(bienFloat);
        // # double : Là kiểu dữ liệu số thực với độ chính xác là 16 chữ số thập phân
        // Kiểu dữ liệu này thương dùng trong lập trình
        double bienDouble = 1.91234564535644353245344325D;
        System.out.println(bienDouble);
        // Kiểu dữ liệu char có phạm vi là 1byte -> 255 giá trị
        // Kiểu dữ liệu này chỉ chứa được 1 ký tự
        // Và phải đặt ký tự đó trong dấu ''
        char kyTuA = 'a';
        System.out.println(kyTuA);
        // Kiểu boolean ( Kiểu đúng/sai) cũng có kích thước là 1 byte
        // Kiểu này là kiểu dữ liệu logic
        // Và chỉ có 2 giá trị là true hoặc false
        boolean isSunday = false;
        System.out.println(isSunday);
        // ---------- Toán tử trong Java
        // Toán tử số học
        // Toán tử thao tác với số
        // +, -, * , /, % (phép modulo)
        // Phép cộng giữa hai giá trị số
        int a1 = 100;
        int a2 = 100;
        // Phép gán sẽ đợi biểu thức phía bên phải thực hiện xong và trả kết quả
        int a3 = a1 + a2; // Ví dụ +: 10 ; Dấu = độ ưu tiên là 9
        System.out.println(a3);
        System.out.println(a1 + a2);
        // Phép trừ 2 số
        double bien1 = 3.5;
        double bien2 = 2.5;
        System.out.println(bien1 - bien2);
        // Phép nhân
        int ketQuaPhepNhan = 2 * 3;
        System.out.println(ketQuaPhepNhan);
        // Phép chia
        int ketQuaPhepChia = 10 / 2;
        System.out.println(ketQuaPhepChia);
        // Phép chia có dư
        int phepChiaCoDu = 10 % 3;
        System.out.println("Kết quả phép chia lấy dư " + phepChiaCoDu);
    }
}
