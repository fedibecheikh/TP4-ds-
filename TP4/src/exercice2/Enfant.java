package exercice2;

public class Enfant extends Personne  {
	private int idEnfant;
	private String classe;
	static int compteur=0;
	
	public Enfant (String nom ,String prenom ,int age) {
		super(nom,prenom,age);
		this.idEnfant=compteur++;
	}
	public Enfant(String nom, String prenom ,int age,String classe) {
		super(nom,prenom,age);
		this.classe=classe;
		this.idEnfant=compteur++;
	}	
	public void afficherInfos() {
		System.out.println("lenfant de l id :"+idEnfant+"\n");
		super.afficherInfos();
		System.out.println("de classe :"+getClasse());
	}
	public String getClasse() {
		return this.classe;
	}
}
