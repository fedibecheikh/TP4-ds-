package exercice2;

public class Personne {
	protected String nom ;
	protected String prenom;
	protected int age;
	
	public Personne(String nom ,String prenom,int age) {
		this.nom=nom;
		this.prenom=prenom;
		this.age=age;
	}
	
	public void afficherInfos() {
		System.out.println("nom :"+ nom +"prenom :"+prenom+"age :"+age);
	}
	
	public void setAge(int age) {
		if(this.age>0)
			this.age=age;
		else
			System.out.println("lage doit etre positif");
	}
	
}

