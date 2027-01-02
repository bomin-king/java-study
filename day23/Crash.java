void main() {
    IO.println("기온을 숫자로 바꿉니다.");
    double temp = parse("3.5도");
    IO.println("기온: " + temp);
}

double parse(String text) {
    return Double.parseDouble(text);
}