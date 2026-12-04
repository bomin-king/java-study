void main() {
    int today = 3;
    int tomorrow = 8;

    int temp = today;
    today = tomorrow;
    tomorrow = temp;
    IO.println("오늘: " + today);
    IO.println("내일: " + tomorrow);
}