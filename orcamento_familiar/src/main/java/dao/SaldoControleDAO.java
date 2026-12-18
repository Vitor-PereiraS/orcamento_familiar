package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.SaldoControle;

public class SaldoControleDAO {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("orcamento_familiar-jpa");
	EntityManager em = emf.createEntityManager();
	
	public void insert(SaldoControle saldoControle) {
		try {
		em.getTransaction().begin();
		em.persist(saldoControle);
		em.getTransaction().commit();
		
		System.out.println("Vendedor incluido com sucesso, id: " + saldoControle.getId());
		}catch(Exception e) {
			em.getTransaction().rollback();
			throw e;
	}
	}


	public void update(SaldoControle saldoControle) {
		em.getTransaction().begin();
		em.getTransaction().commit();

		System.out.println("Vendedor atualizado com sucesso! ");

	}


	public void deleteById(Integer id) {
		em.getTransaction().begin();
		SaldoControle saldoControle = em.find(SaldoControle.class, id);
				em.remove(saldoControle);
		em.getTransaction().commit();

		System.out.println("Vendedor deletado com sucesso! ");

	}


	public SaldoControle findById(Integer id) {

		return em.find(SaldoControle.class, id);
	}

	
	public List<SaldoControle> findAll() {

		return em.createQuery("From Seller", SaldoControle.class).getResultList();
	}
}