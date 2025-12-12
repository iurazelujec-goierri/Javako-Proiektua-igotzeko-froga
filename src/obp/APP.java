package obp;

public class APP {

	public static void main(String[] args) {
		
		Kotxea kotxea = new Kotxea();
		Kotxea kotxea2 =new Kotxea();
		
		kotxea.kolorea = "urdina";
		kotxea.marka = "Ford";
		kotxea.abiadura=0;
		
		kotxea.arrankatu();
		
		System.out.println("nire Kotxea " +kotxea.marka+" bat da eta AUDI" + kotxea.kolorea); 

		kotxea2.arrankatu();
		System.out.println("bigarren kotxea "+kotxea2.marka);
	}

}



