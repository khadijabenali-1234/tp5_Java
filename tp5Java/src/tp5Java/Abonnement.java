package tp5Java;

public abstract class Abonnement {
	private String nom ;
	private  double prixBase;
	private  int nbProfils;
	public Abonnement(String nom , double prixBase, int nbProfits) {
		this.nom=nom;
		if(prixBase <= 0) { prixBase = 20;}
		else {this.prixBase=prixBase ;}
		if(nbProfits <= 0) { nbProfits = 1;}
		else {this.nbProfils=nbProfits ;}
	}
	public String getNom() { return nom;}
	public void setNom(String nom) { this.nom=nom ;}
    public double getPrixBase() { return prixBase ;}
    public void setPrixBase(double prixBase) {this.prixBase=prixBase;}
    public int getNbProfils() { return nbProfils;}
    public void setNbProfils(int nbProfils) { this.nbProfils=nbProfils;}
    public boolean estPartageFamilial() {
    	if(nbProfils >= 3) { 
    		return true;
    	}else {return false;}
    }
    public void afficherInfos() {
    	System.out.println("Nom :"+nom+ " , le prix de Base: "+prixBase+ "  et le nombre de profils: "+nbProfils);
    }
    public abstract double calculerCoutMensuel();
    public abstract int calculerScoreSatisfaction();
    
}
