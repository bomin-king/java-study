class ObjectBox {
    private final Object value;

    ObjectBox(Object value) {
        this.value = value;
    }
    Object get() {
        return value;
    }
}

void main() {
    ObjectBox nameBox = new ObjectBox("서울");
    String name = (String) nameBox.get();
    IO.println(name);

    ObjectBox tempBox = new ObjectBox(3.5);
    String wrong = (String) tempBox.get();
    IO.println(wrong);
}