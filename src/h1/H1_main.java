package h1;

public class H1_main {
    public static void main(String[] args) {

        double guthaben   = -100.0;
        double monEingang = 200.0;
        int rating = -2;
        boolean warnhinweis = false;
        boolean negativ = false;

        negativ = (guthaben < 0);

        if (guthaben > 0) {
            rating += 3;
        } else if (guthaben == 0) {
            rating += 2;
        } else {
            double betrag = Math.abs(guthaben);
            if (monEingang >= betrag) {
                rating += 1;
            } else {
                rating -= 1;
            }
        }

        if (guthaben < 0 && monEingang < Math.abs(guthaben) && rating < 0) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }

        System.out.println("negativ = " + negativ);
        System.out.println("rating = " + rating);
        System.out.println("warnhinweis = " + warnhinweis);
    }
}