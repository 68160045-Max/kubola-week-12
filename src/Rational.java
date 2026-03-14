
public class Rational {
    int sed;
    int suan;
    public Rational(int a, int b) {
        sed = a;
        suan = b;
    }
    public double getReal() {
        return (double) sed / suan;
    }
    public Rational plus(Rational r) {
        Rational tmpR;
        int tmpSed,tmpSuan;
        if (suan == r.suan) {
            tmpSed = sed + r.sed;
            tmpR = new Rational(tmpSed,suan);
        }
        else {
            tmpSed = (sed * r.suan) + (r.sed * suan);
            tmpSuan = suan * r.suan;
            tmpR = new Rational(tmpSed,tmpSuan);
        }
        return tmpR;
    }
    public String show() {
        return sed + "/" + suan;
    }

}


 class TestRational2 {
    public static void main(String[] args) {
        Rational r1,r2,r3,r4,r5;
        double d1,d2;
        r1 = new Rational(1,2);
        d1 = r1.getReal();
        System.out.println(r1.show() + " = " + d1);


        r2 = new Rational(4,3);
        d2 = r2.getReal();
        System.out.println(r2.show()  + " = " + d2);

        r3 = new Rational(3,2);

        r4 = r1.plus(r3);
        System.out.println(r4.show());

        r5 = r1.plus(r2);
        System.out.println(r5.show());
    }
}



