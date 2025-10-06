package Bai1_DataTypes;

public class DemoDataTypes {
    public static void main(String[] args) {
        String customer_name = "fpt Software";
        String customerName = "viettel VTCC";
        String CUSTOMER_NAME = "VNPT IT";

        char kitu = '9'; //chỉ được 1 ký tự
         int soNguyenDuong = 2147483647;
        int soNguyenAm = -2147483648;
        System.out.println(soNguyenDuong);
        System.out.println(soNguyenAm);
        System.out.println(customer_name);
        System.out.println(kitu);
        long soNguyenDuongLong = 2147483648L;
        System.out.println(soNguyenDuongLong);

        float soThucFloat = 10.5F;
        double soThucDouble = 10.12334;
        System.out.println(soThucFloat);
        System.out.println(soThucDouble);


    }
}
