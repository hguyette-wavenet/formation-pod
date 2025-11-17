package be.wavenet.formation.pod.f.sealed;

/**
 * Un segment de droite est défini par ses deux extrémintés
 */
public record SegmentDeDroite(
        Point a,
        Point b
) implements Pentu {}