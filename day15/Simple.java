enum Precipitation {
    NONE, RAIN, RAIN_SNOW, SNOW
}

String advice(Precipitation p) {
    return switch (p) {
        case NONE -> "우산은 두고 나가세요";
        case RAIN -> "우산을 챙기세요";
        case RAIN_SNOW -> "우산을 챙기고 미끄럼에 주의하세요";
        case SNOW -> "따뜻하게 입고 미끄럼에 주의하세요";
    };
}

void main() {
    Precipitation today = Precipitation.RAIN;
    IO.println(today + ": " + advice(today));
    IO.println("오늘은 눈인가? " + (today == Precipitation.SNOW));

    IO.println("강수 형태는 모두 " + Precipitation.values().length + "가지");
    for (Precipitation p : Precipitation.values()) {
        IO.println(" " + p);
    }
}