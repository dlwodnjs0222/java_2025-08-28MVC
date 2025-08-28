package test2;

import java.lang.reflect.InvocationTargetException;

public class Main {

	public static void main(String[] args) {
		String handlerClassName = "test2.HelloCommandHandler";
		
		try {
			Class<?> handlerClass = Class.forName(handlerClassName);
			CommendHandler handlerInstance = 
					(CommendHandler) handlerClass.getDeclaredConstructor().newInstance();
			handlerInstance.execute();
		} catch (ClassNotFoundException | 
				InstantiationException | 
				IllegalAccessException | 
				IllegalArgumentException | 
				InvocationTargetException | 
				NoSuchMethodException | 
				SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
