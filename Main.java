public class Main {
	public static void main(String[] args) {
		TicketManager manager = new TicketManager();
		manager.seedSampleData();
		if (args != null && args.length > 0 && "demo".equalsIgnoreCase(args[0])) {
			System.out.println("Demo mode: listing seeded data and exiting");
			manager.listVehicles();
			manager.listRoutes();
			return;
		}
		manager.run();
	}
}

