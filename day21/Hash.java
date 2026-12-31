void main() {
    String[] keys = {"서울", "부산", "대구", "인천", "광주"};
    int buckets = 8;
    for (String key : keys) {
        int hash = key.hashCode();
        int index = Math.floorMod(hash, buckets);
        IO.println(key + " -> 해시 값" + hash + " -> " + index + "번 칸");
    }
}