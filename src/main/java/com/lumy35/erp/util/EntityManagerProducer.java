package com.lumy35.erp.util;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@ApplicationScoped
public class EntityManagerProducer {
	
	private EntityManagerFactory factory;
	
	@PostConstruct
	public void init() {
		this.factory = Persistence.createEntityManagerFactory("TaskManager");
	}
	
	@Produces
	@RequestScoped
	public EntityManager createEntityManager() {
		return this.factory.createEntityManager();
	}
	
	public void closeEntityManager(@Disposes EntityManager manager) {
		if (manager != null && manager.isOpen()) {
			manager.close();			
		}
	}
	
	@PreDestroy
	public void destroy() {
		if (factory != null && factory.isOpen()) {
			factory.close();
		}
	}
}