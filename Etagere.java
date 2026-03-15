public class Etagere {
    private Livre[] livres;

    private int Nbr_de_livre ;

    Etagere(int size) {
        livres = new Livre[size];
        Nbr_de_livre = 0 ;
    }

    public int getSize() {
        return livres.length;
    }

    public int getNbLivres() {
        return Nbr_de_livre;
    }

    void Nombre_de_livres() {
        System.out.printf("Le nombre de livres que peut contenir l’étagère est : %d", getSize());
        System.out.printf("\nLe nombre de livres qu’elle contient est : %d\n" , getNbLivres());
    }

    public void ajouter(Livre l) {
        if (Nbr_de_livre < livres.length) {
            livres[Nbr_de_livre] = l;
            Nbr_de_livre++;
        } else {
            System.out.println("Etagère pleine !");
        }
    }

    public Livre getLivre(int position) {
        if (position >= 1 && position <= Nbr_de_livre) {
            return livres[position - 1];
        }
        return null;
    }

    public int chercher(String titre, String auteur) {
        for (int i = 0; i < Nbr_de_livre; i++) {
            if (livres[i].getTitre().equals(titre) &&
                    livres[i].getAuteur().equals(auteur)) {
                return i + 1;
            }
        }
        return 0;
    }


    public void supprimer(int position) {
        if (position >= 1 && position <= Nbr_de_livre) {

            for (int i = position - 1; i < Nbr_de_livre - 1; i++) {
                livres[i] = livres[i + 1];
            }

            livres[Nbr_de_livre - 1] = null;
            Nbr_de_livre--;
        } else {
            System.out.println("Position invalide !");
        }
    }

}
