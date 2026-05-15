/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabalho1pas;

/**
 *
 * @author mahfe
 */
public class Trabalho1PAS {
    public static void main(String[] args) {
        Medico draPaola = new Medico("123.456.789-00", "Dra. Paola");
        draPaola.adicionarEspecialidade("Nutróloga");
        draPaola.adicionarEspecialidade("Clínica Geral");
        //draPaola.removerEspecialidade("Nutróloga");
        draPaola.setSalario(30000.00);
        draPaola.setEndereco("Rua Bela Vista, 123");
        draPaola.setTelefone("(22)99999-9999");
        
        Paciente pacienteMaria = new Paciente("987.654.321-00", "Maria Fernanda");
        pacienteMaria.setEndereco("Av. Glória, 123");
        pacienteMaria.setTelefone("(22)99999-1111");
        
        Consulta consulta = new Consulta("02/04/2026", "10:00", pacienteMaria);
        consulta.setDuracao(2.0);
        consulta.setSala(603);
        consulta.setMedico(draPaola);
        
        Material bisturi = new Material(1, "Bisturi");
        bisturi.setUnidadeMedida(" ");
        bisturi.setCusto(50.00);
        bisturi.setQuantidadeEstoque(100);
        
        Material luva = new Material(2,"Luva");
        luva.setUnidadeMedida(" ");
        luva.setCusto(3.00);
        luva.setQuantidadeEstoque(200);
        
        
        consulta.adicionarMaterial(bisturi);
        consulta.adicionarMaterial(luva);
        
        System.out.println("\nCLÍNICA\n");
        System.out.println("Médico(a): " + draPaola.getNome());
        System.out.println("Especialidades: " + draPaola.getEspecialidades());
        System.out.println("\nPaciente: " + pacienteMaria.getNome());
        System.out.println("Consulta agendada para: " + consulta.getDia() + " às " + consulta.getHorario());
        System.out.println("Sala: " + consulta.getSala());
    
        //adicionei mais de um material, entao uso um for pra percorrer todos que foram adicionados
        System.out.print("\nMateriais utilizados: ");
        for (int i = 0; i < consulta.getMateriaisUtilizados().size(); i++) {
            System.out.print(consulta.getMateriaisUtilizados().get(i).getNome() + " \n");
        }
        
        
        consulta.realizarConsulta();
        System.out.println("\nConsulta realizada: " + consulta.isRealizada());
    }
}