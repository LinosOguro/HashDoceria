package model;

import java.util.Objects;

public class Chocolate {

	public double comprimento;
	public double largura;
	public double altura;
	public double volume;
	public String tipo;
	public int peso;
	
	public void calcularVolume() {
		volume = comprimento * largura * altura;
	}

	@Override
	public String toString() {
		return "\nChocolate "
				+ "\nVolume=" + volume + " cm³"
				+ "\nTipo=" + tipo 
				+ "\nPeso=" + peso;
	}

	@Override
	public int hashCode() {
		if (volume >= 50 && volume <= 60) {
			return 0;
		}
		if (volume >= 100 && volume <= 110) {
			return 1;
		}
		if (volume >= 150 && volume <= 165) {
			return 2;
		}
		if (volume >= 200 && volume <= 220) {
			return 3;
		}
		return 4;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Chocolate other = (Chocolate) obj;
		return Double.doubleToLongBits(volume) == Double.doubleToLongBits(other.volume);
	}
}
