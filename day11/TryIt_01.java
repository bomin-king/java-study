void main() {
    int a = 10;
    int b = a;
    b = 20;
    IO.println("a = " + a + ", b = " + b);

    double[] seoul = {3.5, 5.0, -1.0};
    double[] copy = {3.5, 5.0, -1.0};
    copy[0] = 99.9;
    IO.println("seoul[0] = " + seoul[0] + ", copy[0] = " + copy[0]);

    IO.println("seoul = " + seoul);
    IO.println("copy = " + copy);

    double[] busan = new double[3];
    IO.println("busan = " + busan);
    IO.println("busan[0] = " + busan[0]);
}
//seoul과 copy가 다른 값으로 나오고 번포표도 달라진다.