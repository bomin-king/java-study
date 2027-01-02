void main() {
    String[] inputs = {"3.5", "3.5도", "-2", "", "영하"};
    double sum = 0;
    int count = 0;

    for (String text : inputs) {
      try {
        double temp = Double.parseDouble(text);
        IO.println("'" + text + "' -> " + temp);
        sum += temp;
        count++;
      } catch (NumberFormatException e) {
        IO.println("'" + text + "' 는 숫자가 아니라서 건너뜁니다.");
      }
    }
  IO.println("올바른 값 " + count + "개, 평균 " + (sum / count));

    double[] week = {3.5, 5.0, -1.0};
    String[] picks = {"-1", "7", "하나"};
    for (String pick : picks) {
      try {
        int index = Integer.parseInt(pick);
        IO.println(index + "번 칸: " + week[index]);
      } catch (NumberFormatException e) {
        IO.println("'" + pick + "' 는 번호가 아닙니다.");
      } catch (ArrayIndexOutOfBoundsException e) {
        IO.println(pick + "번 칸은 없습니다.(" + e.getMessage() + ")");
      } finally {
        IO.println(" - '" + pick + "' 처리 끝");
      }
    }
}