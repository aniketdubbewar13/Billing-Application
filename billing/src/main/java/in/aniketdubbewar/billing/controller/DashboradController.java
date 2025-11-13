package in.aniketdubbewar.billing.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.aniketdubbewar.billing.Service.OrderService;
import in.aniketdubbewar.billing.io.DashboradResponse;
import in.aniketdubbewar.billing.io.OrderResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboradController {
	
	private final OrderService orderService;
	
	
	@GetMapping
	public DashboradResponse getDashboardData() {
		LocalDate today = LocalDate.now();
		Double todaySale =  orderService.sumSalesByDate(today);
		Long todayOrderCount = orderService.countByOrderDate(today);
		List<OrderResponse> recentOrders = orderService.findRecentOrders();
		return new DashboradResponse(
				todaySale != null ? todaySale : 0.0 ,
						todayOrderCount != null ? todayOrderCount : 0,
								recentOrders
						
				);
		
		
	}

}
