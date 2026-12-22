class App{
    void main() {
        Hygrometer room = new Hygrometer(40);
        IO.println(room.update(60) + " → " + room.humidity() + "%");
        IO.println(room.update(500) + " → " + room.humidity() + "%");
        IO.println(room.update(-1) + " → " + room.humidity() + "%");
        IO.println(room);
    }
}

class Hygrometer {
    private int humidity;

    Hygrometer(int humidity) {
        this.humidity = humidity;
    }

    int humidity() {
        return humidity;
    }

    boolean update(int value) {
        if (value < 0 || value > 100) {
            return false;
        }
        this.humidity = value;
        return true;
    }
    @Override
    public String toString() {
        return "습도계: " + humidity + "%";

    }
}