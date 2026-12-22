double[] warmed(double[] temps) {
    double[] result = temps.clone();
    for (int i = 0; i  < result.length; i++) {
        result[i] = result[i] + 1.0;
    }
    return result;
}

void main() {
    double[] week = {3.5, 5.0, -1.0};
    double[] plusOne = warmed(week);
    IO.println("week = " + Arrays.toString(week));
    IO.println("plusOne = " + Arrays.toString(plusOne));

    double[] same = week.clone();
    IO.println("같은 배열인가? " + (week == same));
    IO.println("내용이 같은가?" + Arrays.equals(week, same));

    List<String> regions = new ArrayList<>();
    regions.add("서울");
    regions.add("부산");
    List<String> snapshot = List.copyOf(regions);
    regions.add("제주");
    IO.println("regions = " + regions);
    IO.println("snapshot = " + snapshot);

    String city = "서울";
    String other = city;
    other = other + "특별시";
    IO.println("city = " + city + ", other = " + other);
}

