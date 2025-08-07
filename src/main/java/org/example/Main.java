import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int menu;
        do {
            menu = exibimenu(s);
            switch (menu) {
                case 1:
                    System.out.println("stranger things:uma mistura empolgate de suspense,nostalgia e misterio sobrenatural.");
                    break;
                case 2:
                    System.out.println("yu yu hakusho: melhor dos melhores animes.");
                    break;
                case 3:
                    System.out.println("o incrivel mundo de gumball: quer rir, assista!");
                    break;
                default:
                    System.out.println("opçao invalida. tente novamete.");
                    break;
            }
        } while (menu != 0);
        s.close();
    }
    public static int exibimenu(Scanner Scanner){
        System.out.println("\n===== estflix =====");
        System.out.println("1.Stranger things");
        System.out.println("2. yu yu hakusho");
        System.out.println("3. o incrivel mundo de gumball");
        System.out.println("0.sair do programa");
        System.out.println(" escolha buma opçao(1 a 3 ou 0 para finalizar):");
        return Scanner.nextInt();
    }

}
















