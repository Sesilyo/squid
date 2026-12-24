// [FILENAME]: Dispatcher.java

package com.seth.squid.controller;

import java.util.List;

import com.seth.squid.model.Command;
import com.seth.squid.view.Messages;
import com.seth.squid.model.ParsedInput;

public class Dispatcher {
    // takes parsed CLI input and looks up the matching command
    // `ParsedInput` is a record
    public void dispatch(ParsedInput input) {
        Command.fromFlag(input.flag()).ifPresentOrElse(
                // if found: passes the matched `command` and the list to `run()`
                command -> run(command, input.args()),

                // if empty:
                () -> System.out.println(Messages.unknownCommand(input.flag())) // returns an `Optional<Command>`
        );
    }

    // checks the argument cound of the valid command
    private void run(Command command, List<String> args) {
        int count = args.size();

        if (count < command.getMinArg() || count > command.getMaxArg()) {
            System.out.println(Messages.wrongArgCount(
                    command.getFlag(), command.getMinArg(), command.getMaxArg(), count));
            return;
        }

        System.out.println(Messages.todoRun(command.getFlag()));
    }
}
