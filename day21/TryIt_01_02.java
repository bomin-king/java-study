record Region(String name, int nx, int ny) {}

void main() {
    Map<String, Region> regions = new HashMap<>();
    regions.put("서울", new Region("서울", 60, 127));
    regions.put("부산", new Region("부산", 98, 76));
    regions.put("제주", new Region("제주", 52, 38));
    regions.put("대구", new Region("대구", 89, 90));

    String name = "대전";
    if (regions.containsKey(name)) {
        Region r = regions.get(name);
        IO.println(name + ": (" + r.nx() + ", " + r.ny() + ")");
    } else {
        IO.println("등록되지 않은 지역입니다");
    }

    IO.println("지역 수: " + regions.size());
    IO.println("서울: " + regions.get("서울"));
    IO.println("화성: " + regions.get("화성"));
    IO.println("부산이 있냐? " + regions.containsKey("부산"));

    Region fallback = new Region("서울", 60, 127);
    Region found = regions.getOrDefault("화성", fallback);
    IO.println("화성 대신: " + found.name());

    regions.put("제주", new Region("제주", 53, 38));
    IO.println("제주: " + regions.get("제주"));

    for (Map.Entry<String, Region> entry : regions.entrySet()) {
        Region r = entry.getValue();
        IO.println(entry.getKey() + " -> (" + r.nx() + ", " + r.ny() + ")");
    }

    String text = "맑음 비 맑음 눈 비 맑음 흐림";
    Map<String, Integer> counts = new HashMap<>();
    for (String word : text.split(" ")) {
        int before = counts.getOrDefault(word, 0);
        counts.put(word, before + 1);
    }
    IO.println("빈도: " + counts);
    IO.println("맑음은 " + counts.get("맑음") + "번");

    List<String> visited = List.of("서울", "부산", "서울", "제주", "부산", "서울");
    Set<String> unique = new HashSet<>(visited);
    IO.println("방문 기록 " + visited.size() + "건, 서로 다른 지역 " + unique.size() + "곳");
    IO.println("제주에 갔나? " + unique.contains("제주"));
    boolean added = unique.add("서울");
    IO.println("서울을 또 넣으면? " + added);

    Region a = new Region("서울", 60, 127);
    Region b = new Region("서울", 60, 127);
    IO.println("a.equals(b) : " + a.equals(b));
    IO.println("해시 값이 같은가: " + (a.hashCode() == b.hashCode()));
    Set<Region> regionSet = new HashSet<>();
    regionSet.add(a);
    regionSet.add(b);
    IO.println("집합 크기: " + regionSet.size());

    String top = " ";
    int max = 0;
    for (Map.Entry<String, Integer> entry : counts.entrySet()) {
        if (entry.getValue() > max) {
            max = entry.getValue();
            top = entry.getKey();
        }
    }
    IO.println("가장 많이 나온 낱말: " + top + "(" + max + "번)");
}

