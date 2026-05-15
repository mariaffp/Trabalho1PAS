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

public class Medico extends Pessoa {
    private List<String> especialidades;
    private double salario;
    
    public Medico(String cpf, String nome) {
        super(cpf, nome);
        this.especialidades = new ArrayList<>();
    }
    
    public List<String> getEspecialidades(){
        return especialidades;
    }
    public double getSalario() {
        return salario; 
    }
    public void setSalario(double salario) {
        this.salario = salario; 
    }
    
    public void adicionarEspecialidade(String especialidade) {
        this.especialidades.add(especialidade);
    }
    public void removerEspecialidade(String especialidade) {
        this.especialidades.remove(especialidade);
    }
}
