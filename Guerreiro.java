import java.util.Random;

class Guerreiro {

    private Integer codigo;
    private String nome;
    private Integer energia;

    public Guerreiro(Integer codigo, String nome){
        this.codigo = codigo;
        this.nome = nome;
        this.energia = 5;
    }
    public Integer getEnergia(){
        return this.energia;
    }
    public String getNome(){
        return this.nome;
    }
    public Integer getCodigo(){
        return this.codigo;
    }
    public void incremento(){
        if(this.energia < 5){
            this.energia += 1;
        }else{
            System.out.println("Energia cheia!");
        }
    }
    public void decremento(){
        if(this.energia == 0){
            System.out.println("O guerreiro está sem energia!");
        }else{
            this.energia -= 1;
        }
    }
    public void AlimentarGuerreiro(){
        incremento();
    }
    public Integer atacar(){
        Random gerador = new Random();
        return gerador.nextInt(2);
    }
    public void lutar(Guerreiro oponente){
        while(energia > 0 && oponente.energia > 0){
            int MeuAtaque = atacar();
            if(MeuAtaque == 0){
                System.out.println("Ataque sem sucesso");
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            }else{
                oponente.decremento();
                System.out.println("Ataque com sucesso");
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            }
            int AtaqueOponente = oponente.atacar();
            if(AtaqueOponente == 1){
                decremento();
                System.out.println("Ataque com sucesso");
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            }else{
                System.out.println("Ataque do oponente sem sucesso!");
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            }
            // FINAL DA BATALHA
            if(this.energia == 0){
                System.out.println("Fim de batalha " + "Vencedor: " + oponente.getNome());
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
                break;
            }

            if(oponente.energia == 0) {
                System.out.println("Fim de batalha " + "Vencedor: " + this.getNome());
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
                break;
            }
        }
    }
    public void lutarRecursivo(Guerreiro oponente){
        if(this.energia > 0 && oponente.energia > 0) {
            int MeuAtaque = atacar();
            if(MeuAtaque == 1) {
                oponente.decremento();
                System.out.println("Ataque com sucesso");
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            } else {
                System.out.println("Ataque sem sucesso");
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            }
            int ataqueOponente = oponente.atacar();
            if(ataqueOponente == 1) {
                this.decremento();
                System.out.println("Ataque com sucesso");
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            } else {
                System.out.println("Ataque do oponente sem sucesso!");
                System.out.println("Energia " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            }
            // Função recursiva
            lutarRecursivo(oponente);
        } else {
            if(this.energia == 0){
                System.out.println("Fim de batalha, vencedor: " + oponente.getNome());
                System.out.println("Energia: " + this.getNome() + ": " + this.getEnergia());
                System.out.println("Energia: " + oponente.getNome() + ": " + oponente.getEnergia() + "\n");
            }else{
                System.out.println("Fim de batalha, vencedor: " + this.getNome());
                System.out.println("Energia: " + this.getNome() + ": " + this.energia);
                System.out.println("Energia: " + oponente.getNome() + ": " + oponente.energia + "\n");
            }
        }
    }
}