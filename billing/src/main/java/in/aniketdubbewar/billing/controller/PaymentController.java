package in.aniketdubbewar.billing.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.RazorpayException;

import in.aniketdubbewar.billing.Service.OrderService;
import in.aniketdubbewar.billing.Service.RazorpayService;
import in.aniketdubbewar.billing.io.OrderResponse;
import in.aniketdubbewar.billing.io.PaymentRequest;
import in.aniketdubbewar.billing.io.PaymentVerificationRequest;
import in.aniketdubbewar.billing.io.RazorpayOrderResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/payments")
public class PaymentController {
	
	private final RazorpayService razorpayService;
	private final OrderService orderService;
	
	
	@PostMapping("/create-order")
	@ResponseStatus(HttpStatus.CREATED)
	public RazorpayOrderResponse createRazorpayOrder (@RequestBody PaymentRequest request) throws RazorpayException {
		return razorpayService.createOrder(request.getAmount(), request.getCurrency());
	}
	
	@PostMapping("/verify")
    public OrderResponse verifyPayment(@RequestBody PaymentVerificationRequest request) {
		return orderService.verifyPayment(request);
	}

}
