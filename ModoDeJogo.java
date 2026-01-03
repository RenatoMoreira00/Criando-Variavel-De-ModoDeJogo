public class ModoDeJogo {
    public static void main(String[] args) {
        int Nivel = 2;

        boolean ModoFacil = Nivel == 1;
        boolean ModoNormal = Nivel == 2;
        boolean ModoDificil = Nivel == 3;

        if (ModoFacil) {
            System.out.println("Modo Facil");
        } else if (ModoNormal) {
            System.out.println("Modo Normal");
        } else {
            System.out.println("Modo Dificil");
        }

    }
}      