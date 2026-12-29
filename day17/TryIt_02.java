record Region(String name, int nx, int ny) { }

interface RegionFinder {
    Optional<Region> find(String name);
}

class SmallRegionFinder implements RegionFinder {
    public Optional<Region> find(String name) {
        if (name.equals("서울")) return Optional.of(new Region("서울", 60, 127));
        if (name.equals("부산")) return Optional.of(new Region("부산", 98, 96));
        return Optional.empty();
    }
}

void main() {
    RegionFinder finder = new SmallRegionFinder();
    IO.println(finder.find("서울"));
    IO.println(finder.find("부산"));
    IO.println(finder.find("제주"));
}