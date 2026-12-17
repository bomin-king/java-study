void main() {
    int[] scores = new int[3];
    scores[0] = 90;
    scores[1] = 75;
    IO.println(scores[0] + ", " + scores[1] + ", " + scores[2]);

    String[] regions = {"서울", "부산", "제주"};
    IO.println(regions.length + "개 지역");

    regions[1] = "대구";
    for (String region : regions) {
        IO.println(region);
    }
}