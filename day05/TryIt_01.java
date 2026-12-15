void main() {
    String line = "부산,98,76";
    String[] parts = line.split(",");
    String name = parts[0];
    int nx = Integer.parseInt(parts[1]);
    int ny = Integer.parseInt(parts[2]);

    String formatted = "%s의 격자 좌표는 %d, %d입니다.".formatted(name,nx,ny);
    IO.println(formatted);

}