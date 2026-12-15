void main() {
    int code = 1;
    switch (code) {
        case 0 -> IO.println("비 소식이 없습니다.");
        case 1 -> IO.println("비가 옵니다.");
        case 2 -> IO.println("비 또는 눈이 옵니다.");
        case 3 -> IO.println("눈이 옵니다.");
        default -> IO.println("알 수 없는 코드: " + code);
    }

    String label = switch (code) {
        case 0 -> "없음";
        case 1 -> "비";
        case 2 -> "비/눈";
        case 3 -> "눈";
    };
    IO.println("강수 형태: " + label);
}
//결과: error: compilation failed