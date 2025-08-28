package chapitre8.training;

/**
 * à implementer sous forme de `:
 * Référence de méthode : quand il existe déjà une méthode qui fait exactement ce qu’il te faut
 * → plus lisible, concis, sûr.
 *
 * Lambda : quand tu dois ajouter un petit traitement ou que la méthode existante ne correspond pas exactement à ton besoin
 * → flexible, personnalisable.
 *
 */
public interface StringStart {
    boolean beginningCheck(String wordTest, String prefix);
}
