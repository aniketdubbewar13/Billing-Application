package in.aniketdubbewar.billing.Service;

import com.razorpay.RazorpayException;

import in.aniketdubbewar.billing.io.RazorpayOrderResponse;

public interface RazorpayService {
	
	 RazorpayOrderResponse createOrder(Double amount , String currency) throws RazorpayException;

}
