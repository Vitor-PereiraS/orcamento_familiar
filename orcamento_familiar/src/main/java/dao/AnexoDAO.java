package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Anexo;



public class AnexoDAO {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("orcamento_familiar-jpa");
	EntityManager em = emf.createEntityManager();
	
	public void insert(Anexo anexo) {
		try {
		em.getTransaction().begin();
		em.persist(anexo);
		em.getTransaction().commit();
		
		System.out.println("Vendedor incluido com sucesso, id: " + anexo.getId());
		}catch(Exception e) {
			em.getTransaction().rollback();
			throw e;
	}
	}


	public void update(Anexo anexo) {
		em.getTransaction().begin();
		em.getTransaction().commit();

		System.out.println("Vendedor atualizado com sucesso! ");

	}


	public void deleteById(Integer id) {
		em.getTransaction().begin();
		Anexo anexo = em.find(Anexo.class, id);
				anexo.setAtivo(false);
		em.getTransaction().commit();

		System.out.println("Vendedor deletado com sucesso! ");

	}


	public Anexo findById(Integer id) {

		return em.find(Anexo.class, id);
	}

	
	public List<Anexo> findAll() {

		return em.createQuery("From Seller", Anexo.class).getResultList();
	}
}
