package parsonschapter6Ej8;

public class Hexagram {
	private String[] lines = new String[6];
	private String[] unicodeLines = new String[6];
	
	public Hexagram() {
		for(var i = 0; i < 6; i++) {
			generarLinea(i);
		}
	}
	//Usamos var
	private void generarLinea(int index) {
		var coin = new Coins[3];
		for(var i = 0; i < 3; i++) {
			coin[i] = new Coins();
		}
		int caras = 0;
		for(var c : coin) {
			if(c.getFace().equals("cara")) {
				caras++;
			}
		}
		switch (caras) {

        case 0:
            lines[index] = "Old Yin (tres cruces)";
            unicodeLines[index] = "---- ✕ ----";
            break;

        case 1:
            lines[index] = "Young Yin (una cara)";
            unicodeLines[index] = "----   ----";
            break;

        case 2:
            lines[index] = "Young Yang (dos caras)";
            unicodeLines[index] = "-----------";
            break;

        case 3:
            lines[index] = "Old Yang (tres caras)";
            unicodeLines[index] = "---- ○ ----";
            break;

        default:
            lines[index] = "Error";
            unicodeLines[index] = "";
       }
		
	}
	 // Mostrar hexagrama completo
    public void mostrarHexagrama() {

        System.out.println("\n--- HEXAGRAMA COMPLETO ---");

        for (var i = 5; i >= 0; i--) {
            System.out.println(unicodeLines[i] + "   (" + lines[i] + ")");
        }
    }
}