import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Car {
    int id;
    String make;
    String model;
    int year;
    double rentalPricePerDay;
    boolean isAvailable;
    int rentDays;
    int dueDate;
    Car(int id, String make, String model, int year, double rentalPricePerDay) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.rentalPricePerDay = rentalPricePerDay;
        this.isAvailable = true;
        this.rentDays = 0;
        this.dueDate = 0;
    }

    void display() {
        System.out.println("Car ID: " + id);
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Rental Price per Day: ₹" + rentalPricePerDay + " INR");
        System.out.println("Availability: " + (isAvailable ? "Available" : "Rented"));
    }
}

public class CarRental {
    static final List<String> validBrands = List.of("Toyota", "Honda", "Ford", "BMW", "Mercedes", "Audi", "Tesla", "Hyundai", "Kia", "Chevrolet", "Tata");
    static final List<String> validModels = List.of("Camry", "Civic", "Mustang", "Model S", "Model 3", "Corolla", "Elantra", "Sonata", "Accord", "A4", "C-Class", "X5", "Explorer", "Altroz");

    static boolean isValidBrand(String brand) {
        return validBrands.contains(brand);
    }

    static boolean isValidModel(String model) {
        return validModels.contains(model);
    }

    static boolean isValidCarID(int carId, int numCars) {
        return carId > 0 && carId <= numCars;
    }

    static void rentCar(Car car, Scanner scanner) {
        if (car.isAvailable) {
            System.out.println("Renting Car ID " + car.id + " - " + car.make + " " + car.model);
            System.out.print("Enter the number of days you want to rent the car: ");
            int days = scanner.nextInt();
            if (days <= 0) {
                System.out.println("Invalid number of days. Please enter a positive number.");
                return;
            }

            car.rentDays = days;
            car.dueDate = days;
            car.isAvailable = false;

            double totalCost = days * car.rentalPricePerDay;
            System.out.println("Total cost for renting this car for " + days + " days is ₹" + totalCost + " INR");
        } else {
            System.out.println("Car ID " + car.id + " is already rented.");
        }
    }

    static void returnCar(Car car, Scanner scanner) {
        if (!car.isAvailable) {
            System.out.println("Returning Car ID " + car.id + " - " + car.make + " " + car.model);
            System.out.print("Enter the number of days the car was actually rented: ");
            int returnDays = scanner.nextInt();
            if (returnDays <= 0) {
                System.out.println("Invalid number of days. Please enter a positive number.");
                return;
            }

            double rentalCost = car.rentDays * car.rentalPricePerDay;
            double lateFine = returnDays > car.dueDate
                    ? (returnDays - car.dueDate) * car.rentalPricePerDay * 0.5
                    : 0;
            double totalCost = rentalCost + lateFine;

            // Invoice
            System.out.println("\n----- Invoice -----");
            System.out.println("Car ID: " + car.id);
            System.out.println("Make: " + car.make);
            System.out.println("Model: " + car.model);
            System.out.println("Rental days: " + car.rentDays);
            System.out.println("Due days: " + car.dueDate);
            System.out.println("Return days: " + returnDays);
            System.out.println("Rental cost: ₹" + rentalCost + " INR");
            if (lateFine > 0) {
                System.out.println("Late fine: ₹" + lateFine + " INR");
            }
            System.out.println("Total cost: ₹" + totalCost + " INR");
            System.out.println("--------------------");

            car.isAvailable = true;
        } else {
            System.out.println("Car ID " + car.id + " is already available.");
        }
    }

    static void removeCar(List<Car> cars, int carId) {
        if (isValidCarID(carId, cars.size())) {
            Car car = cars.get(carId - 1);
            if (car.isAvailable) {
                cars.remove(carId - 1);
                // Reassign IDs
                for (int i = 0; i < cars.size(); i++) {
                    cars.get(i).id = i + 1;
                }
                System.out.println("Car ID " + carId + " has been removed successfully.");
            } else {
                System.out.println("Car ID " + carId + " is currently rented and cannot be removed.");
            }
        } else {
            System.out.println("Invalid Car ID.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Car> cars = new ArrayList<>();

        cars.add(new Car(1, "Toyota", "Camry", 2020, 4000));
        cars.add(new Car(2, "Honda", "Civic", 2019, 3500));
        cars.add(new Car(3, "Ford", "Mustang", 2021, 5000));

        int choice;

        do {
            System.out.println("\nCar Rental System Menu");
            System.out.println("1. Display Available Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. Add New Car");
            System.out.println("5. Remove a Car");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            int carId;

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Cars:");
                    for (Car car : cars) {
                        if (car.isAvailable) {
                            car.display();
                            System.out.println("--------------------");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter the Car ID to rent: ");
                    carId = scanner.nextInt();
                    if (isValidCarID(carId, cars.size())) {
                        rentCar(cars.get(carId - 1), scanner);
                    } else {
                        System.out.println("Invalid Car ID.");
                    }
                    break;

                case 3:
                    System.out.print("Enter the Car ID to return: ");
                    carId = scanner.nextInt();
                    if (isValidCarID(carId, cars.size())) {
                        returnCar(cars.get(carId - 1), scanner);
                    } else {
                        System.out.println("Invalid Car ID.");
                    }
                    break;

                case 4:
                    scanner.nextLine(); // consume newline
                    System.out.print("Enter car make: ");
                    String make = scanner.nextLine();
                    if (!isValidBrand(make)) {
                        System.out.println("Invalid car make.");
                        break;
                    }

                    System.out.print("Enter car model: ");
                    String model = scanner.nextLine();
                    if (!isValidModel(model)) {
                        System.out.println("Invalid car model.");
                        break;
                    }

                    System.out.print("Enter manufacturing year: ");
                    int year = scanner.nextInt();
                    if (year < 1886 || year > 2024) {
                        System.out.println("Invalid year.");
                        break;
                    }

                    System.out.print("Enter rental price per day (in INR): ");
                    double price = scanner.nextDouble();
                    if (price <= 0) {
                        System.out.println("Invalid price.");
                        break;
                    }

                    cars.add(new Car(cars.size() + 1, make, model, year, price));
                    System.out.println("New car added successfully!");
                    break;

                case 5:
                    System.out.print("Enter the Car ID to remove: ");
                    carId = scanner.nextInt();
                    removeCar(cars, carId);
                    break;

                case 6:
                    System.out.println("Exiting the system...");
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }

        } while (choice != 6);

        scanner.close();
    }
}

