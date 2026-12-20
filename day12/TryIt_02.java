double[] noFreezing(double[] temps) {
  double[] result = temps.clone();
  for (int i = 0; i < result.length; i++) {
    if (result[i] < 0) {
      result[i] = 0.0;
    }
  }
  return result;
}

void main() {
  double[] week = {3.5, -2.0, -1.0, 4.0};
  double[] SpringWeek = noFreezing(week);
  IO.println(Arrays.toString(week));
  IO.println(Arrays.toString(SpringWeek));
}