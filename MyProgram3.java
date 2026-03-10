
public class MyProgram3 {

	public static void main (String[] args) {
		
		Conta contaCorrente = new Conta();
		contaCorrente.dono = "Juan";
		contaCorrente.limite = 20000;
		contaCorrente.numero = 4321;
		contaCorrente.saldo = 4000.0;
		
		System.out.println("é a conta do(a)" + contaCorrente.dono);
		System.out.println("Meu saldo é" + contaCorrente.saldo);
		
		
	}
}
	
	
