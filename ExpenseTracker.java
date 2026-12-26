package expensetracker;


	import java.io.IOException;
	import java.nio.file.*;
	import java.time.LocalDate;
	import java.util.*;
	import java.util.stream.Collectors;

	public class ExpenseTracker {

	    static class Expense {
	        final LocalDate date;
	        final String category;
	        final String description;
	        final double amount;

	        Expense(LocalDate date, String category, String description, double amount) {
	            this.date = date;
	            this.category = category.replace(",", ";");
	            this.description = description.replace(",", ";");
	            this.amount = amount;
	        }

	        String toCsv() {
	            return date + "," + category + "," + description + "," + amount;
	        }

	        static Expense fromCsv(String line) {
	            String[] p = line.split(",", 4);
	            return new Expense(LocalDate.parse(p[0]), p[1], p[2], Double.parseDouble(p[3]));
	        }

	        @Override
	        public String toString() {
	            return String.format("%s | %-12s | %-25s | %10.2f", date, category, description, amount);
	        }
	    }

	    private static final Path FILE = Paths.get("expenses.csv");
	    private static final List<Expense> expenses = new ArrayList<>();
	    private static final Scanner in = new Scanner(System.in);

	    public static void main(String[] args) {
	        load();
	        while (true) {
	            System.out.println("\n1) Add expense");
	            System.out.println("2) List all");
	            System.out.println("3) Summary by category");
	            System.out.println("4) Delete expense");
	            System.out.println("5) Quit");
	            System.out.print("> ");

	            switch (in.nextLine().trim()) {
	                case "1": add(); break;
	                case "2": list(); break;
	                case "3": summary(); break;
	                case "4": delete(); break;
	                case "5": return;
	                default: System.out.println("Pick 1-5.");
	            }
	        }
	    }

	    static void add() {
	        System.out.print("Category (food, travel, ...): ");
	        String category = in.nextLine().trim();
	        System.out.print("Description: ");
	        String description = in.nextLine().trim();
	        double amount = readAmount();
	        System.out.print("Date (yyyy-mm-dd, blank for today): ");
	        String d = in.nextLine().trim();

	        LocalDate date;
	        try {
	            date = d.isEmpty() ? LocalDate.now() : LocalDate.parse(d);
	        } catch (Exception e) {
	            System.out.println("Bad date, using today.");
	            date = LocalDate.now();
	        }

	        expenses.add(new Expense(date, category, description, amount));
	        save();
	        System.out.println("Added.");
	    }

	    static double readAmount() {
	        while (true) {
	            System.out.print("Amount: ");
	            try {
	                double a = Double.parseDouble(in.nextLine().trim());
	                if (a > 0) return a;
	            } catch (NumberFormatException ignored) { }
	            System.out.println("Enter a positive number.");
	        }
	    }

	    static void list() {
	        if (expenses.isEmpty()) {
	            System.out.println("Nothing logged yet.");
	            return;
	        }
	        for (int i = 0; i < expenses.size(); i++) {
	            System.out.println((i + 1) + ". " + expenses.get(i));
	        }
	        double total = expenses.stream().mapToDouble(e -> e.amount).sum();
	        System.out.printf("Total: %.2f%n", total);
	    }

	    static void summary() {
	        Map<String, Double> byCategory = expenses.stream()
	                .collect(Collectors.groupingBy(e -> e.category,
	                        TreeMap::new,
	                        Collectors.summingDouble(e -> e.amount)));
	        byCategory.forEach((cat, sum) -> System.out.printf("%-12s %10.2f%n", cat, sum));
	    }

	    static void delete() {
	        list();
	        if (expenses.isEmpty()) return;
	        System.out.print("Number to delete: ");
	        try {
	            int n = Integer.parseInt(in.nextLine().trim());
	            expenses.remove(n - 1);
	            save();
	            System.out.println("Deleted.");
	        } catch (Exception e) {
	            System.out.println("Invalid number.");
	        }
	    }

	    static void save() {
	        List<String> lines = expenses.stream().map(Expense::toCsv).collect(Collectors.toList());
	        try {
	            Files.write(FILE, lines);
	        } catch (IOException e) {
	            System.out.println("Could not save: " + e.getMessage());
	        }
	    }

	    static void load() {
	        if (!Files.exists(FILE)) return;
	        try {
	            for (String line : Files.readAllLines(FILE)) {
	                if (!line.isBlank()) expenses.add(Expense.fromCsv(line));
	            }
	        } catch (Exception e) {
	            System.out.println("Could not read saved data: " + e.getMessage());
	        }
	    }
	}


