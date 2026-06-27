package com.lld;

import com.lld.products.IButton;
import com.lld.products.ICheckBox;
import com.lld.products.ITextBox;

public class UIRender {
	IButton button;
	ICheckBox checkbox;
	ITextBox textbox;
	
	UIRender(I_UI_Factory factory){
		this.button=factory.createButton();
		this.checkbox=factory.createCheckBox();
		this.textbox=factory.createTextBox();
		render();
	}
	void render() {
		button.renderButton();
		checkbox.renderCheckBox();
		textbox.renderTextBox();
	}
	
	void toggle(I_UI_Factory factory){
		this.button=factory.createButton();
		this.checkbox=factory.createCheckBox();
		this.textbox=factory.createTextBox();
		render();
	}

}
