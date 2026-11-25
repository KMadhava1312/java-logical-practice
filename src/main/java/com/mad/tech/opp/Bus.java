package com.mad.tech.opp;

public abstract class Bus {
	
	abstract void engine();

	void breaks() {
		System.out.println("Breaks applied bus stopped");
	}

	void wheels() {
		System.out.println("Bus will have 6 wheels");
	}

}
