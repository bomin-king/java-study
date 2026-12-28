interface Notifier {
    void send(String message);
}

abstract class BaseNotifier implements Notifier {
    private final String name;
    private int count = 0;

    BaseNotifier(String name) {
        this.name = name;
    }
    @Override
    public void send(String message) {
        count++;
        deliver("[" + name + " " + count + "번째] " + message);
    }

    abstract void deliver(String text);

    int count() {
        return count;
    }
}

class ConsoleNotifier extends BaseNotifier {
    ConsoleNotifier() {
        super("화면");
    }

    @Override
    void deliver(String text) {
        IO.println(text);
    }
}

class FileNotifier extends BaseNotifier {
    private final List<String> lines = new ArrayList<>();

    FileNotifier() {
        super("파일");
    }

    @Override
    void deliver(String text) {
        lines.add(text);
        IO.println(text + " (지금까지 " + lines.size() + "줄 기록)");
    }
}

class SmsNotifier extends BaseNotifier {
    SmsNotifier() {
        super("문자");
    }
    @Override
    void deliver(String text) {
        IO.println("(문자 발송) " + text);
    }
}

class UrgentNotifier extends ConsoleNotifier {
    @Override
    public void send(String message) {
        super.send("!!!" + message + "!!!");
    }
}

class AlertSevice {
    private final List<Notifier> notifiers;

    AlertSevice(List<Notifier> notifiers) {
        this.notifiers = notifiers;
    }

    void check(String region, double temperature) {
        if (temperature <= -12.0) {
            broadcast(region + "에 한파 주의보 (" + temperature + "℃)");
        } else if (temperature >= 33.0) {
            broadcast(region + "에 폭염 주의보 (" + temperature + "℃)");
        } else if ( temperature <= 0.0 && temperature > -12.0 ) {
            broadcast(region + "에 결빙 주의보 (" + temperature + "℃)");
        }
    }

    private void broadcast(String message) {
        for (Notifier n : notifiers) {
            n.send(message);
        }
    }
}

void main() {
    FileNotifier file = new FileNotifier();
    AlertSevice service = new AlertSevice(List.of(new ConsoleNotifier(), file, new UrgentNotifier(), new SmsNotifier()));

    service.check("서울", -13.5);
    service.check("부산", 9.5);
    service.check("대구", 35.2);
    service.check("인천", -2.0);

    IO.println("파일 알림이 보낸 횟수: " + file.count());
}