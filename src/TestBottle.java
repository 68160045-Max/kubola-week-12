public class TestBottle {
    public static void main(String[] args) {

        Bottle b10 = new Bottle(10,10); // ขวด 10 ลิตร มีน้ำ 10
        Bottle b7 = new Bottle(7,0);    // ขวด 7 ลิตร ว่าง

        System.out.println("เริ่มต้น");
        b10.showInfo();
        b7.showInfo();

        // เทจากขวด 10 ไป 7
        b10.pourUntilFull(b7);
        System.out.println("เทใส่ขวด 7 ลิตร");
        b10.showInfo();
        b7.showInfo();

        // เทขวด 7 ทิ้ง
        b7.pourAll();
        System.out.println("เทขวด 7 ลิตรทิ้ง");
        b10.showInfo();
        b7.showInfo();

        // เท 3 ลิตร ใส่ขวด 7
        b10.pourAll(b7);
        System.out.println("เทจากขวดใหญ่ไปขวด 7");
        b10.showInfo();
        b7.showInfo();

        // เติมขวด 10 ให้เต็ม
        b10.filled();
        System.out.println("เติมขวด 10 ลิตร");
        b10.showInfo();
        b7.showInfo();

        // เทใส่ขวด 7 จนเต็ม
        b10.pourUntilFull(b7);
        System.out.println("เทจนขวด 7 เต็ม");
        b10.showInfo();
        b7.showInfo();
    }
}