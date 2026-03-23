package commands;

import model.Car;
import model.Person;

public class Ride implements Command {
    private final Person person;
    private final Car car;

    public Ride(Person person, Car car) {
        this.person = person;
        this.car = car;
    }

    @Override
    public void execute(){
        System.out.println(person.getName() + " мчитесь по шоссе, " + person.description(person.getFeeling()) + " обгоняя " + car.getName());
    }
}
