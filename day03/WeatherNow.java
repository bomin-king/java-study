void main() {
    String region = "서울";
    int temperature = 3;
    double humidity = 45.5;
    boolean raining = false;

    IO.println("지역: " + region);
    IO.println("기온: " + temperature + "도");
    IO.println("습도: " + humidity + "%");
    IO.println("비가 오나요? " + raining);

    temperature = 5; // 값을 바꾼다.
    IO.println("바뀐 기온: " + temperature + "도");
}