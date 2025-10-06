package Bai1_Variables;
public class DemoBien {
    //Biến local-cục bộ được khai báo trong các phương thức, hoặc hàm contructor hoặc trong các block,
    // không được dùng ở các hàm khác
    String address = "Hà nội"; //Biến toàn cục
    int age = 30; //Biến toàn cục

    public static String phone = "0378274423"; //Biến static (giống biến toàn cục nhưng có chữ static ở đầu)
    // Để gọi được ở nhiều class khác nhau thì phải là public static tên biến = "Giá trị"
    //
    public void sayhello() {
        int number = 100;// Biến cục bộ, chỉ sử dụng được trong hàm đó, không sủ dụng được trong các hàm khác.
        //Biến cục bộ bắt buộc phải khởi tạo dữ liệu ban đầu vì không có giá trị mặc định như 2 biến còn lại
        System.out.println(address);
        System.out.println(age);
        System.out.println(DemoBien.phone);//Biến static được gọi thông qua tên class.
    }
    public void getInfo(){
        int number1= 100;
        int a = 5;
        int b ;
        b = a + number1;
        System.out.println(b);
        System.out.println(address);
        System.out.println(age);
    }
    public static void main(String[] args) {
        System.out.println("Java");
        String cccd = "09393232323";
        System.out.println(cccd);
        System.out.println(phone);
        DemoBien demoBien = new DemoBien();//Khai báo đối tượng class
        System.out.println(demoBien.address);
        System.out.println(demoBien.age);
        //System.out.println(number);//không thể gọi biến cục bộ từ hàm sayHello()
    }
}
// Nếu biến tĩnh và cục bộ trùng trong 1 hàm thì ưu tiên biến cục bộ.
// chỉ có biến satic mới gọi được xuống hàm main.
// static mang bộ nhớ từ đầu đến null
// Vùng nhớ có thể bị reject lại - Biến toàn cục.
// Chỉ chạy được hàm main --> Vậy tại sao lại phải print ở các hàm khác main --> mục đích ở đây là gì.
// nếu 1 class có tồn tại biến toàn cục và cục bộ thì ưu tiên biến cục bộ.
// Biến satic tiêu hao nhiều bộ nhớ nên tùy lúc mới dùng biến satic.

//Câu hỏi:



