public class Main {
    public static void main(String[] args) {
        Movie movie1 = new Movie("O Poderoso Chefão", Movie.REGULAR);
        Movie movie2 = new Movie("Vingadores: Ultimato", Movie.NEW_RELEASE);
        Movie movie3 = new Movie("Toy Story", Movie.CHILDRENS);

        Rental rental1 = new Rental(movie1, 3);
        Rental rental2 = new Rental(movie2, 2);
        Rental rental3 = new Rental(movie3, 5);

        Customer customer = new Customer("Luiz Filipe");
        customer.addRental(rental1);
        customer.addRental(rental2);
        customer.addRental(rental3);

        System.out.println(customer.statement());
    }
}
