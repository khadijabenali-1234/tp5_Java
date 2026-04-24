package tp5Java;

public class AbonnementVideo extends Abonnement implements Reducible{
	  private boolean optionHD;
      private boolean option4k;
     public AbonnementVideo(String nom, double prixBase, int nbProfils, boolean optionHD, boolean option4k) {
		super(nom, prixBase, nbProfils);
		this.optionHD=optionHD;
		this.option4k=option4k;
	}
     @Override
     public double calculerCoutMensuel(){
        double cout = getPrixBase();
        if (optionHD == true) cout += 10;
        if (option4k == true) cout += 20;
        return cout;
      }
     @Override
     public int calculerScoreSatisfaction() {
        int score = 60;
        if (optionHD == true) score += 10;
        if (option4k == true) score += 20;
        if (getNbProfils() >= 4) score += 10;
        if (score >= 100) { score = 100;}
       return score;
     }
     public double appliquerReduction(double pourcentage) {
         if (estEligibleReduction(pourcentage)) {
             return calculerCoutMensuel() * (1 - pourcentage / 100);
         }
         return calculerCoutMensuel();
     }

     public boolean estEligibleReduction(double pourcentage) { 
        	return pourcentage <= 30;
        	
     }
}
