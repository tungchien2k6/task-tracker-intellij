public class Main {
    public static void main(String[] args) {

        TaskManager.initializeFile();

        if (args.length == 0) {
            System.out.println("No command provided");
            return;
        }

        String command = args[0];

        switch (command) {
            case "add":
                System.out.println("Add command detected");
                break;
            case "list" :
                System.out.println("List command detected");
                break;
            default:
                System.out.println("Unknown command");
        }
    }
}