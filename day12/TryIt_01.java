void warmUp(double[] temps) {
    temps = new double[] {0.0, 0.0, 0.0};
    for (int i =0; i < temps.length; i++) {
        temps[i] = temps[i] + 1.0;
    }
}

void warmUpOne(double temp) {
    temp = temp + 1.0;
    IO.println(" warmUpOne 안에서 temp = " + temp);
}

void main() {
    double[] week = {3.5, 5.0, -1.0};
    double[] alias = week;

    alias[2] = 0.0;
    IO.println("week = " + Arrays.toString(week));
    IO.println("같은 배열인가? " + (week == alias));

    warmUp(week);
    IO.println("warmUp 뒤 week = " + Arrays.toString(week));

    double today = 3.5;
    warmUpOne(today);
    IO.println("warmUpOne 뒤 today = " + today);
}
//week는 바뀌지 않는다.