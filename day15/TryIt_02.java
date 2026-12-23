enum Season {
    SPRING, SUMMER, AUTUMN, WINTER
}

Season of(int month) {
    return switch (month) {
        case 3, 4, 5 -> Season.SPRING;
        case 6, 7, 8 -> Season.SUMMER;
        case 9, 10, 11 -> Season. AUTUMN;
        default -> Season.WINTER;
    };
}

void main () {
    IO.println(of(3) + " " + of(6) + " " + of(9) + " " + of(12));
}