import java.util.ArrayList;
import java.util.List;

public class MusicScheduler {

    private static final Instrument[] INSTRUMENTS_NEEDED = {
            Instrument.PIANO,
            Instrument.DRUMS,
            Instrument.GUITAR,
            Instrument.GUITAR
    };

    private static final int WEEKS_IN_MONTH = 4;

    private int solutionCount = 0;
    private List<Musician> allMusicians;

    public MusicScheduler(List<Musician> musicians) {
        this.allMusicians = musicians;
    }

    public void generateSchedules() {

        Musician[][] schedule = new Musician[WEEKS_IN_MONTH][INSTRUMENTS_NEEDED.length];

        this.solutionCount = 0;
        System.out.println("Finding all valid music schedules...");
        System.out.println("---------------------------------");

        placeMusician(schedule, 0, 0);

        System.out.println("---------------------------------");
        System.out.println("Found a total of " + this.solutionCount + " possible schedules.");
    }

    private void placeMusician(Musician[][] schedule, int week, int instrumentIndex) {
        // --- BASE CASE ---

        if (week == WEEKS_IN_MONTH) {
            this.solutionCount++;
            printSchedule(schedule); // Print the found solution
            System.out.println("Do you want to see more solutions? (y/n)");
            // String response = Dialog.readLine();
            // switch (response) {
            //     case "y":
            //         return;
            //     case "n":
            //         System.exit(0);
            //         break;
            //     default:
            //         break;
            // }
            return;
        }

        int nextInstrumentIndex = instrumentIndex + 1;
        int nextWeek = week;
        if (nextInstrumentIndex == INSTRUMENTS_NEEDED.length) {
            // ...move to the first instrument of the next week.
            nextInstrumentIndex = 0;
            nextWeek = week + 1;
        }

        Instrument instrumentToFill = INSTRUMENTS_NEEDED[instrumentIndex];



        for (Musician personToTry : allMusicians) {

            if (canAssign(personToTry, schedule, week, instrumentToFill)) {

                // --- 1. Place the "Piece" ---
                schedule[week][instrumentIndex] = personToTry; // Place the musician

                // --- 2. Recurse ---
                // Explore the next slot.
                placeMusician(schedule, nextWeek, nextInstrumentIndex);

                // --- 3. Backtrack ---
                schedule[week][instrumentIndex] = null;
            }
        }
    }

    private boolean canAssign(Musician musician, Musician[][] schedule, int week, Instrument instrument) {

        // Does the person play the required instrument?
        if (musician.instrument != instrument) {
            return false;
        }

        // Is the person available for this week?
        if (!musician.isAvailable(week)) {
            return false;
        }

        // Is this person already playing another instrument *this week*?
        for (int i = 0; i < INSTRUMENTS_NEEDED.length; i++) {
            if (schedule[week][i] != null && schedule[week][i].equals(musician)) {
                return false; 
            }
        }

        return true;
    }

    private void printSchedule(Musician[][] schedule) {
        System.out.println("\nSchedule Solution #" + this.solutionCount);

        
        System.out.printf("%-10s", ""); // 10 spaces for week column
        for (Instrument inst : INSTRUMENTS_NEEDED) {
            System.out.printf("%-15s", inst.name());
        }
        System.out.println();
        System.out.println("-----------------------------------------------------");

        // Print schedule
        for (int week = 0; week < WEEKS_IN_MONTH; week++) {
            System.out.printf("%-10s", "Week " + (week + 1));
            for (int inst = 0; inst < INSTRUMENTS_NEEDED.length; inst++) {
                if (schedule[week][inst] != null) {
                    System.out.printf("%-15s", schedule[week][inst].name);
                } 
            }
            System.out.println();
        }
    }

    /**
     * Main method to set up the data and run the solver.
     */
    public static void main(String[] args) {
        List<Musician> musicianPool = new ArrayList<>();

        musicianPool.add(new Musician("Alice", Instrument.PIANO, true, true, true, true));
        musicianPool.add(new Musician("Bob", Instrument.DRUMS, true, true, false, true));
        musicianPool.add(new Musician("Charlie", Instrument.GUITAR, false, true, true, true));
        musicianPool.add(new Musician("David", Instrument.PIANO, true, false, true, true));
        musicianPool.add(new Musician("Eve", Instrument.DRUMS, false, true, true, true));
        musicianPool.add(new Musician("Frank", Instrument.GUITAR, true, true, true, true));
        musicianPool.add(new Musician("Grace", Instrument.GUITAR, true, false, true, true));

        // --- Run the scheduler ---
        MusicScheduler scheduler = new MusicScheduler(musicianPool);
        scheduler.generateSchedules();
    }
}
