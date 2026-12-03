public class AssignmentTwo {
    public static void main(String[] args) {
        //================ PART 1 =================
        System.out.println("========== PART 1 DEMO ==========");
        Staff staffAlice = new Staff(101, "Alice", 33, "Ride Operator");
        Visitor v1 = new Visitor(1, "Tom", 16, "Sydney");
        Visitor v2 = new Visitor(2, "Bob", 22, "Melbourne");
        Visitor v3 = new Visitor(3, "Amy", 12, "Brisbane");

        System.out.println(staffAlice);
        System.out.println(v1);
        System.out.println(v2);
        System.out.println(v3);

        java.util.ArrayList<Visitor> visitorList = new java.util.ArrayList<>();
        visitorList.add(v1);
        visitorList.add(v2);
        visitorList.add(v3);

        System.out.println("\nBefore sorting visitors by age:");
        for (Visitor v : visitorList) {
            System.out.println(v);
        }
        java.util.Collections.sort(visitorList);
        System.out.println("\nAfter sorting visitors by age:");
        for (Visitor v : visitorList) {
            System.out.println(v);
        }

        //================ PART 2 =================
        System.out.println("\n========== PART 2 DEMO ==========");
        Staff techStaff = new Staff(201, "Bob", 28, "Technical Officer");
        Ride rollerCoaster = new Ride(1001, "RollerCoaster", 4);
        Show eveningShow = new Show(2001, "Evening Live Show", 10);
        Toilet publicToilet = new Toilet(5001);

        rollerCoaster.assignOperator(techStaff);
        rollerCoaster.removeOperator();
        eveningShow.assignOperator(techStaff);
        techStaff.performInspection(rollerCoaster);
        techStaff.performInspection(publicToilet);

        //================ PART 3 =================
        System.out.println("\n========== PART 3 DEMO ==========");
        Ride testRide = new Ride(9001, "TestRide", 2);
        Visitor zoe = new Visitor(11, "Zoe", 19, "GoldCoast");
        Visitor luke = new Visitor(12, "Luke", 21, "Perth");
        Visitor mia = new Visitor(13, "Mia", 14, "Adelaide");

        testRide.addVisitorToQueue(zoe);
        testRide.addVisitorToQueue(luke);
        testRide.addVisitorToQueue(mia);
        testRide.printWaitingQueue();
        testRide.getNextWaitingVisitor();
        System.out.println("\nAfter removing front visitor:");
        testRide.printWaitingQueue();

        //================ PART 4 =================
        System.out.println("\n========== PART 4 DEMO ==========");
        Ride ride4 = new Ride(4001, "Part4‑Test‑Ride", 2);
        Visitor va = new Visitor(101, "Zoe", 25, "Sydney");
        Visitor vb = new Visitor(102, "Zoe", 17, "Brisbane");
        Visitor vc = new Visitor(103, "Adam", 30, "Melbourne");

        ride4.addVisitorToHistory(va);
        ride4.addVisitorToHistory(vb);
        ride4.addVisitorToHistory(vc);
        System.out.println("History total size: " + ride4.getHistoryRecordSize());
        System.out.println("Contains va ? " + ride4.visitorExistsInHistory(va));
        ride4.printFullHistory();
        ride4.printHistoryOrderedByAge();
        ride4.printHistoryOrderedByNameThenCity();

        //================ PART 5 =================
        System.out.println("\n========== PART 5 DEMO ==========");
        Staff opSam = new Staff(501, "Sam", 30, "Attraction Operator");
        Ride bigDipper = new Ride(5001, "BigDipper", 3);
        Show nightShow = new Show(5002, "Night Show", 2);

        bigDipper.addVisitorToQueue(new Visitor(51, "Lily", 14, "Cairns"));
        bigDipper.addVisitorToQueue(new Visitor(52, "Jack", 18, "Darwin"));
        bigDipper.addVisitorToQueue(new Visitor(53, "Jess", 22, "Hobart"));
        bigDipper.runCycle();
        bigDipper.assignOperator(opSam);
        bigDipper.runCycle();
        bigDipper.printWaitingQueue();
        bigDipper.printFullHistory();
        System.out.println("Ride total cycles = " + bigDipper.getTotalCycleExecuted());
        bigDipper.runCycle();

        nightShow.assignOperator(opSam);
        nightShow.runCycle();
        System.out.println("Show total cycles = " + nightShow.getTotalCycleExecuted());

        bigDipper.startInspection();
        bigDipper.runCycle();
        bigDipper.finishInspection(true);

        //================ PART 6 =================
        System.out.println("\n========== PART 6 DEMO ==========");
        Park themePark = new Park();
        Staff parkOperator = new Staff(601, "Sue", 27, "Park staff");

        Ride dragonRide = new Ride(6001, "DragonRide", 2);
        Show fireWorkShow = new Show(6002, "FireWork Show", 5);
        dragonRide.assignOperator(parkOperator);
        fireWorkShow.assignOperator(parkOperator);

        Visitor nina = new Visitor(61, "Nina", 15, "Newcastle");
        Visitor oscar = new Visitor(62, "Oscar", 20, "Wollongong");

        dragonRide.addVisitorToQueue(nina);
        dragonRide.addVisitorToQueue(oscar);
        dragonRide.runCycle();
        fireWorkShow.addVisitorToQueue(nina);
        fireWorkShow.runCycle();

        themePark.registerAttraction(dragonRide);
        themePark.registerAttraction(fireWorkShow);
        themePark.getAttractionById(6001);
        themePark.getAttractionById(9999);
        themePark.printEachAttractionSeatReport();
        int distinctTotal = themePark.getDistinctVisitorCount();
        System.out.println("Park total distinct visitors = " + distinctTotal);

        //================ PART 7 =================
        System.out.println("\n========== PART 7 DEMO ==========");
        Park savePark = new Park();
        Staff saveStaff = new Staff(701, "Luna", 26, "Park Tech");
        Ride saveRide = new Ride(7001, "CoasterSave", 3);
        Show saveShow = new Show(7002, "EveningShowSave", 4);
        saveRide.assignOperator(saveStaff);
        saveShow.assignOperator(saveStaff);

        Visitor sv1 = new Visitor(71, "Zack", 20, "Perth");
        Visitor sv2 = new Visitor(72, "Mia", 18, "Hobart");
        saveRide.addVisitorToQueue(sv1);
        saveRide.addVisitorToQueue(sv2);
        saveRide.runCycle();

        savePark.registerAttraction(saveRide);
        savePark.registerAttraction(saveShow);
        savePark.saveParkToFile();

        Park loadedPark = new Park();
        loadedPark.loadParkFromFile();

        System.out.println("\n--- Verify loaded park attractions ---");
        Attraction loadedAtt = loadedPark.getAttractionById(7001);
        if (loadedAtt != null) {
            loadedAtt.printWaitingQueue();
            loadedAtt.printFullHistory();
        }

        //================ PART 8 =================
        System.out.println("\n========== PART 8 DEMO ==========");
        ParkCounter globalCounter = new ParkCounter();

        Staff tStaff = new Staff(801, "Tommy", 29, "Multi‑thread Operator");
        Ride tRide = new Ride(8001, "ThreadRide", 2);
        Show tShow = new Show(8002, "ThreadShow", 3);
        tRide.assignOperator(tStaff);
        tShow.assignOperator(tStaff);

        tRide.addVisitorToQueue(new Visitor(81, "Ada", 17, "Sydney"));
        tRide.addVisitorToQueue(new Visitor(82, "Ben", 19, "Melbourne"));
        tShow.addVisitorToQueue(new Visitor(83, "Claire", 21, "Brisbane"));

        java.util.concurrent.ExecutorService pool = java.util.concurrent.Executors.newFixedThreadPool(2);
        pool.submit(() -> tRide.runCycle(globalCounter));
        pool.submit(() -> tShow.runCycle(globalCounter));

        pool.shutdown();
        try {
            while (!pool.isTerminated()) {
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            System.out.println("[PART8] Thread interrupted: " + e.getMessage());
        }
        System.out.println("\n[PART8 FINAL] Park‑wide total served visitors = " + globalCounter.getTotal());
    }
}
