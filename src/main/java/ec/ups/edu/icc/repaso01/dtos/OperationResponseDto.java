package ec.ups.edu.icc.repaso01.dtos;

import java.util.List;

public class OperationResponseDto {
    private String message;

    public OperationResponseDto(String message) {
        this.message = message;
    }

    public OperationResponseDto() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    

}
