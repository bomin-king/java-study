void main() {
    Random random = new Random();
    int secret = random.nextInt(100) + 1;

    int guess = Integer.parseInt(IO.readln("숫자를 입력하세요: "));

    if (guess < secret) {
      IO.println(" 더 큰 수 입니다.");
    } else if (guess > secret) {
      IO.println(" 더 작은 수 입니다.");
    } else {
      IO.println("정답!");
    }
  IO.println("(비밀 숫자는 " + secret + "이었습니다.)");
}