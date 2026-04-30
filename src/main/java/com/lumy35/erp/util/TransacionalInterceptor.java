package com.lumy35.erp.util;

import java.io.Serializable;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

@Interceptor
@Transacional
@Priority(Interceptor.Priority.APPLICATION)
public class TransacionalInterceptor implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Inject
	private EntityManager manager;
	
	@AroundInvoke
	public Object invoke(InvocationContext context) throws Exception {
		EntityTransaction trx = manager.getTransaction();
		boolean criador = false;
		
		try {
			if (!trx.isActive()) {
				trx.begin();
				criador = true;
			}
			
			Object result =  context.proceed();
			
			if (criador) {
				trx.commit();
			}
			
			return result;
		} catch (Exception ex) {
			if (trx != null && criador) {
				trx.rollback();
			}
			
			throw ex;
		}
	} 
}