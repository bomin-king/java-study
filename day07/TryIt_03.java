void main() {
    int[]temps = {3, -2, 0, -5, 4, 7, -1};

    int belowZero = 0;
    for (int temp : temps) {
        belowZero++;
        if (temp < 0) {
            IO.println("처음으로 영하가 된 날: " + belowZero + "번째 날: " + temp + "도");
            break;
        }
    }
}