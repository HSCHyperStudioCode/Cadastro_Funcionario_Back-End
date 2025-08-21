/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package local.hsc.Cadastro_Funcionarios.repository;

import java.util.List;
import local.hsc.Cadastro_Funcionarios.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author PPJA-TA
 */
public interface FuncionarioRepository extends JpaRepository <Funcionario, Long> {
    public List<Funcionario> findByNome(String nome);
    
}
