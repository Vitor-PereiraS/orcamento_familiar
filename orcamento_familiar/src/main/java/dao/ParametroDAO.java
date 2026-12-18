package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Parametro;

public class ParametroDAO {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("orcamento_familiar-jpa");
	EntityManager em = emf.createEntityManager();
	
	public void insert(Parametro parametro) {
		try {
		em.getTransaction().begin();
		em.persist(parametro);
		em.getTransaction().commit();
		
		System.out.println("Vendedor incluido com sucesso, id: " + parametro.getId());
		}catch(Exception e) {
			em.getTransaction().rollback();
			throw e;
	}
	}


	public void update(Parametro parametro) {
		em.getTransaction().begin();
		em.getTransaction().commit();

		System.out.println("Vendedor atualizado com sucesso! ");

	}


	public void deleteById(Integer id) {
		em.getTransaction().begin();
		Parametro parametro = em.find(Parametro.class, id);
				parametro.setAtivo(false);
		em.getTransaction().commit();

		System.out.println("Vendedor deletado com sucesso! ");

	}


	public Parametro findById(Integer id) {

		return em.find(Parametro.class, id);
	}

	
	public List<Parametro> findAll() {

		return em.createQuery("From Seller", Parametro.class).getResultList();
	}
}
