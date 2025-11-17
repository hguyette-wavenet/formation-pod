package be.wavenet.formation.pod.c.test;

class Application {
    enum Type {A, B, C}
    public static void main(String[] args) {
        logType(Type.B);
        logType2(Type.A);
        logType(Type.C);
    }
    static void logType(Type type) {
        switch (type) {
            case A: System.out.print("A");
            case B: System.out.print("B");
            case C: System.out.print("C");
        }
    }
    static void logType2(Type type) {
        switch (type) {
            case A -> System.out.print("A");
            case B -> System.out.print("B");
            case C -> System.out.print("C");
        }
    }
}
