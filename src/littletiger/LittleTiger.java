package littletiger;
import java.util.*;

public class LittleTiger {
	private final String[] emojis = {"♠️", "♥️", "♦️", "♣️", "🃏"};
	
	private double saldo;
	private double desconto;
	private String[] ultimoSorteio = {"❓", "❓", "❓"};
	
	
	
	public LittleTiger() {
		this.saldo = 25;
		this.desconto = 1.0;
	}
	
	
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("🎰 SORTEIO TIGROSO 🎰\n\n");
		sb.append("    ");
		sb.append(String.join(" | ", this.ultimoSorteio));
		sb.append("    \n\n");
		sb.append("💵 R$ " + String.format("%.2f", this.saldo) + "\n");
		
		if (this.saldo < this.desconto) {
			sb.append("❗ SALDO INSUFICIENTE\n");
		}
		
		return sb.toString();
	}
	
	
	public boolean sortear() {
		if (this.saldo < 2) return false;
		
		Random random = new Random();
		
		for (int i = 0; i < this.ultimoSorteio.length; i++) {
			int rd = random.nextInt(this.emojis.length);
			this.ultimoSorteio[i] = this.emojis[rd];
		}
		this.atualizarSaldo();
		
		return true;
	}
	
	public void atualizarSaldo() {
		int[] ocorrencias = new int[this.emojis.length];
		
		
		for (String s : this.ultimoSorteio) {
			for (int i = 0; i < this.emojis.length; i++) {
				if (s.equals(emojis[i])) {
					ocorrencias[i]++;
				}
			}
		}
		
		double valor = 0;
		for (int oc : ocorrencias) {
			// FAZER LOGICA DO CORINGA!!!!
			valor += (oc - 1) * (oc - 1);
		}
			
		this.saldo += valor;
		
		/*
		Set<String> set = new HashSet<>(Arrays.asList(this.ultimoSorteio)); 
		
		if (set.size() == this.ultimoSorteio.length)
			this.saldo -= this.desconto;
		else if (set.size() == this.ultimoSorteio.length - 1)
			this.saldo += 0.25;
		else if (set.size() == this.ultimoSorteio.length - 2)
			this.saldo += 2;
		*/
	}
}
