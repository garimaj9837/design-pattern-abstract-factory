package com.lld;

import com.lld.products.ITextBox;

public class MacTextBox implements ITextBox {

	@Override
	public void renderTextBox() {
		System.out.println("Using Mac TextBox");
	}

}
