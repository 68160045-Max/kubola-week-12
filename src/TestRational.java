public class TestRational {
    public static void main(String[] args) {

        Rational r1, r2, r3, r4, r5;

        r1 = new Rational(2,3);
        System.out.println(r1.show() + " = " + r1.show());

        r2 = new Rational(7,8);
        System.out.println(r2.show() + " = " + r2.getReal());

        r3 = new Rational(4,5);
        System.out.println(r3.show() + " = " + r3.getReal() + " = " + r3.show());

        r4 = r1.plus(r3);
        System.out.println(r1.show() + " + " + r3.show() + " = " + r4.show());

        r5 = r1.plus(r3).plus(r2);
        System.out.println(r1.show() + " + " + r3.show() + " + " + r2.show()
                + " = " + r5.show() + " = " + r5.getReal());
    }
}