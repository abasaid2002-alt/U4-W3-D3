package abanobsaid.dao;

import abanobsaid.entities.Persona;
import abanobsaid.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class PersonaDAO {

    private final EntityManager entityManager;

    public PersonaDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Persona nuovaPersona) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.persist(nuovaPersona);
        transaction.commit();
        System.out.println("Persona salvata con id: " + nuovaPersona.getId());
    }

    public Persona getById(long personaId) {
        Persona personaTrovata = entityManager.find(Persona.class, personaId);

        if (personaTrovata == null) {
            throw new NotFoundException("Persona", personaId);
        }

        return personaTrovata;
    }

    public void delete(long personaId) {
        Persona personaTrovata = getById(personaId);

        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.remove(personaTrovata);
        transaction.commit();

        System.out.println("Persona eliminata con id: " + personaId);
    }
}