package main.java.com.linkedinlearning.jet2016dg.ch12.Javadoc_1201;

public class Ligurian extends Olive {
	public Ligurian() {
		super(OliveName.LIGURIAN, OliveColor.BLACK, 5);
	}

	@Override
	public String getOrigin() {
		return "Italy";
	}
}
