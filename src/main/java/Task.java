import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor // o Jackson precisa dele para ler o JSON
public class Task {
    private int id;
    private static int nextId = 1;
    private String name;
    private String text;
    private LocalDate date;
    private boolean done;

    public Task(String name, String text, LocalDate date) {
        this.name = name;
        this.text = text;
        this.date = date;
        this.done = false;

        this.id = nextId;
    }

    // calculado na hora (antes era um campo inicializado com date nulo -> NullPointerException)
    @JsonIgnore
    public LocalDate getLimitDate() {
        return date.plusDays(3);
    }

    public static void add(String name, String text) {
        Repository.add(new Task(name, text, LocalDate.now()));
    }

    public static boolean markAsDone(int id) {
        return Repository.markAsDone(id);
    }

    public static boolean remove(int id) {
        return Repository.remove(id);
    }

    public void unmarkAsDone() {
        this.done = false;
    }

    public void deleteInTime(int id) {

    }

    @Override
    public String toString() {
        return "[" + (done ? "x" : " ") + "] " + name + " - " + text + " (" + date + ")";
    }

    public int getId() {
        return id;
    }

    public void setDone(boolean b) {
        this.done = b;
    }

    public void setId(int nextId) {
        this.id = nextId;
    }
}