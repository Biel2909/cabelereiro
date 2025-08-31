
    public class Corte{
    private String nomeCorte;
    private double preco;


    public Corte(String nomeCorte, double preco) {
        this.nomeCorte = nomeCorte;
        this.preco = preco;
    }
    @Override
    public String toString() {
        
        return nomeCorte + " - R$" + preco;
    }

}    


