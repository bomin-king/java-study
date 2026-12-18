void main() {
    IO.println("=== 숫자 맞히기 게임 ===");

    boolean playing = true;
    while (playing) {
        playOnce();
        String anwer = IO.readln("한 판 더 할까요? (y/n)");
        playing = anwer.trim().equals("y");
    }
    IO.println("게임을 마칩니다. 안녕!");
}

void playOnce() {
    Random random = new Random();
    int secret = random.nextInt(100) + 1;
    int tries = 0;

    IO.println("1부터 100사이의 숫자를 하나 골랐습니다.");

    while (true) {
        String input = IO.readln("숫자를 입력하세요: ").trim();

        if (!isNumber(input)) {
            IO.println("숫자만 입력해 주세요.");
            continue;
        }

        int guess = Integer.parseInt(input);
        tries++;

        if (guess < secret) {
            IO.println("더 큰 수 입니다.");
        } else if (guess > secret) {
            IO.println("더 작은 수 입니다.");
        } else {
            IO.println("정답!" + tries + "번 만에 맞혔습니다.");
            break;
        }
    }
}

boolean isNumber(String text) {
    if (text.isEmpty() || text.length() > 3) {
        return false;
    }
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (c < '0' || c > '9') {
            return false;
        }
    }
    return true;
}