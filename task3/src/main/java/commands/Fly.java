package commands;

import java.util.List;

public class Fly{
    List<String> object;

    public Fly(List<String> object) {
        this.object = object;
    }

    public void execute() {
        System.out.println("отчего ваш " + object.get(0) + " и " + object.get(1) + " вылетают прочь");
    }

}
