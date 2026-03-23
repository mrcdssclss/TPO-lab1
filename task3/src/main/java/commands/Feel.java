package commands;

import model.Person;

public class Feel implements Command {
    public Person person;
    public Person other;

    public Feel(Person person, Person other) {
        this.person = person;
        this.other = other;
    }

    @Override
    public void execute() {
        System.out.print(person.getName() + " должны чувствовать себя примерно " + person.description(person.getFeeling()) +
                " как " + other.getName() + " - " +other.description(other.getFeeling()));
    }
}
