package HKerim;

import java.util.Hashtable;
import HKerim.ColorPrint.*;

public class LogError {
    public static Hashtable<Integer, String> ErrorChart = new Hashtable<Integer, String>();
    /* The error Code chart is supposed to be structured somewhat like this:
    0 - "X not found"
    1 - "Y fault"
    2 - "Z is too small" */
    public static void set_chart(Hashtable<Integer, String> _ErrorChart) {
        ErrorChart = _ErrorChart;
    } /* Basic constructor. I believe this doesn't require much of an explanation.
        I recommended that you create the error code chart in your main program*/

    public static void Log(int _error_id, boolean quit) {
        if (ErrorChart.isEmpty()) { return; }
        ColorPrint.PrintlnColor("ERROR CODE: " + Integer.toString(_error_id) + ": " + ErrorChart.get(_error_id),
                Colors.RED);
        if (quit) {
            System.exit(1);
        }
    }
    /* If the chart is empty then nothing will print out at all, otherwise it prints the error in the following format:
    ERROR CODE: X: ERROR MESSAGE
    it gets the error message with get() with the error ID passed to it. The program will quit if the quit flag is set to true */
}
