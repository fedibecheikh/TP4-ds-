package exercice2;

public class ParrainMensuel extends Parrain  {
	double virementMensuel;
	
	public ParrainMensuel(String nom , String prenom, int age,double virementMensuel) {
		super(nom, prenom,age);
		this.virementMensuel=virementMensuel;
	}
	
	double calculerVirementTotal() {
		return getnbreEnfantsParraines()*getvirementMensuel();
	}
	public void afficherInfos() {
		
		System.out.println("le montant totale de virment mensuel :"+calculerVirementTotal());
	}
	public double getvirementMensuel () {
		return virementMensuel;
	}
}
