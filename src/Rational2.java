public class Rational2 {
    int sed;
    int suan;

    public void Rational(int a, int b) {
        sed = a;
        suan = b;
    }

    public double getReal() {
        return (double) sed / suan;
    }

    public Rational plus(Rational x) {
        Rational tempR;
        int tempSed, tempSuan;

        if (suan == x.suan) {
            tempSed = sed + x.sed;
            tempR = new Rational(tempSed, suan);
        }
        else {
            tempSed = (sed * x.suan) + (x.sed * suan);
            tempSuan = suan * x.suan;
            tempR = new Rational(tempSed, tempSuan);
        }

        return tempR;
    }

    // เมธอดลบ
    public Rational sub(Rational z) {
        Rational tempR;
        int tempSed, tempSuan;

        if (suan == z.suan) {
            tempSed = sed - z.sed;
            tempR = new Rational(tempSed, suan);
        }
        else {
            tempSed = (sed * z.suan) - (z.sed * suan);
            tempSuan = suan * z.suan;
            tempR = new Rational(tempSed, tempSuan);
        }

        return tempR;
    }

    public String show() {
        return sed + "/" + suan;
    }
}