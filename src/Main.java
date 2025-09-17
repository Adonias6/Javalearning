//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
int x  = 5;
int y = 8;
int z = 3;



// a.
     if (x <= 5 && z != y) {  // X er mindre eller = 5 i det her tilfælde && tjekker om begge de statemenets er true hvis ja så print
         // != betyder er ikke = noget altså z er ikke = y og hvis den så ikke er valuen true
         System.out.println("int x  = 5;\n" +
                 "int y = 8;\n" +
                 "int z = 3;\n");
         System.out.println("x <= 5 && z != y");
         System.out.println("This is true, x is less or equal to 5 and z is in fact not equal to y \n");
     }


        if (!(x / y > z / x)) { // using ! to print if its false which it is
            System.out.println("x / y > z / x");
            System.out.println("This is false, it would be " + (x/y) +" > " + (z/x) + " and that is false \n");
        }

        if (!(!( x != y - z ) == false)) { // using ! to print if its false which it is
            System.out.println("!( x != y - z ) == false");
            System.out.println("The first stament is false because x is equal to y - z ");
            System.out.println("! prints as true if its presented with false and therefore the its true == false which is false  \n");
        }



        if (x == 5 || x == y && z == 3) {
            System.out.println("x == 5 || x == y && z == 3");
            System.out.println("This is true, x is equal to 5, || is to check if one of the statements is true and it is.");
            System.out.println("is x equal to y? No. && and is z equal to 3? yes. \n");
        }




        System.out.printf("%s: %b%n%s: %b%n%s: %b%n",
                "x <= 5 && z != y", (x <= 5 && z != y),
                "x / y > z / x", (x / y > z / x),
                "x == 5 || x == y && z == 3", (x == 5 || x == y && z == 3));



    }
}