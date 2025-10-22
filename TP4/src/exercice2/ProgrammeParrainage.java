package exercice2;

public class ProgrammeParrainage {
	public static void main(String[] args) {
		 Parrain[] parrains = new Parrain[10];
		 parrains[0] = new Parrain("Ali", "Ben Ali", 40);
		 parrains[1] = new Parrain("Salah","Ben Salah", 35);
		 parrains[2] = new ParrainMensuel("Tounes","Ben Tounes", 45, 100.0);

		 Enfant[] enfants = new Enfant[1025];
		 enfants[0] = new Enfant("Farah", "ben Farah", 10,"quatrième année");
		 enfants[1] = new Enfant("Amel","ben Amel", 12,"Sixième année");
		 enfants[2] = new Enfant("Fedy","Ben Fedy", 11,"Sixième année");
		 enfants[3] = new Enfant("Sarra","Ben Sarra", 9,"Troisième année");
		 
		 parrains[0].ajouterEnfant(enfants[0]);
		 parrains[2].ajouterEnfant(enfants[1]);
		 parrains[2].ajouterEnfant(enfants[2]);
		 
		 int total=0;
		 for(int i=0;i<parrains.length;i++) {
			 if (parrains[i] != null)
			 	 total += parrains[i].getnbreEnfantsParraines();
		 }
		 System.out.println("le nombre denfants parraines :"+total);
		 
		 int total1=0;
		 for(int i=0;i<parrains.length;i++) {
			 if (parrains[i] != null && parrains[i].getClass().equals("Sixième année"))
				 total1=parrains[i].getnbreEnfantsParraines();
		 }
		 System.out.println("le nombre denfants parraines en Sixième année :"+total1);	 
		 
		 double total2 = 0;
		 for (int i = 0; i < parrains.length; i++) {
		     if (parrains[i] != null && parrains[i] instanceof ParrainMensuel) {
		         total2 += ((ParrainMensuel) parrains[i]).getvirementMensuel();
		     }
		 }
		 System.out.println("Le montant total des virements mensuels : " + total2);
	}
}
