void main() {
    String date = "20261128";
    String time = "1400";

    String year = date.substring(0, 4);
    String month = date.substring(4, 6);
    String day = date.substring(6, 8);

    String hour = time.substring(0,2);
    String minute = time.substring(2,4);

    IO.println(year + "년 " + month + "월 " + day + "일 " + hour + ":" + minute);
}