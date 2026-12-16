package pl.put.poznan.transformer.rest.dto;

import java.time.LocalDateTime;

/**
 * Odpowiedz JSON zwracana w przypadku bledu zadania REST API.
 */
public class ErrorResponse {

    private int status;
    private String message;
    private String timestamp;

    /**
     * Tworzy obiekt bledu z biezacym znacznikiem czasu.
     *
     * @param status  kod statusu HTTP (np. 400)
     * @param message komunikat opisujacy blad
     */
    public ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now().toString();
    }

    /**
     * Zwraca kod statusu HTTP.
     *
     * @return kod statusu HTTP
     */
    public int getStatus() {
        return status;
    }

    /**
     * Ustawia kod statusu HTTP.
     *
     * @param status kod statusu HTTP
     */
    public void setStatus(int status) {
        this.status = status;
    }

    /**
     * Zwraca komunikat bledu.
     *
     * @return komunikat opisujacy blad
     */
    public String getMessage() {
        return message;
    }

    /**
     * Ustawia komunikat bledu.
     *
     * @param message komunikat opisujacy blad
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Zwraca znacznik czasu.
     *
     * @return data i czas wystapienia bledu
     */
    public String getTimestamp() {
        return timestamp;
    }

    /**
     * Ustawia znacznik czasu.
     *
     * @param timestamp data i czas wystapienia bledu
     */
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
