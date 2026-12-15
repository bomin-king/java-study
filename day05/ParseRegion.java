void main() {
  String line = "서울,60,127";

  String[] parts = line.split(",");
  String name = parts[0];
  int nx = Integer.parseInt(parts[1]);
  int ny = Integer.parseInt(parts[2]);

  IO.println("지역: " + name);
  IO.println("격자: " + nx + ", " + ny);
  IO.println("nx + ny = " + (nx + ny));

  double temperature = 3.2;
  int humidity = 45;

  String sentence = name + "의 현재 기온은 " + temperature + "도, 습도는 " + humidity + "%입니다.";
  IO.println(sentence);

  String formatted = "%s의 현재 기온은 %.1f도, 습도는 %d%%입니다.". formatted(name, temperature, humidity);
  IO.println(formatted);

  String report = """
          [날씨 보고]
          지역: %s
          기온: %.1f도
          """.formatted(name, temperature);
  IO.println(report);
}