package com.lld;

import com.lld.products.ICheckBox;

public class WindowCheckBox implements ICheckBox {

	@Override
	public void renderCheckBox() {
		System.out.println("Using Windows Checkbox");
	}

}
