record Pair<A, B>(A first, B second) {}

<A, B> Pair <B, A> swap(Pair<A, B> pair) {
    return new Pair<>(pair.second(), pair.first());
}

void main() {
    Pair<String, Double> seoul = new Pair<>("서울", 3.5);
    Pair<Double, String> swapped = swap(seoul);
    IO.println(swapped);
}
