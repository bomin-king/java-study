record Region(String name, int nx, int ny, int humidity,double temperature) {
}

String summary(Region w) {
    return w.name() + " " + w.temperature() + "℃ / " + w.humidity() + "%";
}
void main() {
    Region seoul = new Region("서울", 60, 127, 45, 3.5);
    Region busan = new Region("부산", 98, 76, 60, 9.5);
    Region jeju = new Region("제주", 52, 38, 70, 12.1);

    IO.println(summary(seoul));
    IO.println(summary(busan));
    IO.println(summary(jeju));
}