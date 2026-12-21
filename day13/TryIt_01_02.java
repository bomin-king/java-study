record Region(String name, int nx, int ny, int humidity) {
}

void main() {
    Region seoul = new Region("서울", 60, 127, 45);
    Region busan = new Region("부산", 98, 76, 60);
    Region jeju = new Region("제주", 52, 38, 70);

    IO.println(seoul);
    IO.println(busan);
    IO.println(jeju);

    Region[] all = {seoul, busan, jeju};
    Region humidity = all[0];
    for (Region h : all) {
        if (h.humidity() > humidity.humidity()) {
            humidity = h;
        }
    }
    IO.println("가장 습한 곳: " + humidity.name() + "(" + humidity.humidity() + "%)");
}

