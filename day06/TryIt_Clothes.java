void main() {
  int temperature = 3;

  if (temperature < 20) {
    IO.println("겉옷을 챙기세요.");
  } else if (temperature < 5) {
    IO.println("두꺼운 외투를 입으세요."));
  } else {
    IO.println("반팔이면 충분해요.");
  }

  boolean raining = true;
  if (raining) {
    IO.println("우산도 챙기세요.");
  }

  String feeling = temperature < 0 ? "영하" : "영상";
  IO.println("지금은" + feeling + "입니다.");

// 결과: TryIt_Clothes.java:7: error: ';' expected
  //    IO.println("두꺼운 외투를 입으세요."));
  //                               ^
  //TryIt_Clothes.java:18: error: reached end of file while parsing
  //  IO.println("지금은" + feeling + "입니다.");
  //                                       ^
  //2 errors
  //error: compilation failed
// 이유: 조건은 위에서부터 충족되는지 확인하는데 더 큰 범위부터 충족되면 하위 범위까지 도달하지 못한다.