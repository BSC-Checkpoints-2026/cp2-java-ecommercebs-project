package fiap.com.br.ecommercebs.customer;

public record CustomerResponse (
    Long id,
    String name,
    String email,
    String cpf,
    String phone,
    Boolean active
) {
}
