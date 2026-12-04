void main() {
    String region = "서울";
    int temperature = -3;
    int code = 3;

    String clothes;
    if (temperature < 5) {
        clothes = "두꺼운 외투";
    } else if (temperature < 20) {
        clothes = "겉옷";
    } else {
        clothes = "반팔";
    }

    String rain = switch (code) {
        case 0 -> "없음";
        case 1 -> "비";
        case 2 -> "비/눈";
        case 3 -> "눈";
        default -> "모름";
    };
    IO.println(region + " " + temperature + "도, 강수: " + rain);
    IO.println("추천 옷차림: " + clothes);

    if (code ==1 || code ==2) {
        IO.println("우산을 챙기세요.");
    } else if (code ==3 && temperature < 0) {
        IO.println("길이 미끄러우니 조심하세요.");
    }
}