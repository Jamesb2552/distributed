package assignment1;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;


@SuppressWarnings("serial")
public class CalculatorImplementation extends UnicastRemoteObject implements Calculator {
	
	private Stack<Integer> stack;
	
	//Algorithm to find the GCD
	private int EuclideanAlgorithm(int a, int b) {
	    while (b != 0) {
	        int temp = b;
	        b = a % b;
	        a = temp;
	    }
	    return Math.abs(a);
	}
	
	//Calculator Constructor 
	protected CalculatorImplementation() throws RemoteException {
		super();
		stack = new Stack<>();
	}
	
	//Pushes a value onto the stack
	@Override
	public void pushValue(int val) throws RemoteException {
		stack.push(val);

	}
	//Runs the operation on the stack 
	@Override
	public void pushOperation(String operator) throws RemoteException {
		int result = 0;
		
		if (stack.isEmpty()) {
			return;
		}
		
		List<Integer> values = new ArrayList<>();
	    while (!stack.isEmpty()) {
	        values.add(stack.pop());
	    }
		
		switch(operator) {
		case "min":
			result = values.stream().min(Integer::compare).get();
            break;
            
		case "max":
			result = values.stream().max(Integer::compare).get();
            break;
        
		case "lcm":
			result = values.getFirst();
			for (int i = 1; i < values.size(); i++) {
				result = Math.abs(result * values.get(i)) / EuclideanAlgorithm(result, values.get(i));
			}
			break;
			
		case "gcd":
			result = values.getFirst();
		for (int i = 1; i < values.size(); i++) {
			result = EuclideanAlgorithm(result, values.get(i));
			}
			break;
		}
		stack.push(result);

	}
	//Pops the top value of the stack
	@Override
	public int pop() throws RemoteException {
		return stack.pop();
	}
	//Checks to see if the stack is empty or not
	@Override
	public boolean isEmpty() throws RemoteException {
		return stack.empty();
	}
	//Pops the top after the stack after a specified time
	@Override
	public int delayPop(int millis) throws RemoteException {
		try {
	        Thread.sleep(millis);
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	    return pop();
	}

}
