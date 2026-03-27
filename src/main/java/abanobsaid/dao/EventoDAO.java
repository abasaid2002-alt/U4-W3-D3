package abanobsaid.dao;

import abanobsaid.entities.Evento;
import abanobsaid.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EventoDAO {

    private final EntityManager entityManager;

    public EventoDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Evento nuovoEvento) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.persist(nuovoEvento);
        transaction.commit();
        System.out.println("Evento salvato con id: " + nuovoEvento.getId());
    }

    public Evento getById(long eventoId) {
        Evento eventoTrovato = entityManager.find(Evento.class, eventoId);

        if (eventoTrovato == null) {
            throw new NotFoundException("Evento", eventoId);
        }

        return eventoTrovato;
    }

    public void delete(long eventoId) {
        Evento eventoTrovato = getById(eventoId);

        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.remove(eventoTrovato);
        transaction.commit();

        System.out.println("Evento eliminato con id: " + eventoId);
    }
}