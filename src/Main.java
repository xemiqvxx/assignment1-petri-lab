public class Main {
    static void main() {
        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe m1 = new Microbe("Diar", "Yeast", 90, 3.3);

        Microbe m2 = new Microbe("Riki", "Polar", 23, 1.5);

        Microbe m3 = new Microbe("Alex", "Yeast", 34, 2.3);

        Microbe m4 = new Microbe("Bob", "Polar", 15, 5.0);

        Microbe m5 = new Microbe("Ian", "Yeast", 43, 4.1);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        Microbe invalid = new Microbe("", "Yeast", 500, -3.0);

        System.out.println("Invalid input: " + invalid);
        dish.printReport();

        for(int i = 0; i < 8; i++){
            if(i<3){
                dish.feedAll(20);
            }

            dish.tick();
            dish.printReport();
        }

        int removed = dish.removeDead();

        System.out.println("Removed microbes: " + removed);

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + dish.averageEnergy());
    }

}
