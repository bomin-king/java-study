double[] findTemps(String region) {
    if (region.equals("서울")) {
        return new double[] {3.5, 5.0, -1.0};
    }
    return null;
}

void main() {
    double[] seoul = findTemps("서울");
    IO.println("서울: " + seoul.length + "개");

    double[] mars = findTemps("화성");
    if (mars != null) {
        IO.println("화성: " + mars.length + "개");
    } else {
        IO.println("화성: 자료 없음");
    }
    IO.println("확인하고 쓰면?");
    if (mars != null) {
        IO.println(mars.length);
    }
    IO.println("이 줄도 실행");
}