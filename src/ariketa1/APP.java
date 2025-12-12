package ariketa1;

import packariketa2.Produktua;

public class APP {

	public static void main(String[] args) {
		
		Produktua prod01 = new Produktua();
		Produktua prod02 = new Produktua("P01","Xagua","Xagu inalanbrikoa",5);
		
		prod01.setKodea("P00");
		prod01.setIzena("Teklatua");
		prod01.setDeskribapena("Teklatu inalambrikoa");
		prod01.setPrezioa(20);
		
		System.out.println(prod01 + " HasCode: "+prod01.hashCode());
		System.out.println(prod02+ " HasCode: "+prod02.hashCode());
		
		System.out.println(prod01.getKodea()+"-"+prod01.mota());
		System.out.println("Azkeneko prezioa da: "+prod01.azkenekoPrezioa());
		
		System.out.println(prod02.getKodea()+"-"+prod02.mota());
		System.out.println("Azkeneko prezioa da: "+prod02.azkenekoPrezioa());

		
		

	}

}
