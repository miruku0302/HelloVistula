public class TrafficLightMain {

    public static void main(String[] args) throws InterruptedException {
        TrafficLightSimulator simulator = new TrafficLightSimulator();
        System.out.println(simulator.toString());

        while (true) {
            Thread.sleep(1000);
            simulator.changeColour(simulator.getCurrentColour());
            System.out.println(simulator.toString());
        }
    }
}
