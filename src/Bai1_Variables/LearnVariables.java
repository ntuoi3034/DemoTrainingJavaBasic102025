package Bai1_Variables;

public class LearnVariables {

    private void getInfo(){
        System.out.println(DemoBien.phone);
    }
    public static void main(String[] args) {
        String name = "Anh";
        System.out.println("Họ tên: " + name);
        //Ctrl + Alt + L để format code cho ngay ngắn.

        int age = 0;
        System.out.println(age);
        String address = ""; //null không khởi tạo gì, "" đã khởi tạo 1 vùng nhớ nhưng trong đó không có giá trị.
        System.out.println(address);
        //build Project: Rà quét tất cả đoạn mã trong prject này, và biên dịch ra cho máy tính hiểu được, chỉ cần sai 1 cái class thì tất cả các class khác cũng sẽ không chạy được.
        //Rebuild Project:
        // khi bấn run thì mới chạy ra kết quả còn build thì chỉ rà soát xem đã đúng chưa chứ k ra kết quả.
        // Dùng biến satic khi nó xuất hiện ở nhiều class khác nhau.
        // Dùng non static khi nó chỉ xuất hiện ở 1 class.
        System.out.println(DemoBien.phone); // Gọi biến từ 1 clas khác
    }
}
