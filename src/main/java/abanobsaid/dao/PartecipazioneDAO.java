package abanobsaid.dao;

import abanobsaid.entities.Partecipazione;
import abanobsaid.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class PartecipazioneDAO {

    private final EntityManager entityManager;

    public PartecipazioneDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Partecipazione nuovaPartecipazione) {
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.persist(nuovaPartecipazione);
        transaction.commit();
        System.out.println("Partecipazione salvata con id: " + nuovaPartecipazione.getId());
    }

    public Partecipazione getById(long partecipazioneId) {
        Partecipazione partecipazioneTrovata = entityManager.find(Partecipazione.class, partecipazioneId);

        if (partecipazioneTrovata == null) {
            throw new NotFoundException("Partecipazione", partecipazioneId);
        }

        return partecipazioneTrovata;
    }

    public void delete(long partecipazioneId) {
        Partecipazione partecipazioneTrovata = getById(partecipazioneId);

        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        entityManager.remove(partecipazioneTrovata);
        transaction.commit();

        System.out.println("Partecipazione eliminata con id: " + partecipazioneId);
    }
}