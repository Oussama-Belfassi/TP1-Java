public class Livre {
    private String titre ;
    private String Auteur ;
    private int Nbr_de_page ;
    private double Prix ;
    private boolean prixFixe;

    Livre (String titre , String Auteur , int Nbr_de_page ) {
        this.titre = titre ;
        this.Auteur = Auteur ;
        this.Nbr_de_page = Nbr_de_page ;
        this.prixFixe = false;
    }

    Livre (String titre , String Auteur , int Nbr_de_page ,double Prix) {
        this.titre = titre ;
        this.Auteur = Auteur ;
        this.Nbr_de_page = Nbr_de_page ;
        this.Prix = Prix;
        this.prixFixe = true;
    }

    public void setTitre(String titre) { this.titre = titre; }
    public void setAuteur(String auteur) { this.Auteur = auteur; }
    public void setNbPages(int nbPages) { this.Nbr_de_page = nbPages; }

    public void setPrix(double prix) {
        if (prixFixe) {
            System.out.println("Erreur : le prix est déjà fixé !");
        } else {
            this.Prix = prix;
            prixFixe = true;
        }
    }

    public String getTitre() { return titre; }
    public String getAuteur() { return Auteur; }
    public int getNbPages() { return Nbr_de_page; }
    public double getPrix() { return Prix; }

    boolean prixFixe() {
        return prixFixe;
    }

    int compare(Livre l2) {
        if (this.Nbr_de_page == l2.Nbr_de_page) {
            return 0;
        } else if (this.Nbr_de_page > l2.Nbr_de_page) {
            return 1;
        } else {
            return -1;
        }
    }

    @Override
    public String toString() {
        String description = "Titre :" + this.titre + "| Auteur : " + this.Auteur + "| Nombre de pages : " + this.Nbr_de_page;

        if(this.prixFixe) {
            description += "| Prix : " + this.Prix ;
        }
        else {
            description += "| Prix pas encore donné" ;
        }

        return description ;
    }
}
