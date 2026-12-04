void main() {
    int temperature = 3;
    long worldPopulation = 8_200_000_000L;
    double humidity = 45.5;
    boolean raining = false;
    char grade = 'A';
    String region = "서울";

    var windSpeed = 2.1;
    final int FREEZING = 0;

    IO.println("세게 인구: " + worldPopulation + "명");
    IO.println(region + "기온 " + temperature + "도, " + "습도 " + humidity + "%, " + "바람 " + windSpeed + "m/s");
    IO.println("비: " + raining + ", 공기 등급: " + grade);
    IO.println("어는 점: " + FREEZING + "도");
    IO.println("int가 담을 수 있는 가장 큰 수: " + Integer.MAX_VALUE);
    IO.println("long이 담을 수 있는 가장 큰 수: " + Long.MAX_VALUE);
}