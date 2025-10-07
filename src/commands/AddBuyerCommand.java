package commands;

import services.UserService;

public class AddBuyerCommand implements Command {
    private final UserService userService;
    private final String name;
    private String result;

    public AddBuyerCommand(UserService userService, String name) {
        this.userService = userService;
        this.name = name;
    }

    @Override
    public void execute() {
        userService.addBuyer(name);
        result = "Buyer added: " + name;
    }

    @Override
    public String getResult() {
        return result;
    }
}
