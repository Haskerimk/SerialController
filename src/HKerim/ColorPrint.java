package HKerim;

public class ColorPrint {

    private static String _get_color(Colors color){
      switch (color){
        case Colors.RED:
          return "\u001B[31m";
        case Colors.GREEN:
          return "\u001B[32m";
        case Colors.BLUE:
          return "\u001B[34m";
        case Colors.WHITE:
          return "\u001B[37m";
        default:
          return "";
      }
    }
/* Returns the ANSI color code depending on the selected Enum */

    public enum Colors{
        RED,
        GREEN,
        BLUE,
        WHITE;
    }
    public static final String RESET = "\u001B[0m"; // RESET turns the text back to white


  public static void PrintColor(String text, Colors color) {
    System.out.print(_get_color(color) + text + RESET);
  }
  public static void PrintlnColor(String text, Colors color) {
    System.out.println(_get_color(color) + text + RESET);
  }

  // These are just wrapped for print and println with color added.
}