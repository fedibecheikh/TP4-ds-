package exercice2;

public class Parrain extends Personne {
	final int max=100;
	static int compteur=0;
	private int idParrain;
	protected int nbeParrain;
	private Enfant[] mesEnfants = new Enfant[max];
	
	public Parrain(String nom , String prenom,int age ) {
		super(nom,prenom,age);
		this.idParrain=compteur++;
		this.nbeParrain=0;
		this.mesEnfants=new Enfant[max];	
	}
	public void ajouterEnfant(Enfant enfant) {
		this.mesEnfants[nbeParrain]=enfant;
		this.nbeParrain++;
	}
	public void afficherInfos() {
		System.out.println("le parrin d id:"+ idParrain+"\n");
		super.afficherInfos();
		System.out.println("le nombres de parrin :"+getnbreEnfantsParraines());
	}
	
	public int getnbreEnfantsParraines () {
		return this.nbeParrain;
	}
}
