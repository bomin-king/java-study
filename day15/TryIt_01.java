enum Precipitation {
    NONE ("0", "없음"),
    RAIN ("1", "비"),
    RAIN_SNOW ("2", "비/눈"),
    SNOW ("3", "눈"),
    SHOWER("4", "소나기");

    private final String code;
    private final String label;

    Precipitation(String code, String label) {
        this.code = code;
        this.label = label;
    }

    String label() {
        return label;
    }

    static Precipitation fromCode(String code) {
        for (Precipitation p : values()) {
            if (p.code.equals(code)) {
                return p;
            }
        }
        return null;
    }
}

String advice(Precipitation p) {
    return switch (p) {
        case NONE -> "우산은 두고 나가세요";
        case RAIN -> "우산을 챙기세요";
        case RAIN_SNOW -> "우산을 챙기고 미끄럼에 주의하세요";
        case SNOW -> "따뜻하게 입고 미끄럼에 주의하세요";
        case SHOWER -> "잠시 많은 비가 예상됩니다. 우산을 챙기세요";
    };
}

void main() {
    String[] codes = {"0", "1", "2", "3", "4"};
    for (String code : codes) {
        Precipitation p = Precipitation.fromCode(code);
        IO.println("코드 " + code + " → " + p + "(" + p.label() + "): " + advice(p));
    }
}