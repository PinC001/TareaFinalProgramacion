package parsonschapter6Ej8;

public class App {

	public static void main(String[] args) {
		//Array de las coins
		var coins = new Coin[3];
		//Lanzamiento de las 3 monedas
		for(var i = 0; i < 3; i++) {
			coins[i] = new Coin();
		}
		//Contador del numero de caras
		int caras = 0;
		for(var c : coins) {
			if(c.getFace().equals("cara")) {
				caras++;
			}
		}
		String lineName;
		String unicodeLine;
		
		switch(caras) {
		case 0:
			lineName = "Old Yin line (cero caras)";
			unicodeLine = "---- x ----";
			break;
		case 1:
			lineName = "Young Yin line (una cara)";
			unicodeLine = "----   ----";
			break;
		case 2:
			lineName = "Young Yang line (dos caras)";
			unicodeLine = "-----------";
			break;
		case 3:
			lineName = "Old Yang line (tres caras)";
			unicodeLine = "---- o ----";
			break;
		default:
			lineName = "Error";
			unicodeLine = "";
		}
		
		System.out.println("Lanzamientos: ");
	    for (var c : coins) {
	        System.out.println(" - " + c.getFace());
	    }
	    System.out.println("\nHexagram line:");
        System.out.println(lineName);
        System.out.println(unicodeLine);
	}
}