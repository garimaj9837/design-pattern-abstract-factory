package com.lld;

import com.lld.products.ITextBox;

public class WindowTextBox implements ITextBox {

	@Override
	public void renderTextBox() {
		System.out.println("Using Windows TextBox");
	}

}
