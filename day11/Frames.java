double[] makeTemps() {
    double[] temps = {3.5, 5.0, -1.0};
    int count = temps.length;
    IO.println("makeTemps 안: 값 " + count + "개를 만들었어요");
    return temps;
}

double average(double[] values) {
    double sum = 0;
    for (double v : values) {
        sum += v;
    }
    return sum / values.length;
}

void main() {
    double[] week = makeTemps();
    double avg = average(week);
    IO.println("평균 = " + avg );
}