import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Repository {
    private static final Path file = Path.of("src/main/java/repository", "datas.json");

    private static final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule()) // necessário para LocalDate
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS) // data como "2026-11-16"
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private Repository() {

    }

    // ---------- CRUD ----------

    public static List<Task> findAll() {
        try {
            if (!Files.exists(file) || Files.size(file) == 0) {
                return new ArrayList<>();
            }
            return mapper.readValue(file.toFile(), new TypeReference<List<Task>>() {});
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao ler " + file, e);
        }
    }

    public static Task add(Task task) {
        List<Task> tasks = findAll();
        int nextId = tasks.stream().mapToInt(Task::getId).max().orElse(0) + 1;
        task.setId(nextId);
        tasks.add(task);
        saveAll(tasks);
        return task;
    }

    /** @return true se encontrou a tarefa e marcou como feita, false se o id não existe */
    public static boolean markAsDone(int id) {
        List<Task> tasks = findAll();
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setDone(true);
                saveAll(tasks);
                return true;
            }
        }
        return false;
    }

    /** @return true se removeu, false se o id não existe */
    public static boolean remove(int id) {
        List<Task> tasks = findAll();
        boolean removed = tasks.removeIf(task -> task.getId() == id);
        if (removed) {
            saveAll(tasks);
        }
        return removed;
    }

    private static void saveAll(List<Task> tasks) {
        try {
            Files.createDirectories(file.getParent());
            mapper.writerWithDefaultPrettyPrinter().writeValue(file.toFile(), tasks);
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao salvar " + file, e);
        }
    }

    // ---------- utilitários de JSON em String ----------

    public static String toJson(Object obj) {
        try {
            return mapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Erro ao gerar JSON", e);
        }
    }

    public static <T> T fromJson(String json, Class<T> tipo) {
        try {
            return mapper.readValue(json, tipo);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("JSON inválido", e);
        }
    }
}
