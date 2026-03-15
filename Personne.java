public class Personne {
    private String CIN ;
    private String Nom ;
    private String Prenom ;
    private String Email ;
    private int Age ;

    void initialiser (String CIN , String Nom , String Prenom , String Email , int Age) {
        this.Age = Age;
        this.CIN = CIN;
        this.Nom = Nom;
        this.Prenom = Prenom;
        this.Email = Email;
    }

    void afficherPersonne () {
        System.out.printf("CIN : %s\n" , this.CIN);
        System.out.printf("Nom : %s\n" , this.Nom);
        System.out.printf("Prenom : %s\n" , this.Prenom);
        System.out.printf("Email : %s\n" , this.Email);
        System.out.printf("Age : %d\n" , this.Age);
    }
}
