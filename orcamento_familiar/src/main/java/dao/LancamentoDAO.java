package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Lancamento;



public class LancamentoDAO {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
	EntityManager em = emf.createEntityManager();
	
	public void insert(Lancamento lancamento) {
		try {
		em.getTransaction().begin();
		em.persist(lancamento);
		em.getTransaction().commit();
		
		System.out.println("Vendedor incluido com sucesso, id: " + lancamento.getId());
		}catch(Exception e) {
			em.getTransaction().rollback();
			throw e;
	}
	}


	public void update(Lancamento lancamento) {
		em.getTransaction().begin();
		em.getTransaction().commit();

		System.out.println("Vendedor atualizado com sucesso! ");

	}


	public void deleteById(Integer id) {
		em.getTransaction().begin();
		Lancamento lancamento = em.find(Lancamento.class, id);
				lancamento.setAtivo(false);
		em.getTransaction().commit();

		System.out.println("Vendedor deletado com sucesso! ");

	}


	public Lancamento findById(Integer id) {

		return em.find(Lancamento.class, id);
	}

	
	public List<Lancamento> findAll() {

		return em.createQuery("From Seller", Lancamento.class).getResultList();
	}
}
