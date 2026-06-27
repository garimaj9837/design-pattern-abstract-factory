package com.lld;

import com.lld.products.IButton;

public class WindowButton implements IButton {

	@Override
	public void renderButton() {
		System.out.println("Using Windows Button");
	}

}
