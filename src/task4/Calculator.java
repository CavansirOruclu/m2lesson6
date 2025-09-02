package task4;

class Calculator<T extends Number> {

    public double square(T value) {
        return value.doubleValue() * value.doubleValue();
    }

    public double sum(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }
}
