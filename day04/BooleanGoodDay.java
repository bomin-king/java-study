void main() {
    boolean raining = false;
    int temperature = 0;
    boolean goodDay = !raining && temperature >=10 && temperature <=25;
  IO.println("굿데이 지수: " + goodDay);

}