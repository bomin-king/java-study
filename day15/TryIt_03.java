sealed interface Alert permits HeatWave, HeavyRain, Clear, ColdWave {
}

record HeatWave (double temperature) implements Alert {
}

record HeavyRain (double rainfall) implements Alert {
}

record Clear () implements Alert {
}

record ColdWave(double temperature) implements Alert {
}

String message(Alert alert) {
    return switch (alert) {
        case HeatWave h -> "폭엽 주의! 현재 " + h.temperature() + "℃";
        case HeavyRain r -> "호우 주의! 시간당 " + r.rainfall() + "mm";
        case Clear c -> "특보 없음";
        case ColdWave w -> "한파 주의! 현재 " + w.temperature() + "℃";
    };
}

void main() {
    Alert[] alerts = {
            new HeatWave(35.2),
            new HeavyRain(42.0),
            new Clear (),
            new ColdWave(-4.0)
    };
    for (Alert alert : alerts) {
        IO.println(message(alert));
    }
}