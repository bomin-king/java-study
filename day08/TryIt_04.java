void main() {
    double temperature = 30;
    double humidity = 70;

    double index = discomfort(temperature,humidity);
    IO.println("불쾌지수: " + index);
    IO.println("등급: " + discomfortLabel(index));
}

double discomfort(double temperature, double humidity) {
    return 0.81 * temperature + 0.01 * humidity * (0.99 * temperature - 14.3) + 46.3;
}

String discomfortLabel(double index) {
    if (index >= 80) {
        return "매우 높음";

    }
}
//return문이 빠졌다는 missing return statement 라는 오류가 난다.