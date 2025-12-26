package SOA.TD1.exception;

import SOA.TD1.dto.ErrorResponseDTO;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidationException(MethodArgumentNotValidException e) {
        String errorMessage = "Erreur de validation: ";
        if (e.getBindingResult().getFieldError() != null) {
            errorMessage += e.getBindingResult().getFieldError().getDefaultMessage();
        } else {
            errorMessage += "Données invalides";
        }
        return ResponseEntity.badRequest().body(new ErrorResponseDTO(errorMessage));
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ErrorResponseDTO> handleDataAccessException(DataAccessException e) {
        String errorMessage = "Erreur d'accès à la base de données. ";
        if (e.getCause() != null) {
            errorMessage += e.getCause().getMessage();
        } else {
            errorMessage += "Vérifiez que MySQL est démarré et accessible.";
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(new ErrorResponseDTO(errorMessage));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponseDTO> handleRuntimeException(RuntimeException e) {
        return ResponseEntity.badRequest()
            .body(new ErrorResponseDTO(e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleGenericException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(new ErrorResponseDTO("Erreur interne du serveur: " + e.getMessage()));
    }
}

