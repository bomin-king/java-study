record Weather(String region, double temperature, int humidity) {

    String describe() {
        return region + ": " + temperature + "℃ (" + feeling() + "), 습도 " + humidity + "%";
    }

    String feeling() {
        if (temperature < 5) {
            return "추움";
        } else if (temperature < 20) {
            return "선선함";
        } else {
            return "따뜻함";
        }
    }

    boolean isHumid() {
        return humidity >= 70;
    }
}

void main() {
    Weather[] all = {
            new Weather("서울", 3.5, 45),
            new Weather("부산", 9.5, 60),
            new Weather("제주", 22.1 ,75)
    };
    for (Weather w : all) {
        String mark = w.isHumid() ? " [습함]" : "";
        IO.println(w.describe() + mark);
    }
}