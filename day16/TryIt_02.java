Optional<Double> firstFreezing(double[] temps) {
    for (double t : temps) {
        if (t < 0) {
            return Optional.of(t);
        }
    }
    return Optional.empty();
}

void main() {
    IO.println(firstFreezing(new double[] {3.5, 5.0, -1.0, -4.0}));
    IO.println(firstFreezing(new double[] {3.5, 5.0}));
}