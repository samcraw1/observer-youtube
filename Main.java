public class Main {
    public static void main(String[] args) {

        VideoChannel SamSZN = new VideoChannel ("SamSZN");
        
        
        User alice = new User ("Alice");
        User bob = new User ("Bob");
        User charlie = new User ("Charlie");
        

        SamSZN .subscribe(alice);
        SamSZN .subscribe(bob);
        SamSZN .subscribe(charlie);

        SamSZN.uploadVideo ("I built an alarm clock in Java");

        SamSZN.unsubscribe(bob);

        SamSZN.uploadVideo("Strategy + Observer patterns explained");
        
    }

}
