package assignment1;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorServer {
	public static void main(String[] args) {
		try {
			CalculatorImplementation calc = new CalculatorImplementation();
			
			Registry registry = LocateRegistry.createRegistry(1099);
			
			registry.rebind("Calculator", calc);
			System.out.println("Server ready");
		}
		catch(Exception ae)
        {
            System.out.println(ae);
        }
	}
}
