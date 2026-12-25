# Spring Boot Testing Demo

Progetto didattico per mettere in pratica i test unitari e di integrazione con Spring Boot, JUnit, Mockito e MockMvc in un'API REST per la prenotazione di campi sportivi.

## Funzionalità

- Registrazione degli utenti con controllo dell'unicità dell'email.
- Creazione e consultazione degli sport e dei campi sportivi.
- Ricerca dei campi sportivi per tipologia di sport.
- Creazione, consultazione e cancellazione delle prenotazioni.
- Controllo della disponibilità dei campi sportivi e delle sovrapposizioni tra prenotazioni.
- Calcolo automatico del prezzo in base alla durata della prenotazione e alla tariffa oraria.
- Gestione dello stato delle prenotazioni (CONFIRMED e CANCELLED) e dei campi sportivi (ACTIVE e MAINTENANCE).
- Validazione dei dati in ingresso e gestione centralizzata delle eccezioni.
- Autenticazione HTTP Basic e autorizzazione basata sui ruoli USER e ADMIN tramite Spring Security.

## Test implementati

- Repository Test con `@DataJpaTest` per verificare le query personalizzate e le sovrapposizioni tra prenotazioni.
- Unit Test dei Service con Mockito per verificare la logica di business, il calcolo del prezzo e la gestione delle eccezioni.
- Controller Test con `@WebMvcTest` e MockMvc per verificare le risposte HTTP, il contenuto JSON e la validazione dei dati.
- Security Test con `@WithMockUser` per verificare le autorizzazioni e le risposte HTTP 401 e 403.
- Integration Test con `@SpringBootTest` e `@AutoConfigureMockMvc` per verificare il flusso completo di creazione di uno sport, dalla richiesta HTTP al salvataggio nel database.
- Utilizzo di `@Transactional` per il rollback automatico delle modifiche al database al termine dei test.

## Tecnologie utilizzate

- Java 17
- Spring Boot e Spring MVC
- Spring Security
- Spring Data JPA e Hibernate
- Jakarta Bean Validation
- JUnit Jupiter
- Mockito
- AssertJ
- MockMvc
- MySQL
- Maven
- Lombok
