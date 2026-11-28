package at.htl.lending.repository;

import at.htl.lending.dao.Dao;
import at.htl.lending.model.Device;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

// TODO (Aufgabe 3): @ApplicationScoped + privates Feld Dao<Device> + Konstruktor-Injection
// des INTERFACES (Feld-Injection mit @Inject ist gleichwertig)
@ApplicationScoped
public class DeviceRepository {
    private final Dao<Device> dao;

    public DeviceRepository(Dao<Device> dao) {
        this.dao = dao;
    }

    public List<Device> findAll() {
        // TODO: delegieren
        return dao.findAll();
    }

    public Optional<Device> findById(long id) {
        // TODO: delegieren
        return dao.findById(id);
    }

    public List<Device> findByType(String type) {
        // TODO: findAll().stream(), equalsIgnoreCase-Filter, toList()
        return dao.findAll().stream()
                .filter(device -> device.type().equalsIgnoreCase(type))
                .toList();
    }

    public Optional<Device> save(Device device) {
        // TODO: id == null -> insert, sonst update
        return device.id() == null ? Optional.of(dao.insert(device)) : dao.update(device);
    }
}