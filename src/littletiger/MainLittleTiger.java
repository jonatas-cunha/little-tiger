package littletiger;
import java.util.*;

public class MainLittleTiger {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Seja welcome to Little Tiger! 🐯\nAqui vc so ganha\n");
		
		LittleTiger lt = new LittleTiger();
		
		String escolha = "";
		
		while (true) {
			escolha = status(lt, sc);
			comando(lt, escolha, sc);
			System.out.println("\n\n");
		}
	}
	
	
	public static String status(LittleTiger lt, Scanner sc) {
		System.out.println(lt.toString());
		
		return sc.next().toUpperCase();
	}
	
	public static void comando(LittleTiger lt, String opc, Scanner sc) {
		switch (opc) {
		case "S":
			lt.sortear();
			break;
		case "Q":
			sair();
			break;
		default:
			System.out.println("Opção inválida!");
		}
	}
	
	private static void sair() {
		System.out.println("\nSinto muito que vc saiu do nosso sistema.\n"
				+ "Se voce nao tem nada, tudo que vc ganha eh lucro\n"
				+ "Volte depois te amo");
		System.exit(0);
	}
}
