package pl.put.poznan.transformer.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.put.poznan.transformer.rest.dto.ErrorResponse;

/**
 * Globalny handler wyjatkow dla warstwy REST API.
 * Zapewnia spojne kody odpowiedzi HTTP oraz format JSON przy bledach.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Obsluguje bledy parsowania niepoprawnego formatu JSON w ciele zadania.
     *
     * @param ex wyjatek deserializacji JSON
     * @return odpowiedz HTTP 400 Bad Request
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleUnreadableJson(HttpMessageNotReadableException ex) {
        logger.warn("Niepoprawny format JSON w zadaniu: {}", ex.getMessage());
        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Niepoprawny format danych wejsciowych JSON."
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Obsluguje bledy walidacji brakujacych lub niepoprawnych pol scenariusza.
     *
     * @param ex wyjatek walidacji
     * @return odpowiedz HTTP 400 Bad Request
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex) {
        logger.warn("Blad walidacji danych wejsciowych: {}", ex.getMessage());
        ErrorResponse error = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Obsluguje nieoczekiwane bledy wewnetrzne serwera.
     *
     * @param ex nieobsluzony wyjatek
     * @return odpowiedz HTTP 500 Internal Server Error
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        logger.error("Nieoczekiwany blad serwera podczas obslugi zadania", ex);
        ErrorResponse error = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Wystapil wewnetrzny blad serwera."
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
