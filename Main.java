//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int score = 100;

        // ── if / else if / else — multiple branches ───────────────
        String grade= "",message = "";
        if (score >= 90) {grade = "A";message = "Excellent";}
        else if (score >= 80) { grade = "B";message = "very Good"; }
        else if (score >= 70) { grade = "C";message = "Good"; }   // ← this one runs (score=78)
        else if (score >= 60) { grade = "D";message = "Needs improvement"; }
        else                  { grade = "F"; message = "Needs improvement";}
        System.out.println("Grade: " + grade +"  "+message);    // Grade: C


    }
}


