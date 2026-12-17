void main() {
    double temperature = -3;

    if (isFreezing(temperature)) {
        IO.println(temperature + "도 영하입니다.");
    } else {
        IO.println(temperature + "도 영상입니다.");
    }
}
boolean isFreezing(double temperature) {
    return temperature < 0;
}