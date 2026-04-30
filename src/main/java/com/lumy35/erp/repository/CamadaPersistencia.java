package com.lumy35.erp.repository;

import java.util.Date;
import java.util.List;

import com.lumy35.erp.model.Member;
import com.lumy35.erp.model.Task;
import com.lumy35.erp.model.enums.Priority;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class CamadaPersistencia {

	public static void main(String[] args) {
		// Classe para testar a camada de persistência
		
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("TaskManager");
		EntityManager manager = factory.createEntityManager();
		
		manager.getTransaction().begin();
		
		//Declara os Repositórios
		Members members = new Members(manager);
		Tasks tasks = new Tasks(manager);
		
		//Busca as informações no Banco
		List<Member> listaDeMembers = members.pesquisar("");
		List<Task> listaDeTasks = tasks.pesquisar("");
		System.out.println(listaDeTasks);
		System.out.println(listaDeMembers);		
		
		//Cria um Member
		Member member = new Member();
		member.setName("Luan primeirp");
		member.setEmail("luan.primeiro@email.com");
		
		//Salva Member
		Member savedMember = members.guardar(member);
		
		//Cria uma Task
		Task task = new Task();
		task.setTitulo("Primeira Task");
		task.setDescricao("Realizar estudos de Java");
		task.setResponsavel(savedMember);
		task.setPrioridade(Priority.ALTA);
		task.setDeadline(new Date());
		
		//Salva Task
		tasks.guardar(task);
		
		manager.getTransaction().commit();
		
		//Verifica se a inserção funcionou
		List<Task> listaDeTasks2 = tasks.pesquisar("");
		System.out.println(listaDeTasks2);
		
		manager.close();
		factory.close();
	}
}
