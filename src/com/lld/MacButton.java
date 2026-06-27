package com.lld;

import com.lld.products.IButton;

public class MacButton implements IButton {

	@Override
	public void renderButton() {
		System.out.println("Using Mac Button");
	}

}
