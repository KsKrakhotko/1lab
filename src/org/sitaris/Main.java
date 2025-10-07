package org.sitaris;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String [] args)
    {
        Scanner scanner=new Scanner(System.in);
        System.out.println("=== Туристическое агентство (меню) ===");

        System.out.print("Введите имя: ");
        String name=scanner.nextLine();
        System.out.print("Введите фамилию: ");
        String surname=scanner.nextLine();
        int age = readInt(scanner, "Введите возраст: ");
        double budget = readDouble(scanner, "Введите ваш бюджет (в у.е.): ");
        RegularTourist tourist = new RegularTourist(surname, name, age, budget);

        List<TourPackage> catalog = buildCatalog();

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println(" 1) Показать все туры");
            System.out.println(" 2) Показать туры в рамках бюджета");
            System.out.println(" 3) Забронировать тур");
            System.out.println(" 4) Установить любимый тур");
            System.out.println(" 5) Показать любимый тур");
            System.out.println(" 6) Показать статус номеров по туру");
            System.out.println(" 0) Выход");

            int cmd = readInt(scanner, "Ваш выбор: ");
            if (cmd == 0) {
                System.out.println("До свидания!\n");
                break;
            }
            switch (cmd) {
                case 1: {
                    listTours(catalog);
                    break;
                }
                case 2: {
                    double limit = readDouble(scanner, "Введите максимальный бюджет: ");
                    List<TourPackage> affordable = filterByBudget(catalog, limit);
                    if (affordable.isEmpty()) {
                        System.out.println("Подходящих туров не найдено.");
                    } else {
                        System.out.println("Туры в рамках бюджета " + limit + ":");
                        listTours(affordable);
                    }
                    break;
                }
                case 3: {
                    if (catalog.isEmpty()) { System.out.println("Каталог пуст."); break; }
                    listTours(catalog);
                    int idx = chooseIndex(scanner, catalog.size(), "Введите номер тура для бронирования: ");
                    TourPackage selected = catalog.get(idx);
                    try {
                        tourist.bookTrip(selected);
                        System.out.println("Тур успешно забронирован: " + selected.getName());
                        System.out.println("Остаток бюджета: " + tourist.getPersonalBudget());
                    } catch (BookingException e) {
                        System.out.println("Ошибка бронирования: " + e.getMessage());
                    }
                    break;
                }
                case 4: {
                    if (catalog.isEmpty()) { System.out.println("Каталог пуст."); break; }
                    listTours(catalog);
                    int idx = chooseIndex(scanner, catalog.size(), "Введите номер тура, чтобы добавить в любимые: ");
                    TourPackage selected = catalog.get(idx);
                    tourist.setFavoriteTour(selected);
                    System.out.println("Любимый тур установлен: " + selected.getName());
                    break;
                }
                case 5: {
                    if (tourist.getFavoriteTour() == null) {
                        System.out.println("Любимый тур ещё не выбран.");
                    } else {
                        TourPackage fav = tourist.getFavoriteTour();
                        System.out.println("Ваш любимый тур:");
                        System.out.println(formatTourLine(1, fav));
                    }
                    break;
                }
                case 6: {
                    if (catalog.isEmpty()) { System.out.println("Каталог пуст."); break; }
                    listTours(catalog);
                    int idx = chooseIndex(scanner, catalog.size(), "Для какого тура показать статус номеров? Введите номер: ");
                    TourPackage selected = catalog.get(idx);
                    Hotel hotel = selected.getHotel();
                    int total = hotel.getRooms().length;
                    int bookedCount = 0;
                    for (Room r : hotel.getRooms()) if (r.isBooked()) bookedCount++;
                    System.out.println("Отель: " + hotel.getName() + ", номеров: " + total + ", занято: " + bookedCount + ", свободно: " + (total - bookedCount));
                    break;
                }
                default: {
                    System.out.println("Неизвестная команда. Повторите ввод.");
                }
            }
        }
    }

    private static void listTours(List<TourPackage> tours) {
        System.out.println("Всего туров: " + tours.size());
        for (int i = 0; i < tours.size(); i++) {
            System.out.println(formatTourLine(i + 1, tours.get(i)));
        }
    }

    private static int chooseIndex(Scanner scanner, int size, String prompt) {
        while (true) {
            int num = readInt(scanner, prompt);
            if (num >= 1 && num <= size) return num - 1;
            System.out.println("Некорректный номер. Введите значение от 1 до " + size + ".");
        }
    }

    private static List<TourPackage> filterByBudget(List<TourPackage> catalog, double limit) {
        List<TourPackage> res = new ArrayList<>();
        for (TourPackage t : catalog) if (t.calculateCost() <= limit) res.add(t);
        return res;
    }

    private static List<TourPackage> buildCatalog() {
        List<TourPackage> catalog = new ArrayList<>();

        Transport plane1 = new Plane(180, 850, 320.0, "AirExample");
        Transport plane2 = new Plane(160, 820, 280.0, "SkyWings");
        Transport plane3 = new Plane(200, 900, 360.0, "EuroFly");
        Transport plane4 = new Plane(150, 780, 250.0, "BalticAir");
        Transport bus1 = new Bus(50, 95, 60.0, "Volvo", 101);
        Transport bus2 = new Bus(45, 90, 45.0, "MAN", 202);
        Transport bus3 = new Bus(55, 100, 70.0, "Scania", 303);

        Destination rome = new Destination("Италия", "Тёплый");
        Destination prague = new Destination("Чехия", "Умеренный");
        Destination antalya = new Destination("Турция", "Жаркий");
        Destination helsinki = new Destination("Финляндия", "Холодный");
        Destination paris = new Destination("Франция", "Тёплый");
        Destination berlin = new Destination("Германия", "Умеренный");
        Destination barcelona = new Destination("Испания", "Тёплый");
        Destination dubai = new Destination("ОАЭ", "Жаркий");
        Destination cairo = new Destination("Египет", "Жаркий");
        Destination vienna = new Destination("Австрия", "Умеренный");

        Hotel luxRome = new LuxuryHotel("Grand Roma", 5, true, true);
        Hotel midPrague = new Hotel("Prague Comfort", 4);
        Hotel beachAntalya = new LuxuryHotel("Sun&Sea", 5, true, true);
        Hotel budgetHelsinki = new Hotel("Nordic Stay", 3);
        Hotel parisPalace = new LuxuryHotel("Paris Palace", 5, true, true);
        Hotel berlinInn = new Hotel("Berlin Inn", 4);
        Hotel barcaBeach = new LuxuryHotel("Barca Beach", 5, true, true);
        Hotel dubaiMarina = new LuxuryHotel("Dubai Marina", 5, true, true);
        Hotel cairoNile = new Hotel("Cairo Nile", 4);
        Hotel viennaClassic = new Hotel("Vienna Classic", 4);

        TourPackage t1 = new TourPackage("Рим на выходные", plane1, rome, luxRome);
        t1.setPrice(420.0);
        TourPackage t2 = new TourPackage("Пражские улочки", bus1, prague, midPrague);
        t2.setPrice(180.0);
        TourPackage t3 = new TourPackage("Пляжи Антальи", plane2, antalya, beachAntalya);
        t3.setPrice(350.0);
        TourPackage t4 = new TourPackage("Северный weekend", bus2, helsinki, budgetHelsinki);
        t4.setPrice(120.0);
        TourPackage t5 = new TourPackage("Париж романтик", plane3, paris, parisPalace);
        t5.setPrice(500.0);
        TourPackage t6 = new TourPackage("Берлин исторический", bus3, berlin, berlinInn);
        t6.setPrice(200.0);
        TourPackage t7 = new TourPackage("Барселона гастро-тур", plane4, barcelona, barcaBeach);
        t7.setPrice(380.0);
        TourPackage t8 = new TourPackage("Дубай люкс", plane3, dubai, dubaiMarina);
        t8.setPrice(650.0);
        TourPackage t9 = new TourPackage("Каир и пирамиды", plane4, cairo, cairoNile);
        t9.setPrice(300.0);
        TourPackage t10 = new TourPackage("Вена классик", bus1, vienna, viennaClassic);
        t10.setPrice(190.0);

        catalog.add(t1);
        catalog.add(t2);
        catalog.add(t3);
        catalog.add(t4);
        catalog.add(t5);
        catalog.add(t6);
        catalog.add(t7);
        catalog.add(t8);
        catalog.add(t9);
        catalog.add(t10);
        return catalog;
    }

    private static String getTransportType(Transport transport) {
        if (transport instanceof Plane) return "Самолёт";
        if (transport instanceof Bus) return "Автобус";
        return "Транспорт";
    }

    private static String formatTourLine(int index, TourPackage t) {
        String line = index + ") " + t.getName()
                + " | Направление: " + t.getDestination().getCountry()
                + " | Отель: " + t.getHotel().getName() + " (" + t.getHotel().getStars() + "*)"
                + " | Вид транспорта: " + getTransportType(t.getTransport())
                + " | Стоимость: " + t.calculateCost();
        return line;
    }

    private static int readInt(Scanner scanner, String prompt) {
        if (prompt != null) System.out.print(prompt);
        while (true) {
            String s = scanner.nextLine();
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите целое число: ");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        if (prompt != null) System.out.print(prompt);
        while (true) {
            String s = scanner.nextLine();
            try {
                return Double.parseDouble(s.trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите число (дробная часть через точку): ");
            }
        }
    }
}
