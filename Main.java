public static void main(String[] args) {
    Guerreiro guerreiro1 = null;
    Guerreiro guerreiro2 =  null;

    while(true){
        int opcao;

        Scanner inputDados = new Scanner(System.in);

        System.out.println("--- Batalha de guerreiros --- \n");
        System.out.println("--- Escolha uma opção: ---");
        System.out.println("--- 1 - Cadastrar dois guerreiros ---");
        System.out.println("--- 2 - Lutar ---");
        System.out.println("--- 3 - Alimentar um guerreiro ---");
        System.out.println("--- 4 - Exibir as informações de um guerreiro ---");
        System.out.println("--- 5 - Lutar Recursivo ---");
        System.out.println("--- 6 - Sair do menu ---");

        opcao = inputDados.nextInt();

        if(opcao == 1){
            // ADICIONANDO O GUERREIRO 1
            System.out.println("Digite o id do guerreiro 1:");
            int id = inputDados.nextInt();
            inputDados.nextLine();
            System.out.println("Digite o nome do guerreiro 1:\n");
            String nome = inputDados.nextLine();
            guerreiro1 = new Guerreiro(id, nome);
            // ADICIONANDO O GUERREIRO 2
            System.out.println("Agora digite os dados do guerreiro 2:");
            System.out.println("Digite o id do guerreiro 2:\n");
            int id2 = inputDados.nextInt();
            inputDados.nextLine();
            System.out.println("Digite o nome do guerreiro 2:");
            String nome2 = inputDados.nextLine();
            guerreiro2 = new Guerreiro(id2, nome2);
        }
        if (opcao == 2){
            guerreiro1.lutar(guerreiro2);
        }
        if(opcao == 3){
            System.out.println("Digite o id do guerreiro");
            int idAlimentar = inputDados.nextInt();
            if(idAlimentar==guerreiro1.getCodigo()){
                guerreiro1.incremento();
            } else if (idAlimentar==guerreiro2.getCodigo()) {
                guerreiro2.incremento();
            }
        }
        if (opcao == 4){
            System.out.println("Digite o código do guerreiro: ");
            int codGuerra = inputDados.nextInt();
            if(codGuerra==guerreiro1.getCodigo()){
                System.out.println("-- Informações do guerreiro 1 --");
                System.out.println("Nome: " + guerreiro1.getNome());
                System.out.println("Energia: " + guerreiro1.getEnergia());
            } else if(codGuerra==guerreiro2.getCodigo()) {
                System.out.println("-- Informações do guerreiro 2 --");
                System.out.println("Nome: " + guerreiro2.getNome());
                System.out.println("Energia: " + guerreiro2.getEnergia());
            }
        }
        if (opcao == 5){
            guerreiro1.lutarRecursivo(guerreiro2);
        }
        if (opcao == 6){
            System.out.println("Sistema encerrado!");
            break;
        }
    }
}