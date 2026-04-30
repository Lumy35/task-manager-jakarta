package com.lumy35.erp.service;

import java.io.Serializable;

import com.lumy35.erp.model.Task;
import com.lumy35.erp.repository.Tasks;
import com.lumy35.erp.util.Transacional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
@Transacional
public class CadastroTaskService implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Inject
	private Tasks tasks;
	
	public  void salvar(Task task) {
		tasks.guardar(task);
	}
	
	public void excluir(Task task) {
		tasks.remover(task);
	}
}
