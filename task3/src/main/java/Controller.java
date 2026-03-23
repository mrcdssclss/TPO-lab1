import commands.Command;

import java.util.ArrayList;
import java.util.List;

public class Controller {

    public final List<Command> commands;

    public Controller() {
        this.commands = new ArrayList<>();
    }

    public void addCommand(Command command) {
        commands.add(command);
    }
    public void execute(){
        for (Command command : commands) {
            command.execute();
        }
    }
}
