import java.util.ArrayList;
import java.time.LocalTime;

public class Painel {
    private ArrayList <Voo> voos = new ArrayList<>();

    public Painel() {
        carregarDadosIniciais(); //Executa a carga inicial automática ao iniciar
    }
    public void carregarDadosIniciais(){
        voos.add(new Voo("LA3456", "LATAM", LocalTime.of(14, 30), LocalTime.of(15, 20), "Miami"));
        voos.add(new Voo("GLI208", "GOL", LocalTime.of(15, 00), LocalTime.of(15, 50), "Rio de Janeiro"));
        voos.add(new Voo("AZ5654", "AZUL", LocalTime.of(16, 30), LocalTime.of(17, 20), "Salvador"));
        voos.add(new Voo("JZS25", "AIR FRANCE", LocalTime.of(17, 30), LocalTime.of(18, 20), "Paris"));
    }
    public Voo buscar(String num) {
        for (Voo v : voos) {
            if (v.getNumero().equalsIgnoreCase(num)) return v;
        }
        return null;
    }
    public boolean cadastrar(Voo v) {
        if (buscar(v.getNumero()) != null) return false;
        voos.add(v);
        return true;
        }

    public void listar () {
        if (voos.isEmpty()){System.out.println("Painel vazio."); return;}
        System.out.println(String.format(Voo.FORMATO, "NUMERO", "COMPANHIA", "EMB", "SAIDA", "DESTINO", "STATUS"));
        System.out.println("-".repeat(88));
        for (Voo v: voos) System.out.println(v);
            }
        
    public boolean alterar(String num, String comp, LocalTime emb, LocalTime sai, String dest){
            Voo v = buscar(num);
            if (v == null || v.getStatus().equals("DECOLOU")) return false;
            v.setCompanhia(comp); v.setHorario_embarque(emb); v.setHorario_saida(sai); v.setDestino(dest);
            return true;
        }
    public boolean avancarStatus(String num) {
        Voo v = buscar (num);
        if(v == null) return false;
        switch (v.getStatus()) {
            case "PREVISTO": v.setStatus("CONFIRMADO"); break;
            case "CONFIRMADO": v.setStatus("EMBARQUE EM CURSO"); break;
            case "EMBARQUE EM CURSO": v.setStatus("EMBARQUE ENCERRADO"); break;
            case "EMBARQUE ENCERRADO": v.setStatus("DECOLOU"); break;
            default: return false;
        }
        return true;
    }
    public boolean excluirVoo(String numero){
        Voo v = buscar(numero);
        if (v == null || !v.getStatus().equals("DECOLOU")) return false; //Trava exclusao se nao DECOLOU
        return voos.remove(v);
    }
}

