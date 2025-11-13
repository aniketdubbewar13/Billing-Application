package in.aniketdubbewar.billing.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Pageable;

import in.aniketdubbewar.billing.io.OrderRequest;
import in.aniketdubbewar.billing.io.OrderResponse;
import in.aniketdubbewar.billing.io.PaymentVerificationRequest;

public interface OrderService {
	
	OrderResponse createOrder(OrderRequest  request);
	
	void deleteOrder(String orderId);
	
	List<OrderResponse> getLatestOrders();

	OrderResponse verifyPayment(PaymentVerificationRequest request);
	
	Double sumSalesByDate(LocalDate date);
	
	Long countByOrderDate(LocalDate date);
	
	List<OrderResponse> findRecentOrders();

}
