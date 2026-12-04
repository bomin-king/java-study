void main() {
    String region = "성남";
    int temperature = 12;
    int humidity = 48;
    boolean raining = true;
    int windSpeed = 2;

  IO.println("내가 사는 지역");
  IO.println("--------------");
  IO.println("지역: " + region);
  IO.println("기온: " + temperature + "도");
  IO.println("습도: " + humidity + "%");
  IO.println("비 여부: " + raining);
  IO.println("풍속: " + windSpeed + "m/s");
}