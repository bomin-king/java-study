interface Notifier {
    void send(String message);
}

class ConsoleNotifier implements Notifier {
    private int count = 0;

    @Override
    public void send(String message) {
        count++;
        IO.println("[화면 " + count + "번째] " + message);
    }
}

class FileNotifier implements Notifier {
    private int count = 0;
    private final List<String> lines = new ArrayList<>();

    @Override
    public void send(String message) {
        count++;
        lines.add(message);
        IO.println("[파일 " + count + "번째] " + message + " (지금까지 " + lines.size() + "줄 기록)");
    }
}

void main() {
    List<Notifier> notifiers = List.of(new ConsoleNotifier(), new FileNotifier());

    for (Notifier n : notifiers) {
        n.send("서울에 한파 주의보");
    }
    for (Notifier n : notifiers) {
        n.send("부산에 강풍 주의보");
    }
}