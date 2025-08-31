import java.util.Scanner;
public class user {
   
    private String nome; 
    private String cpf; 
    private String senha;
    private int corte;
    private double valorC;
    private int barba;
    private double valorB;
    private double valorT;
    private String dia;
    private String mes;
    private String horario;

    Scanner scanner = new Scanner(System.in);

    public void cadastro(){
        System.out.println("=====================================");
        System.out.println("informe seu nome");
        nome = scanner.next();
        System.out.println("informe seu CPF");
        cpf = scanner.next();
        System.out.println("informe sua senha");
        senha = scanner.next();
        System.out.println("Cadastro realizado com sucesso " +nome+"!!!");
        System.out.println("=====================================");

    }
    public void Corte(){
        if (nome != null) {
           System.out.println("=====================================");
           System.out.println("Faça a escolha do seu corte");
           System.out.println("1 - Degradê");
           System.out.println("2 - Low fade");
           System.out.println("3 - Mid Fade");
           System.out.println("4 - Mullet");
           System.out.println("5 - Pézinho");
           System.out.println("6 - Taper fade");
           System.out.println("=====================================");
        
           corte = scanner.nextInt();
           switch (corte) {
            case 1:
                System.out.println("Degradê");
                valorC = 25.00;
                break;
            case 2:
                System.out.println("Low fade");
                valorC = 35.00;   
                break;
            case 3:
                System.out.println("Mid Fade");
                valorC = 30.00;    
                break;      
            case 4:
                System.out.println("Mullet");   
                valorC = 40.00;    
                break;
            case 5:
                System.out.println("Pézinho");
                valorC = 10.00;
                break;
            case 6:
                System.out.println("Taper fade");
                valorC = 28.00;    
                break;
           
            default:
                break;


           }
           System.out.println(valorC);
           System.out.println("=====================================");
           
        }
        else{
            System.out.println("Faça o Cadastro");
        }
    }
     public void barba(){
        if (nome != null) {
           System.out.println("=====================================");
           System.out.println("Faça a escolha do seu corte de barba");
           System.out.println("1 - Degradê");
           System.out.println("2 - Bigode");
           System.out.println("3 - Cavanhaque");
           System.out.println("4 - Barba completa");
           System.out.println("=====================================");
           
        
           barba = scanner.nextInt();
           switch (barba) {
            case 1:
                System.out.println("Degradê na barba");
                valorB = 10.00;
                break;
            case 2:
                System.out.println("Bigode");
                valorB = 2.00;
                break;
            case 3:
                System.out.println("Cavanhaque");
                valorB = 5.00;    
                break;
            case 4:
                System.out.println("Barba completa");
                valorB = 15.00;    
           
            default:
                break;

           }
           System.out.println(valorB);
           System.out.println("=====================================");
           
        }
        else{
            System.out.println("Faça o Cadastro");
        }
    }
    public void valorFinal(){
        System.out.println("=====================================");
        System.out.println("Valor Total");
        valorT = valorB+valorC;
        System.out.println(valorT);
        System.out.println("=====================================");
    }
    public void horario(){
        if(nome != null) {
            System.out.println("=====================================");
            System.out.println("Agende seu horário");
            System.out.println("informe o dia desejado");
            mes = scanner.next();
            System.out.println("informe o mês desejado");
            dia = scanner.next();
            System.out.println("informe o horario desejado");
            horario = scanner.next();
            System.out.println("=====================================");
            System.out.println("horario agendado com sucesso \n dia: " + dia + "\n Mês:" + mes + "\n Horario: " + horario);
            System.out.println("=====================================");
            
    
        }
        else{
        System.out.println("Faça o Cadastro");
        }
    }    
    public void confirmado(){
        if (nome == null ) {
            System.out.println("Nenhum agendamento realizado");
            return;
            
        }else{
            
            System.out.println("=====================================\n" +
                "Agendamento confirmado!!!\n" +
                "Nome: " + nome + "\n" +
                "CPF: " + cpf + "\n" +
                "Senha: " + senha + "\n" +
                "Corte: " + corte + "\n" +
                "Valor do Corte: " + valorC + "\n" +
                "Barba: " + barba + "\n" +
                "Valor da Barba: " + valorB + "\n" +
                "Valor Total: " + valorT + "\n" +
                "dia: " + dia + "\n" + "Mês:" + mes + "\n" + "Horario: " + horario +"\n"+
                "=====================================");
        }        
    }
}

