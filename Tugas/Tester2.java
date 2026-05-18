// Tester2.java
public class Tester2 {

    public static void main(String[] args) {

        WalkingZombie wz1 = new WalkingZombie(120, 1);
        WalkingZombie wz2 = new WalkingZombie(150, 3);

        JumpingZombie jz1 = new JumpingZombie(100, 1);
        JumpingZombie jz2 = new JumpingZombie(200, 3);

        Barrier b1 = new Barrier(120);

        Plant plant = new Plant();

        System.out.println("=== DATA AWAL ===");

        System.out.println(wz1.getZombieInfo());

        System.out.println(wz2.getZombieInfo());

        System.out.println(jz1.getZombieInfo());

        System.out.println(jz2.getZombieInfo());

        System.out.println(b1.getBarrierInfo());

        System.out.println("\n=== ZOMBIE MELAKUKAN HEAL ===");

        wz1.heal();
        wz2.heal();
        jz1.heal();
        jz2.heal();

        System.out.println(wz1.getZombieInfo());

        System.out.println(wz2.getZombieInfo());

        System.out.println(jz1.getZombieInfo());

        System.out.println(jz2.getZombieInfo());

        System.out.println("\n=== PLANT MENYERANG 3 KALI ===");

        for (int i = 0; i < 3; i++) {

            plant.doDestroy(wz1);

            plant.doDestroy(wz2);

            plant.doDestroy(jz1);

            plant.doDestroy(jz2);

            plant.doDestroy(b1);
        }

        System.out.println(wz1.getZombieInfo());

        System.out.println(wz2.getZombieInfo());

        System.out.println(jz1.getZombieInfo());

        System.out.println(jz2.getZombieInfo());

        System.out.println(b1.getBarrierInfo());
    }
}