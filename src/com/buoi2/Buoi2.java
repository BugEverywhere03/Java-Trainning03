package com.buoi2;

public class Buoi2 {
    // Tìm hiểu các thanh phần cốt lõi ở trong java
    // 3 thành phần quan trong cần biết
    // Đầu tiên tìm hiểu về cái JVM (Java Virtual Machine)
    // Ngôn ngữ java là một ngôn ngữ biên dịch
    // Nhiệm vụ của jvm là biên dịch file java -> file bytecode
    // File bytecode có định dạng đuôi tệp là .class
    // Tiếp theo là jre
    // JRE (Java Environment Runtime)
    // Nhiệm vụ giúp cho ứng dụng viết bằng ngôn ngữ java chạy được
    // Các thành phần JRE bao gồm một máy ảo Java(JVM) và các thư viện cốt lõi
    // java.util, java.math
    // JDK (JAVA DEVELOPMENT KIT) là bộ công cụ lập trình ngôn ngữ java cho lập trình viên
    // JDK chứa JRE và các công cụ khác như trình biên dịch javac, java
    // Cơ bản về ngôn ngữ Java
    // Mọi mã java đều phải được viết trong file .java
    // Trong các file .java thì luôn có 1 class
    // Tên của class phải trùng với tên file
    // Tên File và Tên Class phải viết hoa chữ cái đầu tiên
    // Mọi câu lệnh hay là mã java muốn máy tính chạy thì phải viết trong hàm main
    // Trong một class thì hàm chỉ có 1 hàm main
    // Hàm main này chịu trách nhiệm chạy nhưng dòng lệnh bên trong
    // Câu lệnh in ra một giá trị ở màn hình console
    // System.out.print(<Giá trị tùy ý>);
    public static void main(String[] args) {
        // In ra giá trị là 5
        // In ra nhưng không di chuyển con trỏ xuống dòng mới
        System.out.print(5);
        // In ra giá trị là 10
        System.out.print(10);
        // Tương tự lệnh System.out.print thì ta có lệnh là System.out.println()
        // Thì lệnh này cũng in ra một giá trị nhưng sau đó di chuyển con trỏ trên console xuống dòng mới
        // System.out.println("Hello Java");
        System.out.println(20); // Đang nói với máy tính là in ra số 20 rôì nhảy xuống dòng mới
        System.out.println(30); // In ra số 30
        System.out.println(6.5);
        // Khi mà thao tác với ngôn ngữ lập trình thì ta sẽ có các tác vụ
        // Sẽ có tác vụ trả về một kết quả mà chúng ta mong muốn
        // Thì để dễ dàng thao tác và lưu trữ giá trị lâu dài để phục vụ mục đích mong muốn
        // Thì người ta nghĩ ra một khái niệm là biến
        //  2 + 3
        // Biến là thành phần nhỏ nhất trong chương trình có nhiệm vụ là lưu trữ một giá trị nào đó
        // Biến phải thuộc về một kiểu dữ liệu nào đó
        // Ví dụ: Một biến số nguyên chứa giá trị bằng 5
        // int là một kiẻu dữ liệu trong java quy định phạm vi và giá trị tối và tối thiểu của một biến có thể nhận được
        // int -> Kiểu số nguyên
        int soNguyen = 5;
        // Cú pháp khai báo một biến trong Java
        // <Kiểu dữ liệu> <Tên biến>;
        // Ví dụ Khai báo một biến là name
        /*
        String name = "Abc";
        System.out.println(5);
        System.out.print(name);
        */

        // Khi mà viết chương trình thì sẽ cần giải thích hoặc là có một số dòng lệnh chúng ta không
        // muốn máy tính chạy thì ta dùng comment
        // Khi gặp comment thì java sẽ tự động bỏ qua dòng lệnh đó và thực thi các dòng lệnh tiếp theo
        // Cú pháp comment một dòng
        // Dùng dấu // trước dòng lệnh đó
        // Cú pháp comment nhiều dòng lệnh
        // Thì dùng /*<Khối lệnh muốn comment */
    }

}
