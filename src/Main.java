import enums.CarType;
import models.Car;
import services.CarService;
import servicesimpl.CarServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner scanner = new Scanner(System.in);
    CarService carService = new CarServiceImpl();
    boolean isTrue = true;
    while (isTrue) {
        System.out.println("""
                1.create car
                2.get all cars
                3.get car by id
                4. update car
                5. delete car              
                """);
        System.out.println("choose command");
        int choise = new Scanner(System.in).nextInt();
        switch (choise) {
            case 1: {
                Car car = new Car();
                System.out.println("write id");
                car.setId(scanner.nextLong());
                scanner.nextLine();
                System.out.println("write model:");
                car.setModels(scanner.nextLine());
                System.out.println("write name:");
                car.setName(scanner.nextLine());
                System.out.println("write price:");
                double price = 0;
                while (price == 0) {
                    try {
                        price = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("tuura emes price");
                    }
                }
                car.setPrice(price);
                System.out.println("write issueDate:");
                LocalDate issuedDate = null;

                while (issuedDate == null) {
                    String input = scanner.nextLine();

                    try {
                        issuedDate = LocalDate.parse(input);
                    } catch (DateTimeParseException e) {
                        System.out.println("tuura emes data");

                    }
                }
                car.setIssuedDate(issuedDate);
                System.out.println("write CarType:");
                int carTip = scanner.nextInt();
                scanner.nextLine();
                if (carTip == 1) {
                    car.setCarType(CarType.SEDAN);
                } else if (carTip == 2) {
                    car.setCarType(CarType.CABRIOLET);
                } else if (carTip == 3) {
                    car.setCarType(CarType.CROSSOVER);
                } else if (carTip == 4) {
                    car.setCarType(CarType.NATCHBACK);
                } else {
                    throw new IllegalArgumentException("tuura emes type");
                }
                carService.createCar(car);
                break;


            }
            case 2: {
                System.out.println(Arrays.toString(carService.getAllCars()));
                break;


            }
            case 3: {
                System.out.println("izdegen id");
                long id = scanner.nextLong();
                try {
                    Car car = carService.getCarById(id);
                    System.out.println(car);

                } catch (RuntimeException e) {
                    System.out.println("error:" + e.getMessage());
                    break;
                }
            }
            case 4: {
                System.out.println("enter id to update");
                long id = scanner.nextLong();
                scanner.nextLine();
                Car newCar = new Car();
                System.out.println("Enter new model");
                newCar.setModels(scanner.nextLine());
                System.out.println("Enter new name");
                newCar.setName(scanner.nextLine());
                System.out.println("enter new price");
                newCar.setPrice(scanner.nextDouble());
                System.out.println("enter new issuedDate");
                newCar.setIssuedDate(LocalDate.parse(scanner.nextLine()));
                System.out.println("enter new carType");
                int carTip = scanner.nextInt();
                scanner.nextLine();
                if (carTip == 1) {
                    newCar.setCarType(CarType.SEDAN);
                } else if (carTip == 2) {
                    newCar.setCarType(CarType.CABRIOLET);
                } else if (carTip == 3) {
                    newCar.setCarType(CarType.CROSSOVER);
                } else if (carTip == 4) {
                    newCar.setCarType(CarType.NATCHBACK);
                } else {
                    throw new IllegalArgumentException("tuura emes type");
                }
                carService.createCar(newCar);
                try {
                    carService.updateCar(id, newCar);
                } catch (RuntimeException e) {
                    System.out.println("kata: " + e.getMessage());
                    break;
                }
                break;
            }
            case 5: {
                System.out.println("enter id to delete:");
                long id = scanner.nextLong();
                scanner.nextLine();

                try {
                    carService.deleteCarById(id);
                } catch (RuntimeException e) {
                    System.out.println("Error: " + e.getMessage());
                    break;
                }
                break;
            }
             case 6:{
              isTrue = false;
               break;
    }}}}