package bikewale.com;


import java.util.Scanner;

public class Brand {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BikeWale bikewale = new BikeWale();
        Bajaj bajaj = new Bajaj();
        BMW bmw = new BMW();
        Ducati ducati = new Ducati();
        Harley_Davidson harley = new Harley_Davidson();
        Hero hero = new Hero();
        Honda honda = new Honda();
        Jawa jawa = new Jawa();
        Kawasaki kawasaki = new Kawasaki();
        KTM ktm = new KTM();
        OLA ola = new OLA();
        Royal_Enfield royal = new Royal_Enfield();
        Suzuki suzuki = new Suzuki();
        Triumph triumph = new Triumph();
        TVS tvs = new TVS();
        Yamaha yamaha = new Yamaha();
        
        Customer.setCustomerName(name);
        Customer.setMobileNumber(mobile);
        Customer.setEmail(email);
        Customer.setCity(city);
        Customer.setAddress(address);
        Customer.setPincode(pincode);
        Customer.setAadhaarNumber(aadhaar);
        
        Payment payment = new Payment();
        Invoice invoice = new Invoice();

        
        Customer.displayCustomerDetails();
        System.out.println("========== BikeWale ==========");
        

        // Display Brands
        for (int i = 0; i < bikewale.bikebrand.length; i++) {
            System.out.println(i + " : " + bikewale.bikebrand[i]);
        }

        System.out.print("\nSelect Brand Number : ");
        int brand = sc.nextInt();

        switch (brand) {

        // Bajaj
        case 0:

            System.out.println("\n====== BAJAJ BIKES ======");

            for (int i = 0; i < bajaj.bajajBikes.length; i++) {
                System.out.println(i + " : " + bajaj.bajajBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int bajajBike = sc.nextInt();

            if (bajajBike >= 0 && bajajBike < bajaj.bajajBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + bajaj.bajajBikes[bajajBike]);
                System.out.println("Ex-Showroom : ₹" + bajaj.bajajExShowroom[bajajBike]);
                System.out.println("On-Road Price : ₹" + bajaj.bajajOnRoad[bajajBike]);
                System.out.println("Colour : " + bajaj.bajajColors[bajajBike]);
                
            } else {
                System.out.println("Invalid Bike Number");
            }

            break;

        // BMW
        case 1:

            System.out.println("\n====== BMW BIKES ======");

            for (int i = 0; i < bmw.bmwBikes.length; i++) {
                System.out.println(i + " : " + bmw.bmwBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int bmwBike = sc.nextInt();

            if (bmwBike >= 0 && bmwBike < bmw.bmwBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + bmw.bmwBikes[bmwBike]);
                System.out.println("Ex-Showroom : ₹" + bmw.bmwExShowroom[bmwBike]);
                System.out.println("On-Road Price : ₹" + bmw.bmwOnRoad[bmwBike]);
                System.out.println("Colour : " + bmw.bmwColors[bmwBike]);
                
            } else {
                System.out.println("Invalid Bike Number");
            }

            break;
        case 2:

            System.out.println("\n====== DUCATI BIKES ======");

            for (int i = 0; i < ducati.ducatiBikes.length; i++) {
                System.out.println(i + " : " + ducati.ducatiBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int ducatiBike = sc.nextInt();

            if (ducatiBike >= 0 && ducatiBike < ducati.ducatiBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + ducati.ducatiBikes[ducatiBike]);
                System.out.println("Ex-Showroom : ₹" + ducati.ducatiExShowroom[ducatiBike]);
                System.out.println("On-Road Price : ₹" + ducati.ducatiOnRoad[ducatiBike]);
                System.out.println("Colour : " + ducati.ducatiColors[ducatiBike]);
            } else {

                System.out.println("Invalid Bike Number");

            }

            break;
        case 3:

            System.out.println("\n====== HARLEY-DAVIDSON BIKES ======");

            for (int i = 0; i < harley.harleyBikes.length; i++) {
                System.out.println(i + " : " + harley.harleyBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int harleyBike = sc.nextInt();

            if (harleyBike >= 0 && harleyBike < harley.harleyBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + harley.harleyBikes[harleyBike]);
                System.out.println("Ex-Showroom : ₹" + harley.harleyExShowroom[harleyBike]);
                System.out.println("On-Road Price : ₹" + harley.harleyOnRoad[harleyBike]);
                System.out.println("Colour : " + harley.harleyColors[harleyBike]);
            } else {

                System.out.println("Invalid Bike Number");

            }

            break;
        case 4:

            System.out.println("\n====== HERO BIKES ======");

            for (int i = 0; i < hero.heroBikes.length; i++) {
                System.out.println(i + " : " + hero.heroBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int heroBike = sc.nextInt();

            if (heroBike >= 0 && heroBike < hero.heroBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + hero.heroBikes[heroBike]);
                System.out.println("Ex-Showroom : ₹" + hero.heroExShowroom[heroBike]);
                System.out.println("On-Road Price : ₹" + hero.heroOnRoad[heroBike]);
                System.out.println("Colour : " +hero.heroColors[heroBike]);
            } else {

                System.out.println("Invalid Bike Number");

            }

            break;
        case 5:

            System.out.println("\n====== HONDA BIKES ======");

            for (int i = 0; i < honda.hondaBikes.length; i++) {
                System.out.println(i + " : " + honda.hondaBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int hondaBike = sc.nextInt();

            if (hondaBike >= 0 && hondaBike < honda.hondaBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + honda.hondaBikes[hondaBike]);
                System.out.println("Ex-Showroom : ₹" + honda.hondaExShowroom[hondaBike]);
                System.out.println("On-Road Price : ₹" + honda.hondaOnRoad[hondaBike]);
                System.out.println("Colour : " + honda.hondaColors[hondaBike]);

            } else {

                System.out.println("Invalid Bike Number");

            }

            break;
        case 6:

            System.out.println("\n====== JAWA BIKES ======");

            for (int i = 0; i < jawa.jawaBikes.length; i++) {
                System.out.println(i + " : " + jawa.jawaBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int jawaBike = sc.nextInt();

            if (jawaBike >= 0 && jawaBike < jawa.jawaBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + jawa.jawaBikes[jawaBike]);
                System.out.println("Ex-Showroom : ₹" + jawa.jawaExShowroom[jawaBike]);
                System.out.println("On-Road Price : ₹" + jawa.jawaOnRoad[jawaBike]);
               System.out.println("Colour : " + jawa.jawaColors[jawaBike]);

            } else {

                System.out.println("Invalid Bike Number");

            }

            break;
        case 7:

            System.out.println("\n====== KAWASAKI BIKES ======");

            for (int i = 0; i < kawasaki.kawasakiBikes.length; i++) {
                System.out.println(i + " : " + kawasaki.kawasakiBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int kawasakiBike = sc.nextInt();

            if (kawasakiBike >= 0 && kawasakiBike < kawasaki.kawasakiBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + kawasaki.kawasakiBikes[kawasakiBike]);
                System.out.println("Ex-Showroom : ₹" + kawasaki.kawasakiExShowroom[kawasakiBike]);
                System.out.println("On-Road Price : ₹" + kawasaki.kawasakiOnRoad[kawasakiBike]);
                System.out.println("Colour : " + kawasaki.kawasakiColors[kawasakiBike]);

            } else {

                System.out.println("Invalid Bike Number");

            }

            break;
        case 8:

            System.out.println("\n====== KTM BIKES ======");

            for (int i = 0; i < ktm.ktmBikes.length; i++) {
                System.out.println(i + " : " + ktm.ktmBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int ktmBike = sc.nextInt();

            if (ktmBike >= 0 && ktmBike < ktm.ktmBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + ktm.ktmBikes[ktmBike]);
                System.out.println("Ex-Showroom : ₹" + ktm.ktmExShowroom[ktmBike]);
                System.out.println("On-Road Price : ₹" + ktm.ktmOnRoad[ktmBike]);
                System.out.println("Colour : " + ktm.ktmColors[ktmBike]);

            } else {

                System.out.println("Invalid Bike Number");

            }

            break;
            
        case 9:

            System.out.println("\n====== OLA BIKES ======");

            for (int i = 0; i < ola.olaBikes.length; i++) {
                System.out.println(i + " : " + ola.olaBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int olaBike = sc.nextInt();

            if (olaBike >= 0 && olaBike < ola.olaBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + ola.olaBikes[olaBike]);
                System.out.println("Ex-Showroom : ₹" + ola.olaExShowroom[olaBike]);
                System.out.println("On-Road Price : ₹" + ola.olaOnRoad[olaBike]);
                System.out.println("Colour : " + ola.olaColors[olaBike]);
            } else {
                System.out.println("Invalid Bike Number");
            }

            break;
        case 10:

            System.out.println("\n====== ROYAL ENFIELD BIKES ======");

            for (int i = 0; i < royal.royalEnfieldBikes.length; i++) {
                System.out.println(i + " : " + royal.royalEnfieldBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int royalBike = sc.nextInt();

            if (royalBike >= 0 && royalBike < royal.royalEnfieldBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + royal.royalEnfieldBikes[royalBike]);
                System.out.println("Ex-Showroom : ₹" + royal.royalEnfieldExShowroom[royalBike]);
                System.out.println("On-Road Price : ₹" + royal.royalEnfieldOnRoad[royalBike]);
                System.out.println("Colour : " + royal.royalEnfieldColors[royalBike]);
            } else {
                System.out.println("Invalid Bike Number");
            }

            break;
        case 11:

            System.out.println("\n====== SUZUKI BIKES ======");

            for (int i = 0; i < suzuki.suzukiBikes.length; i++) {
                System.out.println(i + " : " + suzuki.suzukiBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int suzukiBike = sc.nextInt();

            if (suzukiBike >= 0 && suzukiBike < suzuki.suzukiBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + suzuki.suzukiBikes[suzukiBike]);
                System.out.println("Ex-Showroom : ₹" + suzuki.suzukiExShowroom[suzukiBike]);
                System.out.println("On-Road Price : ₹" + suzuki.suzukiOnRoad[suzukiBike]);
                System.out.println("Colour : " + suzuki.suzukiColors[suzukiBike]);
            } else {
                System.out.println("Invalid Bike Number");
            }

            break;
        case 12:

            System.out.println("\n====== TRIUMPH BIKES ======");

            for (int i = 0; i < triumph.triumphBikes.length; i++) {
                System.out.println(i + " : " + triumph.triumphBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int triumphBike = sc.nextInt();

            if (triumphBike >= 0 && triumphBike < triumph.triumphBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + triumph.triumphBikes[triumphBike]);
                System.out.println("Ex-Showroom : ₹" + triumph.triumphExShowroom[triumphBike]);
                System.out.println("On-Road Price : ₹" + triumph.triumphOnRoad[triumphBike]);
                System.out.println("Colour : " + triumph.triumphColors[triumphBike]);
            } else {
                System.out.println("Invalid Bike Number");
            }

            break;
        case 13:

            System.out.println("\n====== TVS BIKES ======");

            for (int i = 0; i < tvs.tvsBikes.length; i++) {
                System.out.println(i + " : " + tvs.tvsBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int tvsBike = sc.nextInt();

            if (tvsBike >= 0 && tvsBike < tvs.tvsBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + tvs.tvsBikes[tvsBike]);
                System.out.println("Ex-Showroom : ₹" + tvs.tvsExShowroom[tvsBike]);
                System.out.println("On-Road Price : ₹" + tvs.tvsOnRoad[tvsBike]);
                System.out.println("Colour : " + tvs.tvsColors[tvsBike]);
            } else {
                System.out.println("Invalid Bike Number");
            }

            break;
        case 14:

            System.out.println("\n====== YAMAHA BIKES ======");

            for (int i = 0; i < yamaha.yamahaBikes.length; i++) {
                System.out.println(i + " : " + yamaha.yamahaBikes[i]);
            }

            System.out.print("\nSelect Bike : ");
            int yamahaBike = sc.nextInt();

            if (yamahaBike >= 0 && yamahaBike < yamaha.yamahaBikes.length) {
            	System.out.println("===========Bike Details===========");
                System.out.println("\nBike Name : " + yamaha.yamahaBikes[yamahaBike]);
                System.out.println("Ex-Showroom : ₹" + yamaha.yamahaExShowroom[yamahaBike]);
                System.out.println("On-Road Price : ₹" + yamaha.yamahaOnRoad[yamahaBike]);
                System.out.println("Colour : " + yamaha.yamahaColors[yamahaBike]);
            } else {
                System.out.println("Invalid Bike Number");
            }

            break;
            
        default:
            System.out.println("Invalid Brand Number");
        }
        System.out.println("\nSelect Payment Method");
        System.out.println("1. Cash");
        System.out.println("2. Finance");
        System.out.println("3. EMI");

        System.out.print("Enter Choice : ");
        int choice = sc.nextInt();

        switch(choice) {

        case 1:
            payment.cashPayment(onRoadPrice);
            break;

        case 2:
            System.out.print("Enter Down Payment : ");
            double down = sc.nextDouble();

            System.out.print("Enter EMI Months : ");
            int months = sc.nextInt();

            payment.financePayment(onRoadPrice, down, months);
            break;

        case 3:
            System.out.print("Enter EMI Months : ");
            int emi = sc.nextInt();

            payment.emiPayment(onRoadPrice, emi);
            break;

        default:
            System.out.println("Invalid Payment Choice");
        }

        payment.displayPaymentDetails();
        
        invoice.printInvoice(
                Customer,
                payment,
                "Bajaj",
                bajaj.bajajBikes[bikeIndex],
                bajaj.bajajColors[bikeIndex],
                bajaj.bajajExShowroom[bikeIndex],
                bajaj.bajajOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Honda",
                honda.hondaBikes[bikeIndex],
                honda.hondaColors[bikeIndex],
                honda.hondaExShowroom[bikeIndex],
                honda.hondaOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "BMW",
                bmw.bmwBikes[bikeIndex],
                bmw.bmwColors[bikeIndex],
                bmw.bmwExShowroom[bikeIndex],
                bmw.bmwOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Ducati",
                ducati.ducatiBikes[bikeIndex],
                ducati.ducatiColors[bikeIndex],
                ducati.ducatiExShowroom[bikeIndex],
                ducati.ducatiOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Harley-Davidson",
                harley.harleyBikes[bikeIndex],
                harley.harleyColors[bikeIndex],
                harley.harleyExShowroom[bikeIndex],
                harley.harleyOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Hero",
                hero.heroBikes[bikeIndex],
                hero.heroColors[bikeIndex],
                hero.heroExShowroom[bikeIndex],
                hero.heroOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Honda",
                honda.hondaBikes[bikeIndex],
                honda.hondaColors[bikeIndex],
                honda.hondaExShowroom[bikeIndex],
                honda.hondaOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Jawa",
                jawa.jawaBikes[bikeIndex],
                jawa.jawaColors[bikeIndex],
                jawa.jawaExShowroom[bikeIndex],
                jawa.jawaOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Kawasaki",
                kawasaki.kawasakiBikes[bikeIndex],
                kawasaki.kawasakiColors[bikeIndex],
                kawasaki.kawasakiExShowroom[bikeIndex],
                kawasaki.kawasakiOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "KTM",
                ktm.ktmBikes[bikeIndex],
                ktm.ktmColors[bikeIndex],
                ktm.ktmExShowroom[bikeIndex],
                ktm.ktmOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "OLA",
                ola.olaBikes[bikeIndex],
                ola.olaColors[bikeIndex],
                ola.olaExShowroom[bikeIndex],
                ola.olaOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Royal Enfield",
                royal.royalEnfieldBikes[bikeIndex],
                royal.royalEnfieldColors[bikeIndex],
                royal.royalEnfieldExShowroom[bikeIndex],
                royal.royalEnfieldOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Suzuki",
                suzuki.suzukiBikes[bikeIndex],
                suzuki.suzukiColors[bikeIndex],
                suzuki.suzukiExShowroom[bikeIndex],
                suzuki.suzukiOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Triumph",
                triumph.triumphBikes[bikeIndex],
                triumph.triumphColors[bikeIndex],
                triumph.triumphExShowroom[bikeIndex],
                triumph.triumphOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "TVS",
                tvs.tvsBikes[bikeIndex],
                tvs.tvsColors[bikeIndex],
                tvs.tvsExShowroom[bikeIndex],
                tvs.tvsOnRoad[bikeIndex]
        );
        invoice.printInvoice(
                customer,
                payment,
                "Yamaha",
                yamaha.yamahaBikes[bikeIndex],
                yamaha.yamahaColors[bikeIndex],
                yamaha.yamahaExShowroom[bikeIndex],
                yamaha.yamahaOnRoad[bikeIndex]
        );
        sc.close();
    }
}