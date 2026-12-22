void main() {
    double[] week = {3.5, 5.0, -1.0};
    double[] alias = week;
    week = new double[] {0.0, 0.0, 0.0};
}
// 배열은 {3.5, 5.0, -1.0}, {0.0, 0.0, 0.0} 두개 있다. 가비지 컬렉터가 치울 수 있는 것은 없다.