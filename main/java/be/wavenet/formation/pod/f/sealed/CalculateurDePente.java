package be.wavenet.formation.pod.f.sealed;

/**
 * La pente, ou coefficient angulaire, représente le sens et la force de l'inclinaison d'une droite.
 * Dans un rapport cartésien orthonormé, elle représente le rapport entre la différence d'évolution en abscisse et
 * en ordonnée lorsqu'on parcourt une droite de gauche à droite qui n'est pas parallèle à l'axe des ordonnées.
 */
public class CalculateurDePente {

    public static float pente(Pentu pentu) {
        switch (pentu) {
            case Droite(float pente, float ordonneeOriginale) -> {
                return pente;
            }
            case SegmentDeDroite(Point(float ax, float ay), Point(float bx, float by)) -> {
                return (by - ay) / (bx - ay);
            }
            case DemiDroite demiDroite -> {
                return 0;
            }
        }
    }
}
