package dayOne;

public class FirstJavaProgram {
    public static void main(String[] args)
    {
        System.out.println("Hello World");
        String firstName = "Ali Hassan";
        String x = "50";
        String X = "11";
        System.out.println(x+X);
        int z = 5;
        int y = 6;
        System.out.println(z+y);
        System.out.println("sum of z and y is :" + (z+y) );
        float f = 12.09f;
        System.out.println(f);
        String fName = "Ahmed";
        String lName = "Hussein";
        String fullName = fName + " " + lName;
        int age = 26;
        String dateOfBirth = "01-04-2000";
        double income = 10.55;
        System.out.println ("Hello of name is " + fullName + "\n my age is " + age +
                "\n date of birth " + dateOfBirth + "\n income is " + income);
        System.out.println("===========================================");
        System.out.printf("my full name is : %s%n" + "my age is : %d%n"+ "my salary is : %f%n",
                fullName , age , income);



    }
}
