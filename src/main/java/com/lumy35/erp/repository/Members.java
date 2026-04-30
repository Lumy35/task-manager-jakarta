package com.lumy35.erp.repository;

import java.io.Serializable;
import java.util.List;

import com.lumy35.erp.model.Member;

import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class Members implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EntityManager manager;
	
	public Members() {}
	
	public Members(EntityManager manager) {
		this.manager = manager;
	}
	
	public Member guardar(Member member) {
		return manager.merge(member);
	}
	
	public List<Member> pesquisar(String name){
		CriteriaBuilder criteriaBuilder = manager.getCriteriaBuilder();
		
		CriteriaQuery<Member> criteriaQuery = criteriaBuilder.createQuery(Member.class);
		Root<Member> root = criteriaQuery.from(Member.class);
		criteriaQuery.select(root);
		criteriaQuery.where(criteriaBuilder.like(root.get("name"), name + "%"));
		TypedQuery<Member> query = manager.createQuery(criteriaQuery);
		
		return query.getResultList();
	}
}
