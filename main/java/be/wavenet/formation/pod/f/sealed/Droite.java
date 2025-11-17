package be.wavenet.formation.pod.f.sealed;

/**
 * Une droite est définie par sa pente et son ordonnée à l'origine, ce qui permet d'établir sa fonction affine :
 * f(x) = pente * x + ordonneeOriginale
 */
record Droite(
        float pente,
        float ordonneeOriginale

) implements Pentu {}