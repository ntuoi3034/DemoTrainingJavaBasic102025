package Bai1_ToanTu;

public class DemoToanTu {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        //Số học
        // Chia lấy dư
        System.out.println("a % b = " + (a % b)); // 10<20 dư 10 --> KQ = 10
        System.out.println("b % a = " + (b % a));  //20 = 10x2 + 0 --> KQ = 0
        //a++, tăng biến a lên 1, lưu ý khi dùng phép ++ thì chỉ áp dụng cho biến đó, không nên dùng khi kết hợp với biến khác nữa.
        System.out.println("a++ = " + a++); // a = 11
        int c = a; //--> c = 11
        System.out.println("c = " + c);
        //b++
        System.out.println("a = " + a);
        int c1 = a + (b++);  //??
        System.out.println(c1);

        //Quan hệ - So sánh
        System.out.println(a);
        System.out.println(b);
        System.out.println(c1);
        System.out.println(a>=b);
        System.out.println(a<=b);
        System.out.println(a==b);

        // Toán tử logic - kết hợp nhiều điều kiện/ phép toán
        System.out.println("logic &&:" + ((a < b) && (b < c1))); //true khi thỏa mãn cả 2 điều kiện.
        System.out.println("logic ||:" + ((a < b) || (b > c1))); //true khi chỉ cần 1 điều kiện đúng, false khi tất cả các điều kiện cùng sai.

        // Toán tử điều kiện
        int m = 20;
        int p = 2;
        String s = (m % p == 0) ? "m chia hết cho p" : "m không chia hết cho p";
        System.out.println(s);

        // Toán tử gán
        //=
        int var = 20;
        int v,q,r,x;
        v=q=r=x=var;
        System.out.println(r);
        System.out.println(x);
// so sánh chuỗi thì lên dùng equals/ contains.

    }
}
