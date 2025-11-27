package com.foundjava.exercises83;

import java.util.Arrays;

public interface Transformable {
	public void switchDimensions();
	default public void resizeBy(double scaleFactor) {
		System.err.println
		("override this method to provide resizing behavior");
	}
	public static boolean isTransformable(Shape s) {
		boolean isTransformable = false;
		String interfaces =
		Arrays.toString(s.getClass().getInterfaces());
		if (interfaces.contains("Transformable")) {
			isTransformable = true;
		}
		return isTransformable;
	}
}
