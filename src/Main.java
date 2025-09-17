//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Selektion docjava.dk. Opgave 1-8. © 1999-2003, Flemming Koch Jensen
        //Alle rettigheder forbeholdt

// Opgaver besvaret af Nicklas Vestergaard Jespersen


int x  = 5;
int y = 8;
int z = 3;



// 1a.
     if (x <= 5 && z != y) {  // X er mindre eller = 5 i det her tilfælde && tjekker om begge de statemenets er true hvis ja så print
         // != betyder er ikke = noget altså z er ikke = y og hvis den så ikke er valuen true
         System.out.println("int x  = 5;\n" +
                 "int y = 8;\n" +
                 "int z = 3;\n");
         System.out.println("x <= 5 && z != y");
         System.out.println("This is true, x is less or equal to 5 and z is in fact not equal to y \n");
     }

// 1b.
        if (x == 5 || x == y && z == 3) {
            System.out.println("x == 5 || x == y && z == 3");
            System.out.println("This is true, x is equal to 5, || is to check if one of the statements is true and it is.");
            System.out.println("is x equal to y? No. && and is z equal to 3? yes. \n");
        }

// 1c.
        if (!(x / y > z / x)) { // using ! to print if its false which it is
            System.out.println("x / y > z / x");
            System.out.println("This is false, it would be " + (x/y) +" > " + (z/x) + " and that is false \n");
        }

// 1d.
        if (!(!( x != y - z ) == false)) { // using ! to print if its false which it is
            System.out.println("!( x != y - z ) == false");
            System.out.println("The first stament is false because x IS equal to y - z ");
            System.out.println("So its false == false which is true but we are looking at a not !. which only prints true if presented with a false but false == false is true \n");
        }

// 1e.
        if (2 * x != x || x == 0) {
            System.out.println("2 * x != x || x == 0");
            System.out.println("This is true, 2 * x is not equal to x therefor true. || is (or) and the other is x is equal to 0 which its not ");
            System.out.println(" So this print as true or false and therefore true. because of the || \n");
        }

// 1f
        if (! true || ! false) {
            System.out.println("! true || ! false");
            System.out.println("This is true, it basicly uno reverse. !true or !false or false or true. which is prints as true \n");
        }


// Table that prints the value of the booleans
        System.out.printf("%s: %b%n%s: %b%n%s: %b%n%s: %b%n%s: %b%n%s: %b%n",
                "x <= 5 && z != y", (x <= 5 && z != y),
                "x == 5 || x == y && z == 3", (x == 5 || x == y && z == 3),
                "x / y > z / x", (x / y > z / x),
                "!( x != y - z ) == false", (!( x != y - z ) == false),
                "2 * x != x || x == 0", (2 * x != x || x == 0),
                "! true || ! false ", (! true || ! false ));






    // 2.

        x = 41;
        y = 67;


        if (x + y > 100) {
System.out.println("\nSummen af x + y er større end hundrede");
        }

// 3. + 4.
        int first = 10;
        int second = 15;
        int third = 20;

if (first > second && first > third){
    System.out.println("\nFirst is bigger");
} else if (second > first && second > third) {
    System.out.println("\nSecond is bigger");
} else {
    System.out.println("\nThird is bigger");
}

// 5.
        x = 255;

int tier = x/10; // Finde hvad Tier den høre til altså 0-9.
int start = tier*10; // Sætte tier starten ved at gange heltallet op igen
int slut = start + 9; // Sætte tier slutningen fordi vi vil lave et interval mellem 0-99. Så den vil altid slutte i 89,99,79 osv.

System.out.println("\nX høre til " + "[" + start + ":" + slut + "]" );


         tier = x/256;
        start = tier*256;
        slut = start + 255;
        System.out.println("\nX høre til " + "[" + start + ":" + slut + "]" );





  // 6.

        x = 5;
        y = 15;
        z = 5;

  if ((x > y && x < z) || (x < y && x > z)){
System.out.println("\nX is in the middle of these values " + x);
  } else if ((y > x && y < z) || (y < x && y > z)) {
      System.out.println("\nY is in the middle of these values " + y);
  } else {
      System.out.println("\nZ is in the middle of these values " + z);
  }

  // Is x greater than y and is x smaller than z or is x smaller than y and x is greater than z
        // The same but for y and then print Z if both are false



// 7.
  x = 10;
  y = 25;

  if (x - y >= 10 || y - x >= 10){
      System.out.println("\nThe difference is more than 10");
  }
  else {
      System.out.println("\nThe difference is less than 10");
  }


  // alternative way where i keep the difference in a int

int difference;

  if (x>y){
      difference = x - y;
  } else {
      difference = y - x;
  }

  if (difference>=10) {
      System.out.println("\nThe difference is more than 10");
      System.out.println("\nThe difference is "+difference);
  } else {
      System.out.println("\nThe difference is less than 10");
  }



  // 8.

    // Hvis det her er opgaven så er det godt nok kedeligt at skrive haha
        int øjne = 2;


        if (øjne == 1) {
            System.out.println("Det er en ener");
        } else if (øjne == 2) {
            System.out.println("Det er en toer");
        } else if (øjne == 3) {
            System.out.println("Det er en treer");
        } else if (øjne == 4) {
            System.out.println("Det er en fireer");
        } else if (øjne == 5) {
            System.out.println("Det er en femmer");
        } else if (øjne == 6) {
            System.out.println("Det er en seksser");
        } else {
            System.out.println("Forkert antal øjne");
        }



}
}