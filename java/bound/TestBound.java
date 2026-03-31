package bound;

public class TestBound {
    public static void main(String[] args) {
        BoundPerson p = new BoundPerson();

        p.addPropertyChangeListener(evt -> {
            System.out.println("Changed from " + evt.getOldValue() + " to " + evt.getNewValue());
        });

        p.setName("John");
        p.setName("Doe");
    }
}
