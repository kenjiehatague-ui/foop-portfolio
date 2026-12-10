public class Hatague{
    public static void main(String[] args){
        int totalSeconds = 4000;
        int totalMinutes = totalSeconds / 60;
        int Hours  = totalMinutes / 60;
        int Minutes = totalMinutes % 60;
        int Seconds =  totalSeconds % 360;
        System.out.println(totalSeconds + " seconds = " + Hours + " hr " + Minutes + " min " + Seconds + " sec");
        
        int scoreA = 85;
        int scoreB = 90;
        int scoreC = 78;
        int totalScores = scoreA + scoreB  + scoreC;
        double Average = (double) totalScores / 3;
        System.out.println("Average of " + scoreA + ", " + scoreB + ", " + 78 + " = " + Average);
        
        Boolean isEven = 4000 % 2 == 0;
        System.out.println("Is 4000  even? " + isEven);
        
    }
}