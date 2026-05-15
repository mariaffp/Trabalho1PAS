/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalho1pas;

/**
 *
 * @author mahfe
 */
public class Material {
    private final int codigo;
    private final String nome;
    private String unidadeMedida;
    private double custo;
    private int quantidadeEstoque;
    
    public Material(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }
    
    public int getCodigo() {
        return codigo; 
    }
    public String getNome() {
        return nome; 
    }
    public String getUnidadeMedida() {
        return unidadeMedida; 
    }
    public double getCusto() {
        return custo; 
    }
    public int getQuantidadeEstoque() {
        return quantidadeEstoque; 
    }
    
    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida; 
    }
    public void setCusto(double custo) {
        this.custo = custo; 
    }
    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque; 
    }
}
