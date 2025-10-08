public class test{
    public static void main(String[] args) {

        dictionnaire dico = new dictionnaire(5, "Dictionnaire");
        mot_dict mot1 = new mot_dict("Chat", "Animal");
        mot_dict mot2 = new mot_dict("Chien", "Animal");
        mot_dict mot3 = new mot_dict("Arbre", "Plante");
        mot_dict mot4 = new mot_dict("Voiture", "Moyen de transport");
        dico.Ajouter_Mot(mot1);
        dico.Ajouter_Mot(mot2);
        dico.Ajouter_Mot(mot3);
        dico.Ajouter_Mot(mot4);
        dico.Lister_dictionnaire();
        System.out.println("Def de Chien : " + dico.Recherche_dicho("Chien"));
        System.out.println("Def de Maison : " + dico.Recherche_dicho("Maison"));
        dico.supprimer_mot(mot1);
        dico.Lister_dictionnaire();
        System.out.println("Nombre de synonymes de Chat : " + dico.Nombre_synonyme(mot1));
    }
}

