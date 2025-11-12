import java.util.ArrayList;

public class Celebrity {

    static String[] noms = { "Albert", "Bénédicte", "Christophe", "Delphine",
            "Edouard", "Françoise", "Gaston", "Heloïse" };

    static int[][] connaissances = {
            { 2, 5, 6 },
            { 3, 5, 6 },
            { 2, 4, 5, 6 },
            { 1, 2, 5, 6, 8 },
            { 6 },
            { 5 },
            { 2, 3, 5, 6, 8 },
            { 2, 4, 5, 6, 7 }
    };

    public static void main(String[] args) {

        ArrayList<Integer> whoIsCelebrity = new ArrayList<>();

        for (int i = 1; i <= noms.length; i++) {
            if (findTheStar(i)) {
                whoIsCelebrity.add(i);
            }
        }
        // boolean qui verifie si le tableau a changé
        boolean changed = true;

        while (changed) {
            changed = false;

            ArrayList<Integer> toRemove = new ArrayList<>();
            // for qui prend chaque chiffre pour prendre connaissances
            for (int celebIndex : whoIsCelebrity) {
                int[] amis = connaissances[celebIndex - 1];

                for (int ami : amis) {

                    if (!whoIsCelebrity.contains(ami)) {
                        toRemove.add(celebIndex);
                        break;
                    }
                }
            }

            if (!toRemove.isEmpty()) {
                whoIsCelebrity.removeAll(toRemove);
                changed = true;
            }
        }

        // Affichage des résultats
        System.out.println("Célébrités:");
        if (whoIsCelebrity.isEmpty()) {
            System.out.println("il n'y a pas de célébrité ");
        } else {
            for (int index : whoIsCelebrity) {

                System.out.println(index + ": " + noms[index - 1]);
            }
        }

    }

    public static boolean findTheStar(int index) {
        // boucle qui parcoure toutes les connaissances par rapport à la longueur du
        // tableau
        for (int i = 0; i < connaissances.length; i++) {

            // Si l'index ignore, cela signifie qu'une personne ne peut pas se connaître
            if (i + 1 == index) {
                continue;
            }
            boolean found = false;
            // Vérifie si la personne i dans le tableau connaît "index"
            for (int connais : connaissances[i]) {
                if (connais == index) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                return false;
            }
        }

        return true;
    }
}
