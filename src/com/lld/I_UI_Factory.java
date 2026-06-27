package com.lld;

import com.lld.products.IButton;
import com.lld.products.ICheckBox;
import com.lld.products.ITextBox;

public interface I_UI_Factory {
	
	IButton createButton();
	ICheckBox createCheckBox();
	ITextBox createTextBox();

}
