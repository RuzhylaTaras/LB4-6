package ua.university.chef.controller.command;


public interface Command {
    void execute();

    String getDescription();
}