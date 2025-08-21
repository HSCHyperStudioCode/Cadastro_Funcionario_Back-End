/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package local.hsc.Cadastro_Funcionarios.controller;


import java.util.List;
import local.hsc.Cadastro_Funcionarios.entity.Funcionario;
import local.hsc.Cadastro_Funcionarios.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author PPJA-TA
 */
@RestController
@CrossOrigin(origins = "*")
public class FuncionarioController { 
    
    @Autowired
    private FuncionarioRepository repo;
    
   @GetMapping("/funcionario")
   public List<Funcionario> listarTodos() {
       return repo.findAll();
   }
   
   @PostMapping("/funcionario")
   public Funcionario criar(@RequestBody Funcionario funcionario){
       return repo.save(funcionario);
}
   
   @GetMapping("/funcionarios/{nome}")
   public List<Funcionario> buscarPorNome(@RequestParam String nome){
       return repo.findByNome(nome);
   }
}
