package com.springorm.dao;


import java.util.List;

import javax.transaction.Transactional;

import org.springframework.orm.hibernate5.HibernateTemplate;


import com.springorm.entities.Login;

public class LoginDao {

	public HibernateTemplate hibernateTemplate;

	//insert 
	@Transactional
	public int insert(Login login) {
		Integer i  = (Integer) this.hibernateTemplate.save(login);
		return i;
		 
	}
	

	public Login getLogin(int srno) {
		Login login = this.hibernateTemplate.get(Login.class, srno);
		return login;
	}
	
	public List<Login> getAllLogins(){
		List<Login> logins=this.hibernateTemplate.loadAll(Login.class);
		return logins;
	}
	
	
	@Transactional
	public void update(Login login) {
		this.hibernateTemplate.update(login);
		
	}
	
	@Transactional
	public void delete(int srno) {
		Login login = this.hibernateTemplate.get(Login.class, srno);
		this.hibernateTemplate.delete(login);
		
	}
	
//	public int update(Login login) {
//		this.hibernateTemplate.update;
//		return 0;
//	}
	
	public HibernateTemplate getHibernateTemplate() {
		return hibernateTemplate;
	}

	public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
		this.hibernateTemplate = hibernateTemplate;
	}
	
	
	
}
