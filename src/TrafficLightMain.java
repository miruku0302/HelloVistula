public class TrafficLightMain {

    public static void main(String[] args) {
        TrafficLightSimulator simulator = new TrafficLightSimulator();
        System.out.println(simulator.toString());

        for (int i = 0; i < 6; i++) {
            simulator.changeColour(simulator.getCurrentColour());
            System.out.println(simulator.toString());
        }
    }
}
