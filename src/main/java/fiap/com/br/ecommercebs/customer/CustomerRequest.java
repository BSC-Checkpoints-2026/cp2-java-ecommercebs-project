package fiap.com.br.ecommercebs.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CustomerRequest(
    @NotBlank
    String name,

    @NotBlank
    @Email
    String email,

    @NotBlank
    @Pattern(
        regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}",
        message = "CPF deve seguir o seguinte padrão: 000.000.000-00"
    )
    String cpf,

    @NotBlank
    @Pattern(
        regexp = "\\(\\d{2}\\)\\s?\\d{4,5}-\\d{4}",
        message = "Telefone deve seguir o seguinte padrão: (00) 00000-0000"
    )
    String phone,

    @NotNull
    Boolean active
) {}
