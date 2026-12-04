void main() {
    String city = "Seoul";
    String region = "서울특별시";

    IO.println(city.length());
    IO.println(region.length());
    IO.println(region.charAt(0));
    IO.println(region.substring(0,2));
    IO.println(region.indexOf("특별"));
    IO.println(region.contains("서울"));
    IO.println(city.toUpperCase());
    IO.println("  맑음  ".trim());
    IO.println(region.replace("특별시",""));

    String upper = city.toUpperCase();
    IO.println(city + " / " + upper);
}