package lab4part1;

public class Main {

  public static void main(String[] args) {

    Toolbox myToolBox = new Toolbox();
    int table = myToolBox.readIntegerFromCmd();

    for (Integer i = 1; i < 21; i++) {
      System.out.print(table * i + " ");
    }
    System.out.println();

    int sum = 0;
    int iterations = 0;
    while (sum < 500) {
      iterations += 1;
      sum += iterations;
    }

    System.out.println(iterations + " iterations");
  }
}
