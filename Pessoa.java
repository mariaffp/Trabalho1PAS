/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho1pas;

/**
 *
 * @author mahfe
 */
public abstract class Pessoa {
    private final String cpf;
    private final String nome;
    private String endereco;
    private String telefone;
    
    public Pessoa(String cpf, String nome){
        this.cpf = cpf;
        this.nome = nome;
    }
    public String getCpf() { 
        return cpf; 
    }
    public String getNome() {
        return nome; 
    }
    public String getEndereco() {
        return endereco; 
    }
    public String getTelefone() {
        return telefone; 
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco; 
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone; 
    }
}
