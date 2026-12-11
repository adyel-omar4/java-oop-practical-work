package app;

import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class ExerciseRunner {
    private ExerciseRunner() { }

    private static final Map<String, Runnable> DEMOS = Map.of(
        "exercice1", () -> exercice1.BibliothequeApp.main(new String[0]),
        "exercice3", () -> exercice3.VehiculeApp.main(new String[0]),
        "exercice4", () -> exercice4.EmployeApp.main(new String[0]),
        "exercice5", () -> exercice5.FigureApp.main(new String[0]),
        "exercice6", () -> exercice6.EmpruntApp.main(new String[0]),
        "exercice7", () -> exercice7.PaiementApp.main(new String[0])
    );

    public static void run(String exercise, JTextArea output) {
        Runnable demo = DEMOS.get(exercise);
        if (demo == null) {
            output.setText("Exercice inconnu : " + exercise);
            return;
        }

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream previous = System.out;
        try (PrintStream capture = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            demo.run();
        } catch (Exception ex) {
            buffer.writeBytes(("\nErreur : " + ex.getMessage()).getBytes(StandardCharsets.UTF_8));
        } finally {
            System.setOut(previous);
        }

        String result = buffer.toString(StandardCharsets.UTF_8);
        output.setText(">> " + exercise.toUpperCase() + "\n\n" + result);
        output.setCaretPosition(0);
    }
}
