package com.lumy35.erp.repository;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

import com.lumy35.erp.model.Task;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class Tasks implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Inject
	private EntityManager manager;
	
	public Tasks() {}
	
	public Tasks(EntityManager manager) {
		this.manager = manager;
	}
	
	public Task porId(UUID id) {
		return manager.find(Task.class, id);
	}
	
	public List<Task> pesquisar(String titulo) {
		String jpql = "from Task where titulo like :titulo";
		
		TypedQuery<Task> query = manager
				.createQuery(jpql, Task.class);
		
		query.setParameter("titulo", titulo + "%");
		
		return query.getResultList();
	}
	
	public Task guardar(Task task) {
		return manager.merge(task);
	}
	
	public void remover(Task task) {
		task = porId(task.getId());
		manager.remove(task);
	}
}
