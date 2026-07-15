package ec.ups.edu.icc.repaso01.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.function.EntityResponse;

import ec.ups.edu.icc.repaso01.dtos.OperationResponseDto;

@RestControllerAdvice
public class GlobalHandlerException {
    
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<OperationResponseDto> handlerNotFound(NotFoundException ex){

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new OperationResponseDto(ex.getMessage()));
    }




    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<OperationResponseDto> handlerConflict(ConflictException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new OperationResponseDto(ex.getMessage()));
    }

    
}
