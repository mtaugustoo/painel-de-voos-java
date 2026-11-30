import java.time.format.DateTimeFormatter;  // define o formato do horário (HH:mm)
import java.time.LocalTime; // guarda um horário (hora e minuto)

public class Voo{
    private String numero, companhia, destino, status;
    private LocalTime horario_embarque, horario_saida;

    // Formato padrão dos horários, usado no toString() e na Principal
     public static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    // Construtor: cria um Voo recebendo número, companhia, horários e destino,
    // guarda esses valores nos atributos do objeto e já define o status como "PREVISTO".
    public Voo(String numero, String companhia, LocalTime horario_embarque, LocalTime horario_saida, String destino) {
        this.numero = numero;
        this.companhia = companhia;
        this.horario_embarque = horario_embarque;
        this.horario_saida = horario_saida;
        this.destino = destino;
        this.status = "PREVISTO"; //Regra do projeto é já começar o Voo como PREVISTO
    }
    public String getNumero() { return numero; }
    public String getCompanhia() {return companhia; }
    public void setCompanhia(String c) {this.companhia = c;}
    public LocalTime getHorario_embarque() {return horario_embarque;}
    public void setHorario_embarque(LocalTime h_e) {this.horario_embarque = h_e;}
    public LocalTime getHorario_saida() {return horario_saida;}
    public void setHorario_saida(LocalTime h_s) {this.horario_saida = h_s;}
    public String getDestino() {return destino;}
    public void setDestino(String d) {this.destino = d;}
    public String getStatus() {return status;}
    public void setStatus(String s) {this.status = s;}

    public static final String FORMATO = "%-8s | %-12s | %-8s | %-8s | %-16s | %-18s";


    public String toString() {
        return String.format(FORMATO, numero, companhia, horario_embarque.format(FORMATO_HORA), horario_saida.format(FORMATO_HORA), destino, status);
    }
 } 