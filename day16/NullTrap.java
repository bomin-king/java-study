record Region(String name, int nx, int ny) {
}

Region[] regions = {
        new Region("서울", 60, 127),
        new Region("부산", 98, 76),
        new Region("제주", 52, 38)
};

Region findOrNull(String name) {
    for (Region r : regions) {
        if (r.name().equals(name)) {
            return r;
        }
    }
    return null;
}

void main() {
    Region seoul = findOrNull("서울");
    IO.println("서울 격자: " + seoul.nx() + ", " + seoul.ny());

    Region mars = findOrNull("화성");
    if (mars != null) {
        IO.println("화성 격자: " + mars.nx() + ", " + mars.ny());
    } else {
        IO.println("화성: 등록되지 않은 지역");
    }

    Region moon = findOrNull("달");
    IO.println("달 격자: " + moon.nx() + ", " + moon.ny());
}