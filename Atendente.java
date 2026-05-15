/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho1pas;

/**
 *
 * @author mahfe
 */
public class Atendente extends Pessoa {
    private double salario;
    
    public Atendente(String cpf, String nome) {
        super(cpf, nome);
    }
    
    public double getSalario() {
        return salario; 
    }
    public void setSalario(double salario) {
        this.salario = salario; 
    }
}
