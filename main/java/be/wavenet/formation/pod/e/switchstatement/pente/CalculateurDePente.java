package be.wavenet.formation.pod.e.switchstatement.pente;

/**
 * La pente, ou coefficient angulaire, représente le sens et la force de l'inclinaison d'une droite.
 * Dans un rapport cartésien orthonormé, elle représente le rapport entre la différence d'évolution en abscisse et
 * en ordonnée lorsqu'on parcourt une droite de gauche à droite qui n'est pas parallèle à l'axe des ordonnées.
 */
public class CalculateurDePente {

    /**
     * Un point est défini par ses coordonnées.
     * @param x Abscisse
     * @param y Ordonnée
     */
    record Point(
            float x,
            float y
    ) {}

    /**
     * Un segment de droite est défini par ses deux extrémintés
     */
    record SegmentDeDroite(
            Point a,
            Point b
    ) implements Pentu {}

    /**
     * Une droite est définie par sa pente et son ordonnée à l'origine, ce qui permet d'établir sa fonction affine :
     * f(x) = pente * x + ordonneeOriginale
     */
    record Droite(
            float pente,
            float ordonneeOriginale

    ) implements Pentu {}

    /**
     * Défini un objet dont la pente peut être calculée
     */
    public interface Pentu {}

    public static float pente(Pentu pentu) {
        float result = switch (pentu) {
            case Droite(float pente, float ordonneeOriginale) -> pente;
            case SegmentDeDroite(Point(float ax, float ay), Point(float bx, float by)) -> (by - ay) / (bx - ax);

            default -> throw new IllegalArgumentException("Le type " + pentu.getClass()
                    .getSimpleName() + "n'est pas supporté.");
        };

        return result;
    }
}
