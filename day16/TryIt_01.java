record Region(String name, int nx, int ny) {
}

enum Precipitation {
    NONE("0", "없음"),
    RAIN("1", "비"),
    RAIN_SNOW("2", "비/눈"),
    SNOW("3", "눈");

    private final String code;
    private final String label;

    Precipitation(String code, String label) {
        this.code = code;
        this.label = label;
    }

    String label () {
        return label;
    }

    static Optional<Precipitation> fromCode(String code) {
        for (Precipitation p : values()) {
            if (p.code.equals(code)) {
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }
}

Region[] regions = {
        new Region("서울", 60, 127),
        new Region("부산", 98, 76),
        new Region("제주", 52, 38)
};

Optional<Region> find(String name) {
    for (Region r : regions) {
        if (r.name(). equals(name)) {
            return Optional.of(r);
        }
    }
    return Optional.empty();
}

int nxOf(String name) {
    return find(name).map(r -> r.nx()).orElse(-1);
}

void main() {
    Optional<Region> seoul = find("서울");
    Optional<Region> mars = find("화성");
    IO.println(seoul);
    IO.println(mars);

    if (seoul.isPresent()) {
        Region r = seoul.get();
        IO.println("서울 격자: " + r.nx() + ", " + r.ny());
    }

    Region target = mars.orElse(new Region("서울", 60, 127));
    IO.println("화성이 없으면: " + target.name());

    find("부산").ifPresent(r -> IO.println("부산 격자: " + r.nx() + ", " + r.ny()));
    find("달").ifPresent(r -> IO.println("이 줄은 출력되지 않습니다."));

    String jeju = find("제주").map(r -> r.name() + "(" + r.nx() + ", " + r.ny() + ")").orElse("모르는 지역");
    String moon = find("달").map(r -> r.name() + "(" + r.nx() + ", " + r.ny() + ")").orElse("모르는 지역");
    IO.println(jeju);
    IO.println(moon);

    String[] codes = {"1", "9"};
    for (String code : codes) {
        String label = Precipitation.fromCode(code).map(p -> p.label()).orElse("알 수 없음");
        IO.println("코드 " + code + " → " + label);

        IO.println(nxOf("서울"));
        IO.println(nxOf("화성"));
    }


}