package obp_pertsona;



public class APP {

	public static void main(String[] args) {

		Pertsona pertsona01 = new Pertsona("Joseba",44);
		Pertsona pertsona02 = new Pertsona();
		Pertsona pertsona03 = new Pertsona("Joseba","Irakaslea");
		
		/*
		 * Ezaugarriak publikoak direnean
		 * 
		pertsona01.izena="Joseba";
		pertsona02.izena="Ander";
		
		pertsona01.adina=44;
		pertsona02.adina=30;
		
		pertsona01.ogibidea="Irakaslea";
		pertsona02.ogibidea="Irakaslea";
		*/
		
		//pertsona01.setIzena("Joseba");
		System.out.println("Nire izena da "+ pertsona01.getIzena());
		System.out.println("Nire adina da "+ pertsona01.getAdina());
		
		//pertsona01.jaio();
		
		//pertsona02.hitzEgin();
		
		System.out.println(pertsona01);
		pertsona03.inprimitu();
		
		pertsona01.ibili();
		
		pertsona01.hil();
		pertsona02.hil();
		System.out.println(pertsona03.getIzena());
		pertsona03.hil();
		
		int hasCode01 = pertsona01.hashCode();
		System.out.println(pertsona01.getIzena()+" HasCode-a da: "+hasCode01);
		System.out.println(pertsona03.getIzena()+" HasCode-a da: "+pertsona03.hashCode());
		
		if(pertsona01.equals(pertsona03)) {
			System.out.println(pertsona01.getIzena()+ " eta "+pertsona03.getIzena() + " berdinak dira!");
		}

	}

}
