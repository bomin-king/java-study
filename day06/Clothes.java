void main() {
    int temperature = 25;

    if (temperature < 5) {
        IO.println("두꺼운 외투를 입으세요.");
    } else if (temperature < 20) {
        IO.println("겉옷을 챙기세요.");
    } else {
        IO.println("반팔이면 충분해요.");
    }

    boolean raining = true;
    if (raining) {
        IO.println("우산도 챙기세요.");
    }

    String feeling = temperature < 0 ? "영하" : "영상";
    IO.println("지금은" + feeling + "입니다.");
}