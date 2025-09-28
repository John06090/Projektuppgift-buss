import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner tb = new Scanner(System.in);

        int[] platser = new int[20];     
        String[] namn = new String[20];  
        double prisVuxen = 299.90;
        double prisBarn = 149.90;

        while (true) {
            System.out.println("\n===== Bokningsmeny =====");
            System.out.println("1. Lägg till passagerare");
            System.out.println("2. Visa antal lediga platser");
            System.out.println("3. Beräkna total vinst");
            System.out.println("4. Avsluta");
            System.out.println("5. Hitta bokning (sök på personnummer)");
            System.out.println("6. Ta bort bokning (sök på personnummer)");
            System.out.println("7. Visa alla platser");
            System.out.print("Välj ett alternativ (1-7): ");

            int val =0;
            try {
                val = Integer.parseInt(tb.nextLine()); 
            } catch (Exception e) {
                System.out.println("Fel: skriv in en siffra mellan 1-7.");
                continue; 
            }

            if (val == 1) {
                try {
                    System.out.print("Ange namn: ");
                    String namnInput = tb.nextLine();

                    System.out.print("Ange födelsedatum (ÅÅÅÅMMDD): ");
                    int födelsedatum = Integer.parseInt(tb.nextLine());

                    boolean bokad = false;
                    for (int i = 0; i < platser.length; i++) {
                        if (platser[i] == 0) { 
                            platser[i] = födelsedatum;
                            namn[i] = namnInput;
                            System.out.println("Bokning klar! Du fick plats " + (i + 1));
                            bokad = true;
                            break;
                        }
                    }
                    if (!bokad) {
                        System.out.println("Tyvärr, bussen är full.");
                    }
                } catch (Exception e) {
                    System.out.println("Fel: Ogiltig inmatning.");
                }

            } else if (val == 2) {
                int lediga = 0;
                for (int plats : platser) {
                    if (plats == 0) {
                        lediga++;
                    }
                }
                System.out.println("Antal lediga platser: " + lediga);

            } else if (val == 3) {
                double total = 0;
                for (int födelsedatum : platser) {
                    if (födelsedatum != 0) {
                        int år = födelsedatum / 10000;
                        int ålder = 2025 - år;
                        if (ålder < 18) {
                            total += prisBarn;
                        } else {
                            total += prisVuxen;
                        }
                    }
                }
                System.out.println("Total vinst: " + total + " kr");

            } else if (val == 4) {
                System.out.println("Avslutar programmet...");
                break;

            } else if (val == 5) {
                try {
                    System.out.print("Ange personnummer (ÅÅÅÅMMDD): ");
                    int sök = Integer.parseInt(tb.nextLine());
                    boolean hittad = false;
                    for (int i = 0; i < platser.length; i++) {
                        if (platser[i] == sök) {
                            System.out.println("Bokning hittad: " + namn[i] + " på plats " + (i + 1));
                            hittad = true;
                        }
                    }
                    if (!hittad) {
                        System.out.println("Ingen bokning med det numret.");
                    }
                } catch (Exception e) {
                    System.out.println("Fel: ogiltig inmatning.");
                }

            } else if (val == 6) {
                try {
                    System.out.print("Ange personnummer (ÅÅÅÅMMDD) att ta bort: ");
                    int sök = Integer.parseInt(tb.nextLine());
                    boolean borttagen = false;
                    for (int i = 0; i < platser.length; i++) {
                        if (platser[i] == sök) {
                            platser[i] = 0;
                            namn[i] = null;
                            System.out.println("Bokningen har tagits bort från plats " + (i + 1));
                            borttagen = true;
                        }
                    }
                    if (!borttagen) {
                        System.out.println("Ingen bokning hittad.");
                    }
                } catch (Exception e) {
                    System.out.println("Fel: ogiltig inmatning.");
                }

            } else if (val == 7) {
                for (int i = 0; i < platser.length; i++) {
                    if (platser[i] == 0) {
                        System.out.println("Plats " + (i + 1) + ": Ledig");
                    } else {
                        System.out.println("Plats " + (i + 1) + ": " + namn[i] + " (" + platser[i] + ")");
                    }
                }

            } else {
                System.out.println("Fel: välj ett nummer mellan 1-7.");
            }
        }

        tb.close();
    }
}
