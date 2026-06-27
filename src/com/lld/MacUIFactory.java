package com.lld;

import com.lld.products.IButton;
import com.lld.products.ICheckBox;
import com.lld.products.ITextBox;

public class MacUIFactory implements I_UI_Factory {

	@Override
	public IButton createButton() {
		return new MacButton();
	}

	@Override
	public ICheckBox createCheckBox() {
		return new MacCheckBox();
	}

	@Override
	public ITextBox createTextBox() {
		return new MacTextBox();
	}

}
