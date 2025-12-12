package obp_pertsona;

import java.util.Objects;

public class Pertsona {
	
	private String izena,ogibidea;
	private int adina;
	private boolean bizirik=false;
	
	
	
	

	/**
	 * @param izena
	 * @param adina
	 */
	public Pertsona(String izena, int adina) {
		this.izena = izena;
		this.adina = adina;
		this.jaio();
	}
	
	public Pertsona(String izena, String ogibidea) {
		this.izena=izena;
		this.ogibidea=ogibidea;
	}
	
	public Pertsona() {
		this.jaio();
	}
	
	
	public void jaio () {
		System.out.println( this.izena+" jaio da");
		this.bizirik =true;
	}
	public void hil() {
		if(bizirik) {
			System.out.println( this.izena+" hil da");
			bizirik =false;
		}else {
			System.out.println("Pertsona honen jaiotza ez da erregistratu");
		}
		
	}
	public void hitzEgin() {
		System.out.println("Hitz egiten ari naiz!");
	}
	public void ibili() {
		System.out.println("Ibiltzen ari naiz!");
	}
	public void ikusi() {
		System.out.println("Ikusten zaitut!");
	}
	/**
	 * @return the izena
	 */
	public String getIzena() {
		return izena;
	}
	/**
	 * @param izena the izena to set
	 */
	public void setIzena(String izena) {
		this.izena = izena;
	}
	/**
	 * @return the ogibidea
	 */
	public String getOgibidea() {
		return ogibidea;
	}
	/**
	 * @param ogibidea the ogibidea to set
	 */
	public void setOgibidea(String ogibidea) {
		this.ogibidea = ogibidea;
	}
	/**
	 * @return the adina
	 */
	public int getAdina() {
		return adina;
	}
	/**
	 * @param adina the adina to set
	 */
	public void setAdina(int adina) {
		this.adina = adina;
	}
	/**
	 * @return the bizirik
	 */
	public boolean isBizirik() {
		return bizirik;
	}
	/**
	 * @param bizirik the bizirik to set
	 */
	public void setBizirik(boolean bizirik) {
		this.bizirik = bizirik;
	}

	@Override
	public String toString() {
		return "Pertsona [izena=" + izena + ", ogibidea=" + ogibidea + ", adina=" + adina + ", bizirik=" + bizirik
				+ "]";
	}
	
	public void inprimitu () {
		System.out.println("Pertsona [izena=" + izena + ", ogibidea=" + ogibidea + ", adina=" + adina + ", bizirik=" + bizirik
				+ "]");
	}

	@Override
	public int hashCode() {
		return Objects.hash(adina, bizirik, izena, ogibidea);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Pertsona other = (Pertsona) obj;
		return adina == other.adina && bizirik == other.bizirik && Objects.equals(izena, other.izena)
				&& Objects.equals(ogibidea, other.ogibidea);
	}
	
	

}
