package EncapsulationOrder;

public class Order {
	private String orderId;
	private double totalAmount;
	private String status;

	public Order(String orderId, double totalAmount) {
		this.orderId = orderId;

		if (totalAmount > 0) {
			this.totalAmount = totalAmount;
		} else {
			this.totalAmount = 0;
			System.out.println("Invalid order amount");
		}

		this.status = "PLACED";
	}

	public String getOrderId() {
		return orderId;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public String getStatus() {
		System.out.println("DELIVERED");
		return status;
	}

	public void shipOrder() {
		if ("PLACED".equals(this.status)) {
			status = "SHIPPED";
			System.out.println("Order " + orderId + " has been SHIPPED");
		} else {
			System.out.println("Cannot ship order in current state: " + status);
		}
	}

	public void deliverOrder() {
		if ("SHIPPED".equals(this.status)) {
			status = "DELIVERED";
			System.out.println("Order " + orderId + " has been DELIVERED");
		} else {
			System.out.println("Cannot deliver order before shipping. Current state: " + status);
		}
	}

	public void cancelOrder() {
		if ("PLACED".equals(this.status)) {
			status = "CANCELLED";
			System.out.println("Order " + orderId + " has been CANCELLED");
		} else {
			System.out.println("Cancellation blocked! Order is already " + status);
		}
	}
}
