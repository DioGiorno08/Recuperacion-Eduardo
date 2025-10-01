package recuperacion.Eduardo.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class ActorDTO {

    private Long id;
    @NotBlank(message = "Ingresar nombre")
    private String ActorNombre;

    @NotNull(message = "Debe ingresar la fecha")
    private String FECHA_NACIMIENTO;

    @NotNull(message = "La Nacionalidad del actor no puede ser nulo")
    private Long Nacionalidad;

    @Size()
    private String PREMIOS_OSCAR;

    @NotNull(message = "El estado del sitio web no debe ser nulo")
    private String SITIO_WEB;

}