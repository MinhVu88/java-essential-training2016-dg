package main.java.com.linkedinlearning.jet2016dg.ch10;

public class Ligurian extends Olive {
	public Ligurian() {
		super(OliveName.LIGURIAN, OliveColor.BLACK, 5);
	}

	@Override
	public String getOrigin() {
		return "Japan";
	}
}
