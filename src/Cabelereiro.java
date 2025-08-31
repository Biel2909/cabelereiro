import java.util.ArrayList;
import java.util.Scanner;
public class Cabelereiro {
    public static void main(String[] args) throws Exception {
        int escolha;
        Scanner scanner = new Scanner(System.in);
        user user1 = new user();
      
        System.out.println("============ Bem Vindo ==============");
        System.out.println("=====================================");

        
        do{
            System.out.println("Digite 1 para fazer o seu cadastro");
            System.out.println("Digite 2 para ver a tabela de preço");
            System.out.println("Digite 3 para a escolha do Corte");
            System.out.println("Digite 4 para a escolha da Barba");
            System.out.println("Digite 5 para conferir valor");
            System.out.println("Digite 6 para definir o Horario");
            System.out.println("Digite 0 par sair");

            escolha = scanner.nextInt();
            switch (escolha) {
                case 1:
                    System.out.println("faça o seu cadastro");
                    user1.cadastro();
                    break;
                case 2:
                     System.out.println("=====================================");
                    System.out.println("Tabela de preços");
                    ArrayList<Corte> cortes = new ArrayList<>();
                    cortes.add(new Corte("Degradê", 25.0));
                    cortes.add(new Corte("Máquina", 15.0));
                    cortes.add(new Corte("Low fade", 35.0));
                    cortes.add(new Corte("Mid Fade", 30.0));
                    cortes.add(new Corte("Mullet", 40.0));
                    cortes.add(new Corte("Pézinho", 10.0));
                    cortes.add(new Corte("Taper fade", 28.0));


                    for (int i = 0; i < cortes.size(); i++) {
                        System.out.println(cortes.get(i));

                    }
                    System.out.println("=====================================");
                    ArrayList<Barba>barba = new ArrayList<>();
                    barba.add(new Barba("Bigode", 02));
                    barba.add(new Barba("Cavanhaque", 5));
                    barba.add(new Barba("Degradê", 10));
                    barba.add(new Barba("Barba completa", 15));
                    for( int i = 0; i<barba.size(); i++){
                        System.out.println(barba.get(i));

                    }
                    System.out.println("=====================================");

                    break;
                case 3:
                    user1.Corte();
                    break;
                case 4:
                    user1.barba();
                    break;    
                case 5:
                    user1.valorFinal();
                    break;     
                case 6:
                    user1.horario();          
                    break;
                case 0:
                    System.out.println("Obrigado volte sempre");
                    user1.confirmado();
                    break;
            
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        }while (escolha != 0); {
            
        }
        
        scanner.close();
    }
}
