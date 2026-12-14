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

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
