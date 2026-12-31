void main() {

    Set<String> yesterday = Set.of("서울", "부산", "제주");
    Set<String> today = Set.of("부산", "대구", "제주");
    Set<String> both = new HashSet<>(yesterday);
    both.retainAll(today);
    IO.println("이틀 연속 비: " + both);
}