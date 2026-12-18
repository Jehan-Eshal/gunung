import java.util.Scanner;

public class arjuno {
    public static void EnglishMenu(String english){
        System.out.println("Welcome to Arjuno Mountain Information Center!");

        System.out.println("Here are the menu for our available services: ");
        System.out.println("---------------------------------------------");
        System.out.println("1. The detailed route to the mountain");
        System.out.println("2. Pricelist");
        System.out.println("3. Registration");
    }
    public static void EngPriceWNI(int engharga){
        System.out.println("Here is our pricelist");
        System.out.println("1. Parking: Rp5.000/motorcycle/day");
        System.out.println("2. Parking: Rp20.000/car/day");
        System.out.println("3. For overnight motorcycle parking: Rp10.000");
        System.out.println("4. For overnight car parking: Rp25.000");
        System.out.println("5. Ticket price for WNI : Rp25.000");
        System.out.println("6. Assurance: More detail in person");
        System.out.println("7. Camera rental: Rp150.000/unit");
    }
    public static void EngPriceWNA(int engharga2){
        System.out.println("Here is our pricelist");
        System.out.println("1. Parking: Rp5.000/motorcycle/day");
        System.out.println("2. Parking: Rp20.000/car/day");
        System.out.println("3. For overnight motorcycle parking: Rp10.000");
        System.out.println("4. For overnight car parking: Rp25.000");
        System.out.println("5. Ticket price for WNA : Rp200.000. GUIDE REQUIRED");
        System.out.println("6. Assurance: More detail in person");
        System.out.println("7. Camera rental: Rp300.000/unit");
    }
    public static void IndoMenu(String indonesia){
        System.out.println("Selamat datang di pusat informasi gunung Arjuno!");

        System.out.println("Berikut adalah beberapa layanan kami yang tersedia: ");
        System.out.println("---------------------------------------------------");
        System.out.println("1. Informasi detail terkait rute gunung Arjuno");
        System.out.println("2. List harga");
        System.out.println("3. Pendaftaran");
    }
    public static void IndoPriceWNI(int indoharga){
        System.out.println("Berikut ini list harga kami:");
        System.out.println("1. Parkir: Rp5.000/motor/hari");
        System.out.println("2. Parkir: Rp20.000/mobil/hari");
        System.out.println("3. Tarif motor jika menginap: Rp10.000");
        System.out.println("4. Tarif mobil jika menginap: Rp25.000");
        System.out.println("5. Harga tiket WNI : Rp25.000");
        System.out.println("6. Asuransi: Lebih detailnya di offline");
        System.out.println("7. Rental kamera: Rp150.000/unit");
    }
    public static void IndoPriceWNA(int indoharga2){
        System.out.println("Berikut ini list harga kami:");
        System.out.println("1. Parkir: Rp5.000/motor/hari");
        System.out.println("2. Parkir: Rp20.000/mobil/hari");
        System.out.println("3. Tarif motor jika menginap: Rp10.000");
        System.out.println("4. Tarif mobil jika menginap: Rp25.000");
        System.out.println("5. Harga tiket WNA : Rp200.000. WAJIB ADA GUIDE");
        System.out.println("6. Asuransi: Lebih detailnya di offline");
        System.out.println("7. Rental kamera: Rp300.000/unit");
    }
    public static void calculateTotalPrice(int harga){
        int[] WNIprices = {5000, 20000, 10000, 25000, 25000, 150000};
        int[] WNAprices = {5000, 20000, 10000, 25000, 200000, 300000};
    }
    static void indocetaktiket(String name, int age, String nation, int prices, int priceCount){
        System.out.println("Nama : " + name);
        System.out.println("Umur : " + age);
        System.out.println("Kewarganegaraan : " + nation);
        System.out.println("Harga : " + prices);
        System.out.println("Jumlah Tiket : " + priceCount);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String choice;
        
        String[][] campName = {{"Goa", "Bukit"}, {"Sumber", "Hutan", "Sabana"}};
        int[] WNIprices = {5000, 20000, 10000, 25000, 25000, 150000};
        int[] WNAprices = {5000, 20000, 10000, 25000, 200000, 300000};

        System.out.println("\nPick a language (Numbers): ");
        System.out.println("1. English");
        System.out.println("2. Indonesia");
        String language = sc.nextLine();
        if (language.equals("1")){
        do {
                EnglishMenu(language);
                System.out.println("Enter the menu number you want: ");
                int EngMenuNumber =  sc.nextInt();
                    if (EngMenuNumber == 1){
                        for (int i = 0; i < campName.length; i++){
                            System.out.print("\nCamp " + (i+1) + " :\n");
                            
                                for (int j = 0; j < campName[i].length; j++){
                                    System.out.print(campName[i][j] + ", ");
                                }
                        }
                    }
                    if (EngMenuNumber == 2){
                        System.out.println("Firstly, are you Indonesian? (y/n)");
                        String country = sc.nextLine();
                        country = sc.nextLine();
                        if (country.equalsIgnoreCase("y")){
                            EngPriceWNI(EngMenuNumber);
                        } else {
                            EngPriceWNA(EngMenuNumber);
                        }
                    }
                    if (EngMenuNumber == 3) {
                        String addPerson = "";
                        int addedPerson = 0;
                        int prices = 0;
                        do {
                        
                        System.out.println("Welcome to registration! Please fill out the form below: ");
                        System.out.println("Name: ");
                        String name = sc.nextLine();
                        name = sc.nextLine();
                        System.out.println("Age : ");
                        int age = sc.nextInt();
                        if (age < 18){
                            System.out.println("Age too small for this registration.");
                            continue;
                        }
                        System.out.println("Nationality: ");
                        String nation = sc.nextLine();
                        nation = sc.nextLine();
                        if (nation.equalsIgnoreCase("Indonesia")){
                            System.out.println("Do you plan to book a ticket?");
                            String booking = sc.nextLine();
                            if (booking.equalsIgnoreCase("yes")){
                                EngPriceWNI(EngMenuNumber);
                                    System.out.println("Enter ticket price: ");
                                    prices = sc.nextInt();
                                    System.out.println("How many ticket are you buying? ");
                                    int priceCount = sc.nextInt();
                                    int totalticket = prices * priceCount;
                                    System.out.println("Total tickets are: " + totalticket);
                                
                            }
                        } else {
                            nation.equalsIgnoreCase("Other");
                            System.out.println("Do you plan to book a ticket?");
                            String booking = sc.nextLine();
                            if (booking.equalsIgnoreCase("yes")){
                                EngPriceWNA(EngMenuNumber);
                                    System.out.println("Enter ticket price: ");
                                    prices = sc.nextInt();
                                    System.out.println("How many ticket are you buying? : ");
                                    int priceCount = sc.nextInt();
                                    int totalticket = prices * priceCount;
                                    System.out.println("Total tickets are: " + totalticket);
                            }
                        }
                        for (int i = 0; i < addedPerson; i++)
                        System.out.println("Registration completed! Thank you");
                        System.out.println("Add another registration? (y/n): ");
                        addPerson = sc.nextLine();
                        addPerson = sc.nextLine();
                        addedPerson++;
                        } while (addPerson.equalsIgnoreCase("y"));
                        System.out.println("Total registration: " + addedPerson);
                        sc.nextLine();
                    }
                    System.out.println("\nWould you like to go back to menu? (y/n)");
                choice = sc.nextLine();
                choice = sc.nextLine();
                if (choice.equalsIgnoreCase("n")){
                    System.out.println("Thank you! Please come again <3");
                    break;
                }
            } while (choice.equalsIgnoreCase("y"));
            }

    if (language.equals("2")){
        do {
            IndoMenu(language);
            System.out.println("Tuliskan nomor menu yang dituju: ");
            int IndoMenuNumber = sc.nextInt();
            sc.nextLine();
            if (IndoMenuNumber == 1){
                        for (int i = 0; i < campName.length; i++){
                            System.out.print("\nPos " + (i+1) + " :\n");
                                for (int j = 0; j < campName[i].length; j++){
                                    System.out.print(campName[i][j] + ", ");
                                }
                        }
                    }
                    if (IndoMenuNumber == 2){
                        System.out.println("Pertama tama, apakah kamu orang indo? (y/n)");
                        String country = sc.nextLine();
                        country = sc.nextLine();
                        if (country.equalsIgnoreCase("y")){
                            IndoPriceWNI(IndoMenuNumber);
                        } else {
                            IndoPriceWNA(IndoMenuNumber);
                        }
                    }
                    if (IndoMenuNumber == 3) {
                        String addPerson = "";
                        int addedPerson = 0;
                        int prices = 0;
                        do {
                        System.out.println("Selamat datang di pendaftaran! Tolong isi form di bawah: ");
                        System.out.println("Nama: ");
                        String name = sc.nextLine();
                        name = sc.nextLine();
                        System.out.println("Umur : ");
                        int age = sc.nextInt();
                        if (age < 18){
                            System.out.println("Umur terlalu kecil untuk pendaftaran.");
                            continue;
                        }
                        System.out.println("Kewarganegaraan: ");
                        String nation = sc.nextLine();
                        nation = sc.nextLine();
                        if (nation.equalsIgnoreCase("Indonesia")){
                            System.out.println("Apakah kamu ingin memesan tiket?");
                            String booking = sc.nextLine();
                            if (booking.equalsIgnoreCase("ya")){
                                IndoPriceWNI(IndoMenuNumber);;
                                    System.out.println("Tulis harga tiket: ");
                                    prices = sc.nextInt();
                                    System.out.println("Berapa banyak tiket yang ingin kamu beli? : ");
                                    int priceCount = sc.nextInt();
                                    int totalticket = prices * priceCount;
                                    System.out.println("Total harga tiketnya adalah: " + totalticket);
                                    
                            }
                        } else {
                            nation.equalsIgnoreCase("Other");
                            System.out.println("Apakah kamu ingin memesan tiket?");
                            String booking = sc.nextLine();
                            if (booking.equalsIgnoreCase("ya")){
                                IndoPriceWNA(IndoMenuNumber);
                                    System.out.println("Tulis harga tiket: ");
                                    prices = sc.nextInt();
                                    System.out.println("Berapa banyak tiket yang ingin kamu beli? : ");
                                    int priceCount = sc.nextInt();
                                    int totalticket = prices * priceCount;
                                    System.out.println("Total harga tiketnya adalah: " + totalticket);
                            }
                        }
                        for (int i = 0; i < addedPerson; i++)
                        System.out.println("Pendaftaran berhasil! Terima kasih");
                        System.out.println("Tambah pendaftaran? (y/n): ");
                        addPerson = sc.nextLine();
                        addPerson = sc.nextLine();
                        addedPerson++;
                        } while (addPerson.equalsIgnoreCase("y"));
                        System.out.println("Total registrasi: " + addedPerson);
                    }
                System.out.println("\nBalik ke menu? (y/n)");
                choice = sc.nextLine();
                if (choice.equalsIgnoreCase("n")){
                    System.out.println("Terimakasih! datang kembali <3");
                    break;
                }
            } while (choice.equalsIgnoreCase("y"));
        }
    }
}