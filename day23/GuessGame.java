void main() {
    Random random = new Random();
    int secret = random.nextInt(100) +1;
    int tries = 0;

    IO.println("1부터 100 사이의 숫자를 맞혀 보세요.");

    while (true) {
        String line = IO.readln("숫자 입력> ");

        int guess;
        try {
            guess = Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            IO.println("숫자만 입력해 주세요.");
            continue;
        }

        tries++;
        if (guess < secret) {
            IO.println("더 큰수입니다.");
        } else if (guess > secret) {
            IO.println("더 작은 수입니다.");
        } else {
            IO.println("정답! " + tries + "번 만에 맞혔습니다.");
            break;
        }
    }
}