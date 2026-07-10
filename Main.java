import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

class Team {
    String name;
    int rank;
    double historicalWeight; 
    double formModifier;     

    public Team(String name, int rank, double historicalWeight, double formModifier) {
        this.name = name;
        this.rank = rank;
        this.historicalWeight = historicalWeight;
        this.formModifier = formModifier;
    }

    // Mathematical Evaluation Node
    public double getPredictivePowerScore() {
        return (100.0 / rank) * 0.4 + (historicalWeight * 0.4) + (formModifier * 0.2);
    }
}

public class Main {
    public static void main(String[] args) {
        List<Team> tournamentField = new ArrayList<>();

        // =====================================================================
        // DATA PROCESSING: POPULATING ALL 48 QUALIFIED NATIONS
        // Parameters: Name, Official FIFA Rank, Historical Weight, Current Form
        // =====================================================================
        
        // --- EUROPE (UEFA) ---
        tournamentField.add(new Team("Spain", 2, 88.0, 95.0));
        tournamentField.add(new Team("France", 3, 92.0, 89.0));
        tournamentField.add(new Team("England", 4, 45.0, 86.0));
        tournamentField.add(new Team("Portugal", 5, 60.0, 88.0));
        tournamentField.add(new Team("Netherlands", 8, 55.0, 84.0));
        tournamentField.add(new Team("Belgium", 9, 25.0, 78.0));
        tournamentField.add(new Team("Germany", 10, 95.0, 85.0));
        tournamentField.add(new Team("Croatia", 11, 65.0, 80.0));
        tournamentField.add(new Team("Austria", 24, 20.0, 79.0));
        tournamentField.add(new Team("Norway", 31, 10.0, 77.0));
        tournamentField.add(new Team("Sweden", 38, 40.0, 72.0));
        tournamentField.add(new Team("Czechia", 40, 30.0, 70.0));
        tournamentField.add(new Team("Scotland", 42, 15.0, 74.0));
        tournamentField.add(new Team("Bosnia and Herzegovina", 64, 5.0, 65.0));
        tournamentField.add(new Team("Türkiye", 22, 35.0, 81.0));
        tournamentField.add(new Team("Switzerland", 19, 45.0, 88.0));

        // --- SOUTH AMERICA (CONMEBOL) ---
        tournamentField.add(new Team("Argentina", 1, 98.0, 99.0)); 
        tournamentField.add(new Team("Brazil", 6, 100.0, 83.0));
        tournamentField.add(new Team("Colombia", 13, 30.0, 91.0));
        tournamentField.add(new Team("Uruguay", 16, 80.0, 85.0));
        tournamentField.add(new Team("Ecuador", 23, 20.0, 78.0));
        tournamentField.add(new Team("Paraguay", 41, 25.0, 68.0));

        // --- NORTH AMERICA / CONCACAF (Hosts + Qualifiers) ---
        tournamentField.add(new Team("USA", 17, 20.0, 80.0));
        tournamentField.add(new Team("Mexico", 14, 25.0, 82.0));
        tournamentField.add(new Team("Canada", 30, 5.0, 85.0)); 
        tournamentField.add(new Team("Panama", 34, 5.0, 72.0));
        tournamentField.add(new Team("Curaçao", 82, 0.0, 50.0));
        tournamentField.add(new Team("Haiti", 84, 0.0, 48.0));

        // --- AFRICA (CAF) ---
        tournamentField.add(new Team("Morocco", 7, 50.0, 93.0)); 
        tournamentField.add(new Team("Senegal", 15, 35.0, 81.0));
        tournamentField.add(new Team("Egypt", 29, 20.0, 79.0));
        tournamentField.add(new Team("Ivory Coast", 42, 25.0, 82.0));
        tournamentField.add(new Team("Tunisia", 45, 15.0, 70.0));
        tournamentField.add(new Team("DR Congo", 46, 10.0, 73.0));
        tournamentField.add(new Team("Algeria", 28, 20.0, 78.0));
        tournamentField.add(new Team("South Africa", 60, 15.0, 69.0));
        tournamentField.add(new Team("Ghana", 72, 20.0, 66.0));
        tournamentField.add(new Team("Cape Verde", 67, 0.0, 68.0));

        // --- ASIA (AFC) & OCEANIA (OFC) ---
        tournamentField.add(new Team("Japan", 18, 30.0, 87.0));
        tournamentField.add(new Team("Iran", 20, 20.0, 81.0));
        tournamentField.add(new Team("South Korea", 25, 30.0, 80.0));
        tournamentField.add(new Team("Australia", 27, 25.0, 76.0));
        tournamentField.add(new Team("Uzbekistan", 50, 0.0, 72.0));
        tournamentField.add(new Team("Qatar", 51, 5.0, 64.0));
        tournamentField.add(new Team("Saudi Arabia", 61, 15.0, 70.0));
        tournamentField.add(new Team("Jordan", 66, 0.0, 67.0));
        tournamentField.add(new Team("Iraq", 57, 5.0, 69.0));
        tournamentField.add(new Team("New Zealand", 86, 5.0, 55.0));

        // =====================================================================
        // ALGORITHMIC ENGINE: EVALUATING DATA FIELDS
        // =====================================================================
        
        // Sort entire 48-team database using an anonymous custom Comparator
        Collections.sort(tournamentField, new Comparator<Team>() {
            @Override
            public int compare(Team t1, Team t2) {
                return Double.compare(t2.getPredictivePowerScore(), t1.getPredictivePowerScore());
            }
        });

        // Safe extraction of top 4 performing objects
        Team first = tournamentField.get(0);
        Team second = tournamentField.get(1);
        Team third = tournamentField.get(2);
        Team fourth = tournamentField.get(3);

        // Conditional Classifications for specific personas
        Team darkHorse = null;
        Team chronicRunnerUp = null;
        Team zeroChance = null;

        for (Team t : tournamentField) {
            // Dark Horse Filter: Rank > 6, but high form threshold (>90)
            if (t.rank > 6 && t.formModifier >= 90) {
                if (darkHorse == null || t.getPredictivePowerScore() > darkHorse.getPredictivePowerScore()) {
                    darkHorse = t;
                }
            }
            // Chronic Runner-Up Filter: Rank <= 10, but historically lower title conversion (<50)
            if (t.rank <= 10 && t.historicalWeight < 50) {
                if (chronicRunnerUp == null || t.rank < chronicRunnerUp.rank) {
                    chronicRunnerUp = t;
                }
            }
            // Zero Realistic Chance Filter: Absolute worst database ranking index
            if (t.rank > 70) {
                if (zeroChance == null || t.rank > zeroChance.rank) {
                    zeroChance = t;
                }
            }
        }

        // =====================================================================
        // GRAPHICAL CONSOLE INTERFACE
        // =====================================================================
        System.out.println("==================================================");
        System.out.println("     2026 WORLD CUP PREDICTOR MODEL OUTPUT       ");
        System.out.println("==================================================");
        System.out.println("[1st Place - Champion]   : " + first.name);
        System.out.println("[2nd Place - Runner-up]  : " + second.name);
        System.out.println("[3rd Place]              : " + third.name);
        System.out.println("[4th Place]              : " + fourth.name);
        System.out.println("--------------------------------------------------");
        System.out.println("[THE DARK HORSE]          : " + (darkHorse != null ? darkHorse.name : "None"));
        System.out.println("[THE CHRONIC RUNNER-UP]   : " + (chronicRunnerUp != null ? chronicRunnerUp.name : "None"));
        System.out.println("[ZERO REALISTIC CHANCE]   : " + (zeroChance != null ? zeroChance.name : "None"));
        System.out.println("==================================================");
        System.out.println("TOTAL DATA ENTRIES COMPARED IN RESUME PIPELINE: " + tournamentField.size());
    }
}