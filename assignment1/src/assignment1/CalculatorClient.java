package assignment1;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class CalculatorClient {
	private static final String ANSI_BOLD = "\033[1m";
    private static final String ANSI_RESET = "\033[0m";
    
	public static void main(String args[])
	{
		try {
			Registry registry = LocateRegistry.getRegistry("localhost", 1099);
			
			Calculator stub = (Calculator) registry.lookup("Calculator");
			
            Scanner scanner = new Scanner(System.in);
            boolean running = true;

            while (running) {
                System.out.println("Choose an option: ");
                System.out.println("1 - Push Value");
                System.out.println("2 - Push Operation (min, max, gcd, lcm)");
                System.out.println("3 - Pop");
                System.out.println("4 - Check if empty");
                System.out.println("5 - Delayed Pop");
                System.out.println("0 - Exit");
                System.out.print("Option: ");
                int option = Integer.parseInt(scanner.nextLine());
                System.out.println();
                System.out.println();
                
                //Code to parse and run the input
                switch (option) {
                    case 1:
                        System.out.print("Enter value to push: ");
                        int value = Integer.parseInt(scanner.nextLine());
                        stub.pushValue(value);
                        System.out.println(ANSI_BOLD + "[Client] Pushed value: " + value + ANSI_RESET);
                        break;
                    case 2:
                        System.out.print("Enter operation (min, max, gcd, lcm): ");
                        String op = scanner.nextLine();
                        stub.pushOperation(op);
                        System.out.println(ANSI_BOLD + "[Client] Pushed Operator: " + op + ANSI_RESET);
                        break;
                    case 3:
                        System.out.println(ANSI_BOLD + "[Client] Popped value: " + stub.pop() + ANSI_RESET);
                        break;
                    case 4:
                        System.out.println(ANSI_BOLD + "Stack empty? " + stub.isEmpty() + ANSI_RESET);
                        break;
                    case 5:
                    	System.out.print("Enter milliseconds to delay pop: ");
                    	int mil = Integer.parseInt(scanner.nextLine());
                        System.out.println(ANSI_BOLD + "[Client] Popped value: " + stub.delayPop(mil) + " after " + mil + " milliseconds" + ANSI_RESET);
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option");
                }
            }

            scanner.close();
            System.out.println(ANSI_BOLD + "Client exited" + ANSI_RESET);
			
		}
		catch(Exception ae)
        {
            System.out.println(ae);
        }
	}	
}
