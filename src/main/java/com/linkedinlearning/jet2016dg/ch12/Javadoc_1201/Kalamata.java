package main.java.com.linkedinlearning.jet2016dg.ch12.Javadoc_1201;

public class Kalamata extends Olive {
	public Kalamata() {
		super(OliveName.KALAMATA, OliveColor.PURPLE, 2);
	}

	@Override
	public String getOrigin() {
		return "Greece";
	}
}
