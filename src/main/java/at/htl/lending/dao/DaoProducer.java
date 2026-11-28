package at.htl.lending.dao;

import at.htl.lending.model.Device;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;

// TODO (Aufgabe 2): @ApplicationScoped auf die Klasse,
@ApplicationScoped
public class DaoProducer {

    @Produces
    @ApplicationScoped
    public Dao<Device> deviceDao() {
        return new InMemoryDao<>();
    }
}