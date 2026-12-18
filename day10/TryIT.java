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
    int secret = random.nextInt(1000) + 1; // 2번 (1): 100 -> 1000
    int low = 1;  // 1번 문제
    int high = 1000;
    boolean solved = false;

    IO.println("1부터 1000사이의 숫자를 하나 골랐습니다."); //2번 (2): 100 -> 1000으로 고침

    for (int tries = 1; tries <= 7; tries++) {
        int guess = readNumber();
        if (guess == secret) {
            IO.println("정답! " + tries + "번 만에 맞혔습니다.");
            solved = true;
            break;
        }
        if (guess < secret) {
            IO.println("더 큰 수 입니다.");
            if (guess + 1 > low) {
                low = guess + 1;
            }
        } else {
            IO.println("더 작은 수 입니다.");
            if (guess - 1 < high) {
                high = guess - 1;
            }
        }
        IO.println(low + "부터" + high + "사이입니다.");
    }
    if (!solved) {
        IO.println("기회를 모두 썼습니다. 정답은 " + secret + "입니다.");
    }
    }
    int readNumber() {
    while (true) {
        String input = IO.readln("숫자를 입력하세요: ").trim();
        if (isNumber(input)) {
            return Integer.parseInt(input);
        }
            IO.println("숫자만 입력해 주세요.");
        }
    }

boolean isNumber(String text) {
    if (text.isEmpty() || text.length() > 4) {  // 2번 (3): 3을 4로 고침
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