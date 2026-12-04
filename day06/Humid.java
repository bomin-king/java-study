void main() {
    int humidity = 45;

    if (humidity >= 80) {
        IO.println("습함");
    } else if (humidity >= 40) {
        IO.println("쾌적");
    } else {
        IO.println("건조 ");
    }
}