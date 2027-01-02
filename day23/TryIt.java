void main() {
    IO.println(parseOrDefault("12", -1));
    IO.println(parseOrDefault("12a", -1));

    try {
        int days = 0;
        IO.println(70 / days);
    } catch (ArithmeticException e) {
        IO.println("0 으로 나눌 수 없습니다: " + e.getMessage());
    }
}

int parseOrDefault(String text, int fallback) {
    try {
        return Integer.parseInt(text);
    } catch (NumberFormatException e) {
        return fallback;
    }
}

// 3번 답: 올바른 값 0개, 평균 NaN 으로 출력 된다.