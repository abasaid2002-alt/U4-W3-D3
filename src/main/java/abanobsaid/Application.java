package abanobsaid;

import abanobsaid.dao.EventoDAO;
import abanobsaid.dao.LocationDAO;
import abanobsaid.dao.PartecipazioneDAO;
import abanobsaid.dao.PersonaDAO;
import abanobsaid.entities.*;
import abanobsaid.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Application {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("u4w3d3pu");

    public static void main(String[] args) {
        EntityManager em = emf.createEntityManager();

        EventoDAO eventoDAO = new EventoDAO(em);
        LocationDAO locationDAO = new LocationDAO(em);
        PersonaDAO personaDAO = new PersonaDAO(em);
        PartecipazioneDAO partecipazioneDAO = new PartecipazioneDAO(em);

        Location location = new Location("Stadio Olimpico", "Roma");
        locationDAO.save(location);

        Evento evento = new Evento(
                "Concerto rock",
                LocalDate.of(2026, 4, 10),
                "Serata musicale dal vivo",
                TipoEvento.PUBBLICO,
                500,
                location
        );
        location.getListaEventi().add(evento);
        eventoDAO.save(evento);

        Persona persona = new Persona(
                "Abanob",
                "Said",
                "abanob.said@email.com",
                LocalDate.of(2002, 4, 23),
                Sesso.M
        );
        personaDAO.save(persona);

        Partecipazione partecipazione = new Partecipazione(persona, evento, Stato.CONFERMATA);
        persona.getListaPartecipazioni().add(partecipazione);
        evento.getListaPartecipazioni().add(partecipazione);
        partecipazioneDAO.save(partecipazione);

        try {
            System.out.println(eventoDAO.getById(evento.getId()));
            System.out.println(personaDAO.getById(persona.getId()));
            System.out.println(partecipazioneDAO.getById(partecipazione.getId()));
            System.out.println(locationDAO.getById(location.getId()));
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }

        em.close();
        emf.close();
    }
}