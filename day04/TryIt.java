void main() {
    IO.println(2 + 3 * 4);      //(3 * 4) + 2 = 14
    IO.println((2 + 3) * 4);    // 5 * 4 = 20
    IO.println("기온: " + 3 + 2); // 기온: 3 + 2 로 출력되나? -> 정답은 기온: 32로 출력
    IO.println("기온: " + (3 + 2)); // 기온: 5 로 출력
    IO.println(7 / 2);      // 3
}