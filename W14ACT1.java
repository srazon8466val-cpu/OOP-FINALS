import java.util.Scanner;

public class W14ACT1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        runProgram1(scanner);
        runProgram2(scanner);
        runProgram3(scanner);
        runProgram4(scanner);
        runProgram5(scanner);
        runProgram6(scanner);
        runProgram7(scanner);
        runProgram8(scanner);
        runProgram9(scanner);
        runProgram10(scanner);

        System.out.println("\nAll 10 programs completed!");
        scanner.close();
    }

    public static int getValidatedInt(Scanner scanner, String prompt, int min, int max) {
        int value = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                if (value >= min && value <= max) {
                    valid = true;
                } else {
                    System.out.println("Invalid input. Enter a value between " + min + " and " + max + ".");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next();
            }
        }
        return value;
    }

    public static void runProgram1(Scanner scanner) {
        System.out.println("\n==========================================");
        System.out.println("Program 1: Exam Score Statistics");
        System.out.println("==========================================");
        int n = getValidatedInt(scanner, "Enter number of students (1-50): ", 1, 50);
        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            scores[i] = getValidatedInt(scanner, "Enter score for Student " + (i + 1) + " (0-100): ", 0, 100);
        }

        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passing = 0;
        int failing = 0;

        for (int i = 0; i < n; i++) {
            sum += scores[i];
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
            if (scores[i] >= 75) {
                passing++;
            } else {
                failing++;
            }
        }

        double average = (double) sum / n;

        System.out.printf("\nAverage Score: %.2f\n", average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);
        System.out.println("Passing (>=75): " + passing);
        System.out.println("Failing (<75): " + failing);
        System.out.print("Student number(s) tied for highest score: ");
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) {
                System.out.print((i + 1) + " ");
            }
        }
        System.out.println();
    }

    public static void runProgram2(Scanner scanner) {
        System.out.println("\n==========================================");
        System.out.println("Program 2: Store Stock Reorder Report");
        System.out.println("==========================================");
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int[] stock = new int[4];

        for (int i = 0; i < 4; i++) {
            stock[i] = getValidatedInt(scanner, "Enter current stock for " + names[i] + " (0-10000): ", 0, 10000);
        }

        int totalStock = 0;
        int totalSuggestedOrder = 0;

        System.out.println("\nProduct Reorder Report:");
        for (int i = 0; i < 4; i++) {
            totalStock += stock[i];
            if (stock[i] <= reorder[i]) {
                int suggestedOrder = target[i] - stock[i];
                totalSuggestedOrder += suggestedOrder;
                System.out.println("[FLAGGED] " + names[i] + " | Stock: " + stock[i] +
                        " | Reorder Level: " + reorder[i] + " | Suggested Order: " + suggestedOrder +
                        " (Target: " + target[i] + ")");
            } else {
                System.out.println("[OK]      " + names[i] + " | Stock: " + stock[i]);
            }
        }

        System.out.println("\nTotal Units in Stock: " + totalStock);
        System.out.println("Total Suggested Order: " + totalSuggestedOrder);
    }

    public static void runProgram3(Scanner scanner) {
        System.out.println("\n==========================================");
        System.out.println("Program 3: Branch Sales Matrix");
        System.out.println("==========================================");
        int[][] sales = new int[3][5];

        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                sales[b][d] = getValidatedInt(scanner,
                        "Enter sales for Branch " + (b + 1) + ", Day " + (d + 1) + " (0-1000000): ", 0, 1000000);
            }
        }

        int[] branchTotals = new int[3];
        int[] dayTotals = new int[5];
        int grandTotal = 0;

        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                branchTotals[b] += sales[b][d];
                dayTotals[d] += sales[b][d];
                grandTotal += sales[b][d];
            }
        }

        int highestBranchTotal = branchTotals[0];
        for (int b = 1; b < 3; b++) {
            if (branchTotals[b] > highestBranchTotal) {
                highestBranchTotal = branchTotals[b];
            }
        }

        System.out.println("\nSales Matrix & Branch Totals:");
        for (int b = 0; b < 3; b++) {
            System.out.print("Branch " + (b + 1) + ": ");
            for (int d = 0; d < 5; d++) {
                System.out.printf("%8d", sales[b][d]);
            }
            System.out.println(" | Total: PHP " + branchTotals[b]);
        }

        System.out.print("Day Totals: ");
        for (int d = 0; d < 5; d++) {
            System.out.printf("%8d", dayTotals[d]);
        }
        System.out.println("\nGrand Total: PHP " + grandTotal);

        System.out.print("Highest Branch Total (PHP " + highestBranchTotal + ") achieved by Branch(es): ");
        for (int b = 0; b < 3; b++) {
            if (branchTotals[b] == highestBranchTotal) {
                System.out.print((b + 1) + " ");
            }
        }
        System.out.println();
    }

    public static void runProgram4(Scanner scanner) {
        System.out.println("\n==========================================");
        System.out.println("Program 4: Classroom Seat Booking");
        System.out.println("==========================================");
        int[][] seats = new int[4][5];
        int option = 0;

        displaySeatsP4(seats);

        while (option != 4) {
            System.out.println("\nMenu: 1. Book  2. Cancel  3. Display  4. Exit");
            option = getValidatedInt(scanner, "Choose option (1-4): ", 1, 4);

            if (option == 1) {
                int r = getValidatedInt(scanner, "Enter row (1-4): ", 1, 4) - 1;
                int c = getValidatedInt(scanner, "Enter column (1-5): ", 1, 5) - 1;
                if (seats[r][c] == 1) {
                    System.out.println("Rejected: Seat (" + (r + 1) + "," + (c + 1) + ") is already booked.");
                } else {
                    seats[r][c] = 1;
                    System.out.println("Seat (" + (r + 1) + "," + (c + 1) + ") booked successfully.");
                }
                displaySeatsP4(seats);
            } else if (option == 2) {
                int r = getValidatedInt(scanner, "Enter row (1-4): ", 1, 4) - 1;
                int c = getValidatedInt(scanner, "Enter column (1-5): ", 1, 5) - 1;
                if (seats[r][c] == 0) {
                    System.out.println("Rejected: Seat (" + (r + 1) + "," + (c + 1) + ") is already empty.");
                } else {
                    seats[r][c] = 0;
                    System.out.println("Seat (" + (r + 1) + "," + (c + 1) + ") cancelled successfully.");
                }
                displaySeatsP4(seats);
            } else if (option == 3) {
                displaySeatsP4(seats);
            }
        }
    }

    public static void displaySeatsP4(int[][] seats) {
        int available = 0;
        System.out.println("\nClassroom Seat Matrix (0=Available, 1=Booked):");
        System.out.println("    C1 C2 C3 C4 C5");
        for (int r = 0; r < 4; r++) {
            System.out.print("R" + (r + 1) + ": ");
            for (int c = 0; c < 5; c++) {
                System.out.print(" " + seats[r][c] + " ");
                if (seats[r][c] == 0) {
                    available++;
                }
            }
            System.out.println();
        }
        System.out.println("Available Seats: " + available);
    }

    public static void runProgram5(Scanner scanner) {
        System.out.println("\n==========================================");
        System.out.println("Program 5: Temperature Monitoring");
        System.out.println("==========================================");
        int[][] temperatures = new int[3][4];

        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                temperatures[s][p] = getValidatedInt(scanner,
                        "Enter temperature for Sensor " + (s + 1) + ", Period " + (p + 1) + " (-20 to 60): ", -20, 60);
            }
        }

        System.out.println("\nSensor Averages:");
        int maxTemp = temperatures[0][0];

        for (int s = 0; s < 3; s++) {
            int sum = 0;
            for (int p = 0; p < 4; p++) {
                sum += temperatures[s][p];
                if (temperatures[s][p] > maxTemp) {
                    maxTemp = temperatures[s][p];
                }
            }
            double avg = (double) sum / 4.0;
            System.out.printf("Sensor %d Average: %.2f C\n", (s + 1), avg);
        }
System.out.println("\nHigh Temperature Alerts (> 35 C):");
boolean anyAlert = false;
for (int s = 0; s < 3; s++) {
for (int p = 0; p < 4; p++) {
if (temperatures[s][p] > 35) {
System.out.println("Alert: Sensor " + (s + 1) + ", Period " + (p + 1) + " recorded " + temperatures[s][p] + " C");
anyAlert = true;
}
}
}
if (!anyAlert) {
System.out.println("None.");
}
System.out.println("\nMaximum Temperature: " + maxTemp + " C");
System.out.print("Recorded at: ");
for (int s = 0; s < 3; s++) {
for (int p = 0; p < 4; p++) {
if (temperatures[s][p] == maxTemp) {
System.out.print("[Sensor " + (s + 1) + ", Period " + (p + 1) + "] ");
}
}
}
System.out.println();
}
public static void runProgram6(Scanner scanner) {
System.out.println("\n==========================================");
System.out.println("Program 6: Shopping Cart and Checkout");
System.out.println("==========================================");
String[] names = {"USB", "Notebook", "Pen", "Folder"};
int[] prices = {350, 200, 20, 15};
int[] stock = {10, 10, 20, 20};
int[] cart = new int[4];
boolean sessionActive = true;
while (sessionActive) {
System.out.println("\n1. Add Item  2. Remove Quantity  3. View Cart  4. Pay  5. Cancel");
int choice = getValidatedInt(scanner, "Select action (1-5): ", 1, 5);
if (choice == 1) {
for (int i = 0; i < 4; i++) {
System.out.println((i + 1) + ". " + names[i] + " - PHP " + prices[i] + " (Available: " + (stock[i] - cart[i]) + ")");
}
int prod = getValidatedInt(scanner, "Select product (1-4): ", 1, 4) - 1;
int maxAdd = stock[prod] - cart[prod];
if (maxAdd == 0) {
System.out.println("No more stock available for " + names[prod] + ".");
} else {
int qty = getValidatedInt(scanner, "Enter quantity to add (1-" + maxAdd + "): ", 1, maxAdd);
cart[prod] += qty;
System.out.println("Added " + qty + " x " + names[prod] + " to cart.");
}
} else if (choice == 2) {
boolean empty = true;
for (int i = 0; i < 4; i++) {
if (cart[i] > 0) {
empty = false;
System.out.println((i + 1) + ". " + names[i] + " (In cart: " + cart[i] + ")");
}
}
if (empty) {
System.out.println("Cart is empty.");
} else {
int prod = getValidatedInt(scanner, "Select product to remove (1-4): ", 1, 4) - 1;
if (cart[prod] == 0) {
System.out.println("Rejected: Product is not in the cart.");
} else {
int qty = getValidatedInt(scanner, "Enter quantity to remove (1-" + cart[prod] + "): ", 1, cart[prod]);
cart[prod] -= qty;
System.out.println("Removed " + qty + " x " + names[prod] + " from cart.");
}
}
} else if (choice == 3) {
displayCartP6(names, prices, cart);
} else if (choice == 4) {
long subtotalCentavos = 0;
for (int i = 0; i < 4; i++) {
subtotalCentavos += (long) cart[i] * prices[i] * 100L;
}
if (subtotalCentavos == 0) {
System.out.println("Rejected: Cannot checkout an empty cart.");
} else {
long discountCentavos = 0;
if (subtotalCentavos >= 100000L) {
discountCentavos = (subtotalCentavos * 10L + 50L) / 100L;
}
long finalCentavos = subtotalCentavos - discountCentavos;
System.out.printf("Subtotal: PHP %.2f\n", subtotalCentavos / 100.0);
System.out.printf("Discount (10%% if >= 1000): PHP %.2f\n", discountCentavos / 100.0);
System.out.printf("Final Amount Due: PHP %.2f\n", finalCentavos / 100.0);
int cashPesos = getValidatedInt(scanner, "Enter cash payment in whole pesos: ", 0, 10000000);
long cashCentavos = cashPesos * 100L;
if (cashCentavos < finalCentavos) {
System.out.println("Rejected: Insufficient payment. Cart and stock remain unchanged.");
} else {
for (int i = 0; i < 4; i++) {
stock[i] -= cart[i];
}
long changeCentavos = cashCentavos - finalCentavos;
System.out.println("\n========== RECEIPT ==========");
for (int i = 0; i < 4; i++) {
if (cart[i] > 0) {
System.out.printf("%-10s x%d  PHP %.2f\n", names[i], cart[i], (cart[i] * prices[i]));
}
}
System.out.println("-----------------------------");
System.out.printf("Subtotal:      PHP %.2f\n", subtotalCentavos / 100.0);
System.out.printf("Discount:      PHP %.2f\n", discountCentavos / 100.0);
System.out.printf("Total Due:     PHP %.2f\n", finalCentavos / 100.0);
System.out.printf("Cash Paid:     PHP %.2f\n", cashCentavos / 100.0);
System.out.printf("Change:        PHP %.2f\n", changeCentavos / 100.0);
System.out.println("=============================");
sessionActive = false;
}
}
} else if (choice == 5) {
System.out.println("Order cancelled. Stock remains unchanged.");
sessionActive = false;
}
}
}
public static void displayCartP6(String[] names, int[] prices, int[] cart) {
long subtotalCentavos = 0;
System.out.println("\nCurrent Cart:");
for (int i = 0; i < 4; i++) {
if (cart[i] > 0) {
long lineTotal = (long) cart[i] * prices[i] * 100L;
subtotalCentavos += lineTotal;
System.out.printf("- %s: %d @ PHP %d = PHP %.2f\n", names[i], cart[i], prices[i], lineTotal / 100.0);
}
}
if (subtotalCentavos == 0) {
System.out.println("(Empty)");
} else {
System.out.printf("Subtotal: PHP %.2f\n", subtotalCentavos / 100.0);
}
}
public static void runProgram7(Scanner scanner) {
System.out.println("\n==========================================");
System.out.println("Program 7: Warehouse Stock Transfers");
System.out.println("==========================================");
int[][] stock = {
{20, 30, 40, 50},
{15, 25, 35, 45},
{10, 20, 30, 40}
};
int[][] history = new int[50][4];
int historyCount = 0;
displayStockP7(stock);
int choice = 0;
while (choice != 4) {
System.out.println("\n1. Transfer Stock  2. Display Stock  3. Show History  4. Exit");
choice = getValidatedInt(scanner, "Select operation (1-4): ", 1, 4);
if (choice == 1) {
int src = getValidatedInt(scanner, "Enter source warehouse (1-3): ", 1, 3) - 1;
int dest = getValidatedInt(scanner, "Enter destination warehouse (1-3): ", 1, 3) - 1;
int prod = getValidatedInt(scanner, "Enter product number (1-4): ", 1, 4) - 1;
int qty = getValidatedInt(scanner, "Enter quantity to transfer (1-1000): ", 1, 1000);
if (src == dest) {
System.out.println("Rejected: Source and destination warehouses must be different.");
} else if (historyCount >= 50) {
System.out.println("Rejected: Transfer history log is full (max 50 records).");
} else if (qty > stock[src][prod]) {
System.out.println("Rejected: Insufficient stock in Warehouse " + (src + 1) + " (Available: " + stock[src][prod] + ").");
} else if (stock[dest][prod] + qty > 1000) {
System.out.println("Rejected: Destination warehouse exceeds capacity limit of 1000.");
} else {
stock[src][prod] -= qty;
stock[dest][prod] += qty;
history[historyCount][0] = src + 1;
history[historyCount][1] = dest + 1;
history[historyCount][2] = prod + 1;
history[historyCount][3] = qty;
historyCount++;
System.out.println("Transfer successful.");
displayStockP7(stock);
}
} else if (choice == 2) {
displayStockP7(stock);
} else if (choice == 3) {
System.out.println("\nTransfer Audit Trail (" + historyCount + "/50):");
if (historyCount == 0) {
System.out.println("No transfers recorded.");
} else {
for (int i = 0; i < historyCount; i++) {
System.out.println((i + 1) + ". Warehouse " + history[i][0] + " -> Warehouse " + history[i][1] +
" | Product " + history[i][2] + " | Qty: " + history[i][3]);
}
}
}
}
}
public static void displayStockP7(int[][] stock) {
int[] productTotals = new int[4];
int grandTotal = 0;
System.out.println("\nWarehouse Stock Matrix:");
System.out.println("             P1    P2    P3    P4");
for (int w = 0; w < 3; w++) {
System.out.print("Warehouse " + (w + 1) + ":");
for (int p = 0; p < 4; p++) {
System.out.printf("%5d ", stock[w][p]);
productTotals[p] += stock[w][p];
grandTotal += stock[w][p];
}
System.out.println();
}
System.out.print("Prod Totals:");
for (int p = 0; p < 4; p++) {
System.out.printf("%5d ", productTotals[p]);
}
System.out.println("\nCombined Total Stock: " + grandTotal);
}
public static void runProgram8(Scanner scanner) {
System.out.println("\n==========================================");
System.out.println("Program 8: Student Performance Analyzer");
System.out.println("==========================================");
int n = getValidatedInt(scanner, "Enter number of students (2-10): ", 2, 10);
int[][] marks = new int[n][4];
double[] average = new double[n];
boolean[] qualified = new boolean[n];
int[] order = new int[n];
for (int s = 0; s < n; s++) {
order[s] = s;
int sum = 0;
boolean allAtLeast60 = true;
for (int subj = 0; subj < 4; subj++) {
marks[s][subj] = getValidatedInt(scanner,
"Enter Student " + (s + 1) + " Subject " + (subj + 1) + " score (0-100): ", 0, 100);
sum += marks[s][subj];
if (marks[s][subj] < 60) {
allAtLeast60 = false;
}
}
average[s] = sum / 4.0;
qualified[s] = (average[s] >= 75.0 && allAtLeast60);
}
double[] subjAvg = new double[4];
for (int subj = 0; subj < 4; subj++) {
int sum = 0;
for (int s = 0; s < n; s++) {
sum += marks[s][subj];
}
subjAvg[subj] = (double) sum / n;
}
double minSubjAvg = subjAvg[0];
for (int subj = 1; subj < 4; subj++) {
if (subjAvg[subj] < minSubjAvg) {
minSubjAvg = subjAvg[subj];
}
}
for (int i = 0; i < n - 1; i++) {
for (int j = 0; j < n - 1 - i; j++) {
if (average[order[j]] < average[order[j + 1]]) {
int temp = order[j];
order[j] = order[j + 1];
order[j + 1] = temp;
}
}
}
System.out.println("\nStudent Rankings (Competition Ranking):");
int currentRank = 1;
for (int i = 0; i < n; i++) {
if (i > 0 && average[order[i]] < average[order[i - 1]]) {
currentRank = i + 1;
}
int idx = order[i];
System.out.printf("Rank %d: Student %d | Scores: [%d, %d, %d, %d] | Avg: %.2f | Status: %s\n",
currentRank, (idx + 1), marks[idx][0], marks[idx][1], marks[idx][2], marks[idx][3],
average[idx], (qualified[idx] ? "Qualified" : "Not Qualified"));
}
System.out.println("\nSubject Averages:");
for (int subj = 0; subj < 4; subj++) {
System.out.printf("Subject %d: %.2f\n", (subj + 1), subjAvg[subj]);
}
System.out.print("Subject(s) tied for lowest average: ");
for (int subj = 0; subj < 4; subj++) {
if (Math.abs(subjAvg[subj] - minSubjAvg) < 1e-9) {
System.out.print("Subject " + (subj + 1) + " ");
}
}
System.out.println();
}
public static void runProgram9(Scanner scanner) {
System.out.println("\n==========================================");
System.out.println("Program 9: Consecutive Theater Reservations");
System.out.println("==========================================");
int[][] seats = new int[5][8];
int nextBookingId = 1;
int choice = 0;
while (choice != 4) {
System.out.println("\n1. Book Group  2. Cancel by Booking ID  3. Display Seats  4. Exit");
choice = getValidatedInt(scanner, "Select operation (1-4): ", 1, 4);
if (choice == 1) {
int groupSize = getValidatedInt(scanner, "Enter group size (1-8): ", 1, 8);
boolean booked = false;
for (int r = 0; r < 5 && !booked; r++) {
int consecutive = 0;
int startCol = -1;
for (int c = 0; c < 8; c++) {
if (seats[r][c] == 0) {
if (consecutive == 0) {
startCol = c;
}
consecutive++;
if (consecutive == groupSize) {
for (int k = startCol; k < startCol + groupSize; k++) {
seats[r][k] = nextBookingId;
}
System.out.println("Booked group of " + groupSize + " under Booking ID " + nextBookingId +
" in Row " + (r + 1) + ", Seats " + (startCol + 1) + " to " + (startCol + groupSize) + ".");
nextBookingId++;
booked = true;
break;
}
} else {
consecutive = 0;
startCol = -1;
}
}
}
if (!booked) {
System.out.println("Rejected: No contiguous block of " + groupSize + " seats available in any single row.");
}
displaySeatsP9(seats);
} else if (choice == 2) {
int cancelId = getValidatedInt(scanner, "Enter Booking ID to cancel: ", 1, 1000000);
int freed = 0;
for (int r = 0; r < 5; r++) {
for (int c = 0; c < 8; c++) {
if (seats[r][c] == cancelId) {
seats[r][c] = 0;
freed++;
}
}
}
if (freed == 0) {
System.out.println("Rejected: Unknown or already cancelled Booking ID " + cancelId + ".");
} else {
System.out.println("Cancelled Booking ID " + cancelId + ". Freed " + freed + " seat(s).");
}
displaySeatsP9(seats);
} else if (choice == 3) {
displaySeatsP9(seats);
}
}
}
public static void displaySeatsP9(int[][] seats) {
int available = 0;
System.out.println("\nTheater Seating (0=Available, >0=Booking ID):");
System.out.println("     S1  S2  S3  S4  S5  S6  S7  S8");
for (int r = 0; r < 5; r++) {
System.out.print("R" + (r + 1) + ": ");
for (int c = 0; c < 8; c++) {
System.out.printf("%3d ", seats[r][c]);
if (seats[r][c] == 0) {
available++;
}
}
System.out.println();
}
System.out.println("Available Seats: " + available);
}
public static void runProgram10(Scanner scanner) {
System.out.println("\n==========================================");
System.out.println("Program 10: Weekly Inventory and Lost Sales");
System.out.println("==========================================");
int[] openingStock = {10, 15, 20};
int[] stock = {10, 15, 20};
int[] reorder = {5, 5, 5};
int[] price = {100, 50, 25};
int[][] received = new int[3][7];
int[][] demand = new int[3][7];
int[][] sold = new int[3][7];
int[][] closing = new int[3][7];
int[][] lost = new int[3][7];
for (int d = 0; d < 7; d++) {
System.out.println("\n--- Day " + (d + 1) + " ---");
for (int p = 0; p < 3; p++) {
received[p][d] = getValidatedInt(scanner,
"Product " + (p + 1) + " delivery received (0-1000): ", 0, 1000);
demand[p][d] = getValidatedInt(scanner,
"Product " + (p + 1) + " customer demand (0-1000): ", 0, 1000);
int available = stock[p] + received[p][d];
int actualSold = (demand[p][d] < available) ? demand[p][d] : available;
int lostSales = demand[p][d] - actualSold;
int closeStock = available - actualSold;
sold[p][d] = actualSold;
lost[p][d] = lostSales;
closing[p][d] = closeStock;
stock[p] = closeStock;
}
}
int[] totalReceivedPerProd = new int[3];
int[] totalSoldPerProd = new int[3];
int[] totalLostPerProd = new int[3];
int[] revenuePerProd = new int[3];
int[] revenuePerDay = new int[7];
for (int p = 0; p < 3; p++) {
for (int d = 0; d < 7; d++) {
totalReceivedPerProd[p] += received[p][d];
totalSoldPerProd[p] += sold[p][d];
totalLostPerProd[p] += lost[p][d];
int rev = sold[p][d] * price[p];
revenuePerProd[p] += rev;
revenuePerDay[d] += rev;
}
}
int maxDayRev = revenuePerDay[0];
for (int d = 1; d < 7; d++) {
if (revenuePerDay[d] > maxDayRev) {
maxDayRev = revenuePerDay[d];
}
}
System.out.println("\n=== WEEKLY PRODUCT SUMMARY ===");
for (int p = 0; p < 3; p++) {
boolean verified = (openingStock[p] + totalReceivedPerProd[p] - totalSoldPerProd[p] == stock[p]);
String alert = (stock[p] <= reorder[p]) ? " [LOW STOCK ALERT]" : "";
System.out.println("Product " + (p + 1) + " | Sold: " + totalSoldPerProd[p] +
" | Lost: " + totalLostPerProd[p] + " | Revenue: PHP " + revenuePerProd[p] +
" | Final Stock: " + stock[p] + alert + " | Equation Verified: " + verified);
}
System.out.println("\n=== DAILY REVENUE SUMMARY ===");
for (int d = 0; d < 7; d++) {
System.out.println("Day " + (d + 1) + ": PHP " + revenuePerDay[d]);
}
System.out.print("Highest Daily Revenue (PHP " + maxDayRev + ") on Day(s): ");
for (int d = 0; d < 7; d++) {
if (revenuePerDay[d] == maxDayRev) {
System.out.print((d + 1) + " ");
}
}
System.out.println();
}
}
