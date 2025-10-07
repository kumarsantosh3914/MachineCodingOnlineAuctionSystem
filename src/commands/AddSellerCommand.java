package commands;

import services.UserService;

public class AddSellerCommand implements Command {
    private final UserService userService;
    private final String name;
    private String result;

    public AddSellerCommand(UserService userService, String name) {
        this.userService = userService;
        this.name = name;
    }

    @Override
    public void execute() {
        userService.addSeller(name);
        result = "Seller added: " + name;
    }

    @Override
    public String getResult() {
        return result;
    }
}
