import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeParseException; // erro de horário digitado fora do formato, avisa que o formato está errado

public class Principal {
    
    private static LocalTime lerHorario(Scanner leitor, String msg) {
    while (true) {
        System.out.print(msg);
        try {
            return LocalTime.parse(leitor.nextLine().trim(), Voo.FORMATO_HORA);
        } catch (DateTimeParseException e) {
            System.out.println("[ERRO] Use o formato HH:MM (ex.: 14:30).");
        }
    }
}
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Painel paineLAeroporto = new Painel(); //Já carrega os 4 voos automáticamente
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== PAINEL DE VOOS - MENU PRINCIPAL ===");
            System.out.println("1- Cadastrar Voo | 2- Listar Painel | 3- Consultar Voo");
            System.out.println("4- Alterar Dados | 5- Avançar Status | 6- Excluir Voo | 0- Sair");
           try {
            opcao = Integer.parseInt(leitor.nextLine().trim());
            } catch (NumberFormatException e) {
            // o que você quer mostrar e qual valor deixar em opcao?
            }

            switch (opcao) {
                case 1:
                    System.out.print("Numero do Voo:"); String num = leitor.nextLine();
                    System.out.print("Companhia:"); String cia = leitor.nextLine();
                    LocalTime emb = lerHorario(leitor, "Horário Embarque (HH:MM): ");
                    LocalTime sai = lerHorario(leitor, "Horário Saída (HH:MM): ");;
                    System.out.print("Destino:"); String dest = leitor.nextLine();
                    if (paineLAeroporto.cadastrar(new Voo(num, cia, emb, sai, dest)))
                        System.out.println("[OK] Voo cadastrado com sucesso!");
                    else System.out.println("[ERRO] Voo duplicado!");
                    break;
                case 2: paineLAeroporto.listar(); break;

                case 3:
                    System.out.print("Informe o número do Voo:");
                    Voo bus = paineLAeroporto.buscar(leitor.nextLine());
                    System.out.println(bus != null ? bus: "[ERRO] Voo não encontrado.");
                    break;
                
                case 4:
                    System.out.print("Numero do voo a alterar:"); String nAlt = leitor.nextLine();
                    System.out.print("Nova Companhia:"); String nCia = leitor.nextLine();
                    LocalTime nEmb = lerHorario(leitor, "Novo horário de embarque (HH:MM): ");
                    LocalTime nSai = lerHorario(leitor, "Novo horário de Saída (HH:MM): ");
                    System.out.print("Novo Destino:"); String nDest = leitor.nextLine();
                    if (paineLAeroporto.alterar(nAlt, nCia, nEmb, nSai, nDest))
                        System.out.println("[OK] Dados Alterados com sucesso!");
                    else System.out.println("[ERRO] Voo não encontrado ou já decolou!");
                    break;

                case 5:
                    System.out.print("Número do voo para avançar o Status:");
                    if (paineLAeroporto.avancarStatus(leitor.nextLine()))
                        System.out.println("[OK] Status avançado com sucesso!");
                    else System.out.println("[ERRO] Não foi possível avançar o status.");
                    break;
                
                case 6:
                    System.out.print("Número do Voo para excluir:");
                    if (paineLAeroporto.excluirVoo(leitor.nextLine()))
                    System.out.println("[OK] Voo excluído da memória!");
                    else System.out.println("[ERRO] Não foi possível excluir o Voo, apenas Voo DECOLOU pode ser excluídos!");
                    break;
                
                case 0:
                    System.out.println("Encerrando o programa..."); break;
                    default: System.out.println("[ALERTA] Opção inválida!");
            }
            
        }
        leitor.close();
    }
}