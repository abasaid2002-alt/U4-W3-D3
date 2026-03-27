package abanobsaid.dao;

import abanobsaid.entities.Location;
import abanobsaid.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class LocationDAO {

    private final EntityManager entityManager;

    public LocationDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Location nuovaLocation) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.persist(nuovaLocation);
        transaction.commit();
        System.out.println("Location salvata con id: " + nuovaLocation.getId());
    }

    public Location getById(long locationId) {
        Location locationTrovata = entityManager.find(Location.class, locationId);

        if (locationTrovata == null) {
            throw new NotFoundException("Location", locationId);
        }

        return locationTrovata;
    }

    public void delete(long locationId) {
        Location locationTrovata = getById(locationId);

        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.remove(locationTrovata);
        transaction.commit();

        System.out.println("Location eliminata con id: " + locationId);
    }
}