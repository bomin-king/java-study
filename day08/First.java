void main() {
    greet("서울");
    greet("부산");

    double f = toFahrenheit(25.0);
    IO.println("화씨 " + f + "도");
    IO.println("화씨 " + toFahrenheit(0.0) + "도");
}

void greet(String region) {
    IO.println(region + "의 날씨를 알려 드립니다.");
}

double toFahrenheit(double celsius) {
    return celsius * 9 / 5 + 32;
}