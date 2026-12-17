void main() {
    report("서울", 3.0);
    report("부산", 12.5);
    report("제주", 22.0);

  IO.println(describe(3.0, true));
}

double toFahrenheit(double celsius) {
  return celsius * 9 / 5 + 32;
}

String describe(double temperature) {
  if (temperature < 5) {
    return "두꺼운 외투";
  } else if (temperature < 20) {
    return "겉옷";
  } else {
    return "반팔";
  }
}

String describe(double temperature, boolean raining) {
  String clothes = describe(temperature);
  if (raining) {
    return clothes + " + 우산";
  }
  return clothes;
}

void report(String region, double temperature) {
  double fahrenheit = toFahrenheit(temperature);
  String clothes = describe(temperature);
  IO.println(region + ": " + temperature + "도 (화씨 " + fahrenheit + "도), 추천 옷차림: "+ clothes);
}