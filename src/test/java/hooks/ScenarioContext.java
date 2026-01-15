package hooks;

import io.cucumber.java.Scenario;

public class ScenarioContext {

    private static final ThreadLocal<Scenario> scenario = new ThreadLocal<>();

    public static void setScenario(Scenario sc) {
        scenario.set(sc);
    }

    public static Scenario getScenario() {
        return scenario.get();
    }

    public static void clear() {
        scenario.remove();
    }
}
