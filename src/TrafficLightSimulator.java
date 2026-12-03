public class TrafficLightSimulator {
    private TrafficLight currentColour;

    public TrafficLightSimulator() {
        this.currentColour = TrafficLight.RED;
    }

    public TrafficLight getCurrentColour() {
        return currentColour;
    }

    public void changeColour(TrafficLight colour) {
        switch(colour) {
            case RED:
                currentColour = TrafficLight.GREEN;
                break;
            case GREEN:
                currentColour = TrafficLight.YELLOW;
                break;
            case YELLOW:
                currentColour = TrafficLight.RED;
        }
    }

    @Override
    public String toString() {
        return "Current light: " + currentColour;
    }
}
