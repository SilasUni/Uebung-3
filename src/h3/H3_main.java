package h3;

public class H3_main {
    public static void main(String[] args) {

        int max = 15;
        int fix = 9;
        int wartend = 27;
        boolean istVoll = true;

       while (fix < max && wartend > 0) {
           fix++;
           wartend--;
       }

       if (max - fix > 0){
           istVoll = false;
       } else  {
           istVoll = true;
       }

       System.out.println("Maximale Plätze :" +max);
       System.out.println("vergebene Plätze :" +fix);
       System.out.println("Wartend :" +wartend);
       System.out.println("istVoll :" +istVoll);
    }
}