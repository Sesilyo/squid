// [FILENAME]: Dispatcher.java

package com.seth.squid.controller;

import java.util.List;
import java.util.Optional;

import com.seth.squid.model.Command;
import com.seth.squid.model.BreadCrumb;
import com.seth.squid.model.ParsedInput;
import com.seth.squid.view.Messages;
import com.seth.squid.view.PrintBreadCrumb;

public class Dispatcher {
    private final BreadCrumb breadCrumb;

    public Dispatcher(BreadCrumb breadCrumb) {
        this.breadCrumb = breadCrumb;
    }

    // takes parsed CLI input and looks up the matching command
    // `ParsedInput` is a record
    public boolean dispatch(ParsedInput input) {
        Optional<Command> match = Command.fromFlag(input.flag());

        if (match.isEmpty()) {
            System.out.println(Messages.unknownCommand(input.flag()));
            return false;
        }
        return run(match.get(), input.args());
    }

    // checks the argument count of the valid command
    private boolean run(Command command, List<String> args) {
        int count = args.size();

        if (count < command.getMinArg() || count > command.getMaxArg()) {
            System.out.println(Messages.wrongArgCount(
                    command.getFlag(),
                    command.getUsage(),
                    command.getMinArg(),
                    command.getMaxArg(),
                    count));
            return false;
        }

        switch (command) {
            case VERSION  -> System.out.println(Messages.version());
            case COMMANDS -> System.out.println(Messages.commands());
            case CRUMBS   -> System.out.println(PrintBreadCrumb.format(breadCrumb));
            case INIT     -> { /* name lookup arrives with the data layer */ }
            default       -> System.out.println(Messages.todoRun(command.getFlag()));
        }

        return true;
    }
}
