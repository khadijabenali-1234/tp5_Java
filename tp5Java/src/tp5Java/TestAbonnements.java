package tp5Java;

public class TestAbonnements {
    public static void main(String[] args) {

        Abonnement[] abonnements = {
            new AbonnementVideo("Video", 50, 4, true, true),
            new AbonnementMusique("Musique", 80, 2, 25, true),
            new AbonnementJeux("Jeux", 100, 1, 60, 50)
        };

        for (Abonnement a : abonnements) {
            a.afficherInfos();
            System.out.println("le Cout mensuel calculé: " + a.calculerCoutMensuel());
            System.out.println("Score de satisfaction: " + a.calculerScoreSatisfaction());
        }
        Reducible[] reducibles = {
            (Reducible) abonnements[0],
            (Reducible) abonnements[1]
        };

        for (Reducible r : reducibles) {
            System.out.println("Reduction 20%: " + r.appliquerReduction(20));
            System.out.println("Reduction 50%: " + r.appliquerReduction(50));
        }
    }
}
