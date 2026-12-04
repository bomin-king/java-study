void main() {
  int a = 3725;
  int hour = a / 3600;
  int min = (a % 3600) / 60;
  int sec = a % 60;
  IO.println(a + "초= " +  hour + ":" + min + ":" + sec );
}