class Maybe<T> {
    private final T value;

    Maybe(T value) {
        this.value = value;
    }
    boolean hasValue() {
        return value != null;
    }

    T orElse(T fallback) {
        if (value == null) {
            return fallback;
        }
        return value;
    }
}

void main() {
    Maybe<String> some = new Maybe<>("서울");
    Maybe<String> none = new Maybe<>(null);
    IO.println(some.hasValue() + " " + some.orElse("없음"));
    IO.println(none.hasValue() + " " + none.orElse("없음"));
}