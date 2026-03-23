package commands;

import model.Speed;
import model.SpeedAmount;

public class Change implements Command{
    private Speed speed;
    public Change(Speed speed) {
        this.speed = speed;
    }

    @Override
    public void execute() {
        System.out.println("переключаетесь c " + speed.description(speed.getSpeed()));
        speed.setSpeed(SpeedAmount.FIRST);
        System.out.println("на " + speed.description(speed.getSpeed()) + " вместо " + speed.description(SpeedAmount.THIRD));
    }


}
