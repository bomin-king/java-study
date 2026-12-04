void main() {
    int a = 17;
    int b = 5;
    IO.println("17 + 5 = " + (a + b));
    IO.println("17 - 5 = " + (a - b));
    IO.println("17 * 5 = " + (a * b));
    IO.println("17 / 5 = " + (a / b));
    IO.println("17 % 5 = " + (a % b));
    IO.println("17 / 5.0 = " + (a / 5.0));

    int count = 10;
    count  += 3;
    count++;
    IO.println("count = " + count);

    int temperature = 3;
    boolean raning = false;
    boolean cold = temperature < 5;
    IO.println("영하인가? " + (temperature < 0));
    IO.println("3도인가? " + (temperature == 3));
    IO.println("춥고 비오 오나? " + (cold && raning));
    IO.println("춥거나 비가 오나? " + (cold || raning));
    IO.println("비가 안오나? " + (!raning));
}