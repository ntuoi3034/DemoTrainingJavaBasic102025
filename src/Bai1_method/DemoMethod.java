package Bai1_method;

public class DemoMethod {
    // Hàm không trả về kết quả
    public static void login(){
    //set email
    //set password
    //Click Login button
        System.out.println("set email");
        System.out.println("set passwor");
        System.out.println("Click Login button");
    }
    //Hàm có trả về kết quả
    public static String getHeader(){
        System.out.println("Dùng selenium để lấy được Header page");
        String header = "Customers Summary"; //header từ thực tế
        return header;
    }
//tham số dùng để nhận giá trị từ bên ngoài truyền vào nội dung bên trong hàm đó mỗi khi gọi dùng
    //Hàm không trả về kết quả + có tham số
    public static void login(String email, String password){
    System.out.println("set email: " + email);
    System.out.println("set passwor:" + password );
    System.out.println("Click Login button");
}
// Phương thức sum trả về kiểu int, là tổng của hai tham số
    public static int sum (int a, int b){
        //Phương thức kết thúc khi gặp return
        return a + b;
    }
    public static int getCustomerTotal (){
        //Tên hàm nên biết thường chữ cái đầu
        //Dùng Selenium để get Customer Total
        int customerTotal = 50;
        return customerTotal;
    }
    public static int getCustomerTotal1 () {
        //Tên hàm nên biết thường chữ cái đầu
        //Dùng Selenium để get Customer Total
        int customerTotal1 = 150;
        return customerTotal1;
    }
    public static void main(String[] args) {
        login();
        String value2 = getHeader(); //gán kết quả return ở hàm getHearder vào biến value2
        System.out.println(value2); // trả ra kết quả return header
        login("admin@gmail.com", "123456");
        login("admin1212@gmail.com", "1234563443");

        int valueSum = sum(123,456); // Tạo biến trung gian để lưu giá trị, sau đó lấy biến đó đi xử lý
        System.out.println(valueSum);
        //System.out.println(sum(123,456 ));
        // Cộng 2 hàm
        System.out.println(getCustomerTotal() + getCustomerTotal1());
    }

}
// Tính đa hình trong Java