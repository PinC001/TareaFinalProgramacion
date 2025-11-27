package parsonschapter6Ej7;


import java.util.Random;

public class Coins {
	
	private String face;
	private Random rand = new Random();
	
	public Coins() {
		flip();
	}
	public void flip() {
		if(rand.nextBoolean()) {
			face = "cara";
		} else {
			face = "sello";
		}
	}
	public String getFace() {
		return face;
	}
	public void setFace(String face) {
		this.face = face;
	}
}
