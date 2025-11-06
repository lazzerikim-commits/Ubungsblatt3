package h3;

public class H3_main {
    public static void main(String[] args) {

        int max     = 5;   // max
        int fix     = 2;   // vergeben
        int wartend = 12;  // wartend
        boolean istVoll = false; 

        while (fix < max && wartend > 0) {
            fix++;
            wartend--;
        }
        istVoll = (fix == max);

        System.out.println("fix = " + fix);
        System.out.println("wartend = " + wartend);
        System.out.println("istVoll = " + istVoll);
    }
} 