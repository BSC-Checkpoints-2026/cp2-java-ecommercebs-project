package fiap.com.br.ecommercebs.order;

public interface OrderSummary {

    String getDescription();

    Double getTotalAmount();

    OrderStatus getStatus();

}