package com.lld;

import com.lld.products.IButton;
import com.lld.products.ICheckBox;
import com.lld.products.ITextBox;

public class WindowUIFactory implements I_UI_Factory {

	@Override
	public IButton createButton() {
		return new WindowButton();
	}

	@Override
	public ICheckBox createCheckBox() {
		return new WindowCheckBox();
	}

	@Override
	public ITextBox createTextBox() {
		return new WindowTextBox();
	}

}
