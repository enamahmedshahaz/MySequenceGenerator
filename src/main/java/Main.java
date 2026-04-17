public class Main {
    public static void main(String[] args) throws Exception {

        SequenceGenerator sequenceGenerator = new SequenceGenerator();

        System.out.println("---------------------");

        System.out.println("Current sequence for User: "+ sequenceGenerator.getCurrentValue("user"));

        System.out.println("Current sequence for Order: "+ sequenceGenerator.getCurrentValue("order"));

        System.out.println("---------------------");

        System.out.println("Creating new User: ");
        System.out.println(new User());
        System.out.println(new User());
        System.out.println(new User());

        System.out.println("Current sequence for User: "+ sequenceGenerator.getCurrentValue("user"));

        System.out.println("---------------------");


        System.out.println("Creating new Order: ");
        System.out.println(new Order());
        System.out.println(new Order());
        System.out.println("Current sequence for Order: "+ sequenceGenerator.getCurrentValue("order"));

        System.out.println("---------------------");

        System.out.println("Getting Current Sequence for Product: ");
        System.out.println(sequenceGenerator.getCurrentValue("product"));

        System.out.println("---------------------");

    }
}