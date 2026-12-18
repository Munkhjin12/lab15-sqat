package mn.edu.must.sqat;

/**
 * Бүхэл тоон оролттой тооны машин.
 */
public final class Calculator {

    /** Хоёр тооны нийлбэр. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тооны ялгавар. */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр тооны үржвэр. */
    public int multiply(int a, int b) {
        return a * b;
    }

    /** Бүхэл хуваалтын үр дүнг тэг рүү тасална. */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("0-д хуваах боломжгүй");
        }
        return a / b;
    }

    public double Percent_Of(int a, int b) {
        if (b == 0) return 0;
        return a*100.0/b;
    }
}
