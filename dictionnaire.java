import java.util.Arrays;
public class dictionnaire {
    private int nb_mots;
    private mot_dict[] dict;
    private String nom;
    public dictionnaire(int taille ,String nom){
        this.dict = new mot_dict[taille];
        this.nb_mots=0;
        this.nom=nom;
    }
public void Ajouter_Mot (mot_dict m){
if (nb_mots<dict.length){
    dict[nb_mots]=m;
    nb_mots++;
    trier();
}
}
public void trier(){
   //Arrays.sort(dict, 0, nb_mots, (a, b) -> a.getMot().compareTo(b.getMot()));
  boolean permut;
    do {
        permut = false;
        for (int i = 0; i < nb_mots - 1; i++) {
            if (dict[i].getMot().compareTo(dict[i + 1].getMot()) > 0) {
                mot_dict temp = dict[i];
                dict[i] = dict[i + 1];
                dict[i + 1] = temp;
                permut = true; 
            }
        }
    } while (permut);

}
public void supprimer_mot(mot_dict m){
    for (int i = 0; i < nb_mots; i++) {
        if (dict[i].getMot().compareTo(m.getMot())==0) {
            for (int j = i; j < nb_mots - 1; j++) {
                dict[j]=dict[j+1];   
            }
            dict[nb_mots-1]=null;
            nb_mots--;
            break;
        }
    }}
public String Recherche_dicho(String mot){
    for (int i = 0; i < nb_mots; i++) {
        if  (dict[i].getMot().compareTo(mot)==0){
            return dict[i].getdef();
        }
    }
    return "nn trouver";}
  public void Lister_dictionnaire() {
        System.out.println("Contenu du dictionnaire '" + nom + "' :");
        for (int i = 0; i < nb_mots; i++) {
            System.out.println(dict[i].getMot() + " : " + dict[i].getdef());
        }
    }
    public int Nombre_synonyme(mot_dict m){
     int count=0;
     for (int i = 0; i < nb_mots; i++) {
        if (dict[i].synonyme(m)) {
        count++;
        }
        
     }
     return count;
    }
}