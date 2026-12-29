<T extends Comparable <T>> T min(List<T> items) {
    T best = items.get(0);
    for (T item : items) {
        if (item.compareTo(best) < 0) {
            best = item;
        }
    }
    return best;
}

void main() {
    List<Double> temps = List.of(3.5, 9.5, 12.1, -1.0);
    List<String> regions = List.of("서울", "부산", "제주");
    IO.println("가장 낮은 기온: " + min(temps));
    IO.println("가나다순으로 맨 앞: " + min(regions));
}