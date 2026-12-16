void main() {
    int[] temps = {3, -2, 0, -5, 4, 7, -1};

    int coldDays = 0;
    for (int temp : temps) {
        if (temp < 0) {
            coldDays++;
        }
    }
    IO.println("영하인 날: " + coldDays + "일");
}