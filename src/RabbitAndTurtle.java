class AnimalThread extends Thread {
    private int metr;
    private String animal;

    public AnimalThread(String name, int priority) {
        this.animal = name;
        this.metr = 0;
        setPriority(priority);
    }

    @Override
    public void run() {
        while (metr < 100) {
            metr++;
            System.out.println(animal + " прошел(а) " + metr + " метров");
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(animal + " Финишировал(а)");
    }


    public int getMetr() {
        return metr;
    }

    public String getAnimal() {
        return animal;
    }
}


public class RabbitAndTurtle {
    public static void main(String[] args) {
        System.out.println("Старт гонки");


        AnimalThread rabbit = new AnimalThread("Кролик", Thread.NORM_PRIORITY + 3);
        AnimalThread turtle = new AnimalThread("Черепаха", Thread.NORM_PRIORITY - 2);


        rabbit.start();
        turtle.start();


        while (rabbit.isAlive() && turtle.isAlive()) {
            try {
                Thread.sleep(100);

                int rabbitMeters = rabbit.getMetr();
                int turtleMeters = turtle.getMetr();

                System.out.println("Текущий счёт: Кролик=" + rabbitMeters +
                        "м, Черепаха=" + turtleMeters + "м ");


                if (rabbitMeters - turtleMeters >= 2) {

                    turtle.setPriority(Thread.MAX_PRIORITY);
                    rabbit.setPriority(Thread.MIN_PRIORITY);
                    System.out.println("Черепаха ускоряется");
                } else if (turtleMeters - rabbitMeters >= 2) {

                    rabbit.setPriority(Thread.MAX_PRIORITY);
                    turtle.setPriority(Thread.MIN_PRIORITY);
                    System.out.println("Кролик ускоряется");
                } else {

                    rabbit.setPriority(Thread.NORM_PRIORITY);
                    turtle.setPriority(Thread.NORM_PRIORITY);
                    System.out.println("Гонка равная");
                }

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        try {
            rabbit.join();
            turtle.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Гонка завершена");
    }
}