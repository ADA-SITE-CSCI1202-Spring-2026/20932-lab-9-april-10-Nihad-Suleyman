class Numeric<T extends Number> {
    private T num;

    public Numeric(T num) {
        this.num = num;
    }

    public double reciprocal() {
        return 1.0 / num.doubleValue();
    }

    public double fractionalPart() {
        double x = num.doubleValue();
        return x - (long) x;
    }

    public <V extends Number> boolean absEqual(Numeric<V> other) {
        return Math.abs(Math.abs(num.doubleValue()) -
                        Math.abs(other.num.doubleValue())) < 1e-9;
    }
    
}

public class numeric {
    public static void main(String[] args) {
        Numeric<Integer> n1 = new Numeric<>(4);
        Numeric<Double> n2 = new Numeric<>(9.76);
        Numeric<Float> n3 = new Numeric<>(-4.0f);

        System.out.println("Reciprocal: " + n1.reciprocal());
        System.out.println("Fractional part: " + n2.fractionalPart());
        System.out.println("Absolute equal? " + n1.absEqual(n3));
    }
}
