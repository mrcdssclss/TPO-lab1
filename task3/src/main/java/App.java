import commands.*;
import model.*;

import java.util.ArrayList;

public class App {

    public static void main(String[] args) {

        Person you = new Person("Когда вы", Feeling.LAZY);
        Person finalYou = new Person("вы", Feeling.SAME);
        Car cars = new Car("другие машины");
        Person ford = new Person("Форд Префект", Feeling.SHOCK);

        Speed speed = new Speed(SpeedAmount.FOURTH);

        ArrayList<String> objects = new ArrayList<String>();
        objects.add("двигатель ");
        objects.add("мозги ");

        Controller scenario = new Controller() {{

            addCommand(new Ride(you, cars));

            addCommand(() ->
                    System.out.print(", чувствуя, как вы довольны собой")
            );

            addCommand(() ->
                    System.out.print(", и вдруг случайно ")
            );

            addCommand(new Change(speed));

            addCommand(() ->
                    System.out.print(", отчего ваш ")
            );

            addCommand(() ->
                    new Fly(objects)
            );
            addCommand(new Feel(finalYou, ford));
        }};

        scenario.execute();
    }
}