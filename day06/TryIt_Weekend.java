void main() {
  int code = 6;

  String day = switch (code) {
    case 1 -> "월요일";
    case 2 -> "화요일";
    case 3 -> "수요일";
    case 4 -> "목요일";
    case 5 -> "금요일";
    case 6 -> "토요일";
    case 7 -> "일요일";
    default -> "알 수 없는 요일";
  };

  String type = switch (code) {
    case 1, 2, 3, 4, 5 -> "평일";
    case 6, 7 -> "주말";
    default -> "알 수 없음";
  };

  IO.println(day + " " + type + "입니다.");
}