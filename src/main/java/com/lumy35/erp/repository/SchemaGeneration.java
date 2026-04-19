package com.lumy35.erp.repository;

import java.util.List;

import com.lumy35.erp.model.Task;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class SchemaGeneration {
	
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("TaskManager");
		
		EntityManager em = emf.createEntityManager();
		
		List<Task> lista = em.createQuery("from Task", Task.class)
				.getResultList();
		
		System.out.println(lista);
		
		em.close();
		emf.close();
	}

}
