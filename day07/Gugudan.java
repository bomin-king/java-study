void main() {
    for (int dan = 2; dan <= 3; dan++) {
        IO.println("[" + dan  + "단]");
        for (int n = 1; n <=9; n++) {
            IO.println(dan + " x " + n + " = " + (dan * n));
        }
    }
}