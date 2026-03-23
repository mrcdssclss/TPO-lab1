package model;

public class Speed {
    private SpeedAmount amount;

    public Speed(SpeedAmount amount) {
        this.amount = amount;
    }
    public SpeedAmount getSpeed() {
        return amount;
    }
    public void setSpeed(SpeedAmount amount) {
        this.amount = amount;
    }

    public String description(SpeedAmount amount) {
        if (amount == SpeedAmount.FIRST) {
            return "первую";
        } else if (amount == SpeedAmount.FOURTH) {
            return "четвертой";
        }
        return "третьей";
    }

}
