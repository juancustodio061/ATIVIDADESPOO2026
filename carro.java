package carrot;


public class carro {

	private String cor;
	private String marca;
	private String modelo;
	private String placa;
	private String combustivel;
	private boolean movimento ;
	private boolean ligado;
	
	
	
	 public String getCor() {
		 return cor;
	 }
	
	
	 
	 void acelerar() {
		if (this.ligado) {
			this.movimento = false;
		}else {
			this.movimento = true;
		}
	
	}
	
	void freiar () {
		this.movimento = false	; 
	}
	
	void ligar () {
		this.ligado = true;
	}
	
	void desligar () {
		this.ligado = false;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setCor(String cor) {
		this.cor = modelo;
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getCombustivel() {
		return combustivel;
	}

	public void setCombustivel(String combustivel) {
		this.combustivel = combustivel;
	}

	public boolean isMovimento() {
		return movimento;
	}

	public void setMovimento(boolean movimento) {
		this.movimento = movimento;
	}

	public boolean isLigado() {
		return ligado;
	}

	public void setLigado(boolean ligado) {
		this.ligado = ligado;
	}


	
}
