void main() {
    int sum = 0;
    for (int i = 1; i <= 10; i++) {
        sum += i;
        IO.println(i + " 까지 더하면 " + sum);
    }
    IO.println("1부터 10까지의 합: " + sum);
}