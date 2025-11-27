public class Musician {
    String name;
    Instrument instrument;
    boolean[] availability;

    // Constructor for easier initialization
    public Musician(String name, Instrument instrument, boolean w1, boolean w2, boolean w3, boolean w4) {
        this.name = name;
        this.instrument = instrument;
        boolean[] availInput = { w1, w2, w3, w4 };
        this.availability = availInput;
    }

    // Helper to check availability for a specific week (0-indexed)
    public boolean isAvailable(int week) {
        if (week >= 0 && week < availability.length) {
            return availability[week];
        }
        return false; // Not available if week is out of bounds
    }
    
}