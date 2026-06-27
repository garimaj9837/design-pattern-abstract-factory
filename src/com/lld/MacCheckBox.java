package com.lld;

import com.lld.products.ICheckBox;

public class MacCheckBox implements ICheckBox {

	@Override
	public void renderCheckBox() {
		System.out.println("Using Mac Checkbox");
	}

}
