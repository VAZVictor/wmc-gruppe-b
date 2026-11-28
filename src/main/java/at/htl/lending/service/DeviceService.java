package at.htl.lending.service;

import at.htl.lending.model.Device;
import at.htl.lending.repository.DeviceRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

// TODO (Aufgabe 3): @ApplicationScoped + privates Feld DeviceRepository + Konstruktor-Injection.
// ACHTUNG: kein HTTP / keine Statuscodes hier (-3 Punkte)!
@ApplicationScoped
public class DeviceService {
    private final DeviceRepository repository;

    public DeviceService(DeviceRepository repository) {
        this.repository = repository;
    }

    public List<Device> list(String type) {
        // TODO: null oder blank -> findAll(), sonst findByType(...)
        return type == null || type.isBlank()
                ? repository.findAll()
                : repository.findByType(type);
    }

    public Device get(long id) {
        // TODO: findById(...).orElseThrow(() -> new DeviceNotFoundException(id))
        return repository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException(id));
    }

    public Device create(Device device) {
        // TODO: id und lentTo vom Client IGNORIEREN (null), dann save
        Device cleanDevice = new Device(null, device.name(), device.type(), device.condition(), null);
        return repository.save(cleanDevice).orElseThrow();
    }

    public Device lend(long id, String pupil) {
        // TODO: get(id); lentTo != null -> AlreadyLentException; sonst withLentTo(pupil) + save
        Device device = get(id);
        if (device.lentTo() != null) {
            throw new AlreadyLentException(id);
        }
        return repository.save(device.withLentTo(pupil)).orElseThrow();
    }
}