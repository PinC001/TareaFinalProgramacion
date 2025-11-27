package parsonschapter6Ej56;

import java.util.Random;

public class Coin {
	
	private String face;
	private Random rand = new Random();
	
	public Coin() {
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
