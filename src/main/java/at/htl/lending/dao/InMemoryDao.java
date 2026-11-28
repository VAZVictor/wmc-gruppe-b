package at.htl.lending.dao;

import java.util.List;
import java.util.Optional;
import java.util.TreeMap;

// TODO (Aufgabe 2): private Felder ergänzen: TreeMap<Long, T> entities, long nextId = 1
// Tipp: Methoden synchronized machen (Bean ist @ApplicationScoped, Requests laufen parallel)
public class InMemoryDao<T extends Entity<T>> implements Dao<T> {
    private final TreeMap<Long, T> entities = new TreeMap<>();
    private long nextId = 1L;

    @Override
    public synchronized List<T> findAll() {
        // TODO: neue Liste aller Entities, sortiert nach id
        return List.copyOf(entities.values());
    }

    @Override
    public synchronized Optional<T> findById(long id) {
        // TODO: Optional.ofNullable(...)
        return Optional.ofNullable(entities.get(id));
    }

    @Override
    public synchronized T insert(T entity) {
        // TODO: id via withId(nextId++) vergeben, speichern, zurückgeben
        T inserted = entity.withId(nextId++);
        entities.put(inserted.id(), inserted);
        return inserted;
    }

    @Override
    public synchronized Optional<T> update(T entity) {
        // TODO: empty wenn id null oder unbekannt, sonst ersetzen + Optional.of
        if (entity.id() == null || !entities.containsKey(entity.id())) {
            return Optional.empty();
        }
        entities.put(entity.id(), entity);
        return Optional.of(entity);
    }
}