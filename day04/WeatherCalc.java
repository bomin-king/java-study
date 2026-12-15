void main() {
    double celsius = 25.0;
    double fahrenheit = celsius * 9 / 5 + 32;
    IO.println("섭씨 " + celsius + "도 = 화씨 " + fahrenheit + "도");

    int mon = 3;
    int tue = 6;
    int wed = 8;
    int wrongAverage = (mon + tue + wed) / 3;
    double average = (mon + tue + wed) / 3.0;
    IO.println("평균 (정수 나눗셈): " + wrongAverage);
    IO.println("평균 (실수 나눗셈): " + average);

    double temperature = 30.0;
    double humidity = 70.0;
    double discomfort = 0.81 * temperature + 0.01 * humidity * (0.99 * temperature - 14.3) + 46.3;
    IO.println("불쾌지수: " + discomfort);
    IO.println("불쾌지수(정수): " + (int) discomfort);
    IO.println("매우 불쾌한가? " + (discomfort >= 80));
}