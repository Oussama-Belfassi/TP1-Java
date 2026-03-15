public class Point {
    char nom ;
    double abscisse ;
    double translation ;
    char argument ;

    void initialiser (char nom , double abscisse) {
        nom = nom;
        abscisse = abscisse;
    }

    void initialiser2 (char nom , double abscisse) {
        this.nom = nom;
        this.abscisse = abscisse;
    }

    void  affiche() {
        System.out.println("The Point :");
        System.out.printf("{%c : %.2f}" , this.nom , this.abscisse);
    }

    void translate (Double translation , char argument) {
        if(argument == '+') {
            this.abscisse += translation;
        } else if (argument == '-') {
            this.abscisse -= translation;
        }
    }
}
