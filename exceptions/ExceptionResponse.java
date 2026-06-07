package gestao_de_tarefas.exceptions;

import java.util.Date;

public record ExceptionResponse(Date date, String massage, String details) {
}
