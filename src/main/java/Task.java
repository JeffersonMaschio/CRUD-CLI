import lombok.Getter;

import java.time.LocalDate;

@Getter
public class Task {
    //private int id (?)
    private String name;
    private String text;
    private LocalDate date;
    private boolean done;

    public Task(String name, String text, LocalDate date) {
        this.name = name;
        this.text = text;
        this.date = date;
        this.done = false;
    }


}
