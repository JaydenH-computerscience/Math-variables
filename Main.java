class Main {
  public static void main(String[] args) {
     //Starting at 1000, print on the same line (with a - [hypthen] between each) all of the numbers that end in 0 going down to 0
    int grade = 10;
    int age = 15;
    int born = 2009;

    Double pi = 3.141592653589;
    Double percentage = 100.00;
    Double time = 10.16;

    boolean isCompscifun = true;
    boolean isschoolfun = false;
    boolean amIhungry = true;


    System.out.println(grade);
    
    System.out.println(20+2);
    System.out.println(21%2);
    System.out.println(5*2);
    
    System.out.print("Odd number :");
    for (int i = 1; i <100 ; i+=2) {
    System.out.print(i);
    System.out.print("-");
  }
    
    System.out.println(".");
    System.out.println(".");
    System.out.print("Multiples of 3 :");
    for (int x = 0; x <100 ; x+=3) {
    System.out.print(x);
    System.out.print("-"); }

    System.out.println(".");
    System.out.println(".");


    System.out.print("thousand to 0:");
    for (int i = 1000; i >=0 ; i-=10) {
    System.out.print(i);
    System.out.print("-");
  }

}
}
