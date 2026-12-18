void main() {
    String input = IO.readln("숫자를 입력하세요: ");
    IO.println(("입력한 글자: " + input));

    int number = Integer.parseInt(input);
    IO.println("1을 더하면: " + (number + 1));
}