package com.lld;

public class AbstractFactoryApplication {

	public static void main(String args[]) {
		
		//now client code
		UIRender uiRender=new UIRender(new WindowUIFactory());
		
		uiRender.toggle(new MacUIFactory()); //using this toggle all products will change to Mac
		
		//Before client code
		
//		Button button;
//		Checkbox checkbox;
		
//		TextBox textBox;
//
//		if (os.equals("WINDOWS")) {
//		    button = new WindowsButton();
//		    checkbox = new WindowsCheckbox();
//		    textBox = new WindowsTextBox();
//		} else if (os.equals("MAC")) {
//		    button = new MacButton();
//		    checkbox = new MacCheckbox();
//		    textBox = new MacTextBox();
//		}
	
	}

}
