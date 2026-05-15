/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho1pas;

/**
 *
 * @author mahfe
 */
import java.util.ArrayList;
import java.util.List;

public class Consulta {
    private String dia;
    private String horario;
    private double duracao;
    private int sala;
    private final List<Material> materiaisUtilizados;
    private final Paciente paciente;
    private Medico medico;
    private boolean realizada;
    
    public Consulta(String dia, String horario, Paciente paciente) {
        this.dia = dia;
        this.horario = horario;
        this.paciente = paciente;
        this.materiaisUtilizados = new ArrayList<>();
        this.realizada = false;
    }
    
    public String getDia() { return dia; }
    public String getHorario() { return horario; }
    public double getDuracao() { return duracao; }
    public int getSala() { return sala; }
    public List<Material> getMateriaisUtilizados() { return materiaisUtilizados; }
    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }
    public boolean isRealizada() { return realizada; }
    
    public void setDia(String dia) { 
        if (!realizada) this.dia = dia; 
    }
    public void setHorario(String horario) { 
        if (!realizada) this.horario = horario; 
    }
    public void setDuracao(double duracao) { 
        if (!realizada) this.duracao = duracao; 
    }
    public void setSala(int sala) { 
        if (!realizada) this.sala = sala; 
    }
    public void setMedico(Medico medico) { 
        if (!realizada) this.medico = medico; 
    }
    
    public void adicionarMaterial(Material material) {
        if (!realizada) this.materiaisUtilizados.add(material);
    }
    
    public void realizarConsulta() {
        this.realizada = true;
    }
}
