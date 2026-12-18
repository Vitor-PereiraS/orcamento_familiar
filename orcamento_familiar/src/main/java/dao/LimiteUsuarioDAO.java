package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.LimiteUsuario;

public class LimiteUsuarioDAO {


	EntityManagerFactory emf = Persistence.createEntityManagerFactory("orcamento_familiar-jpa");
	EntityManager em = emf.createEntityManager();
	
	public void insert(LimiteUsuario limiteUsuario) {
		try {
		em.getTransaction().begin();
		em.persist(limiteUsuario);
		em.getTransaction().commit();
		
		System.out.println("Vendedor incluido com sucesso, id: " + limiteUsuario.getId());
		}catch(Exception e) {
			em.getTransaction().rollback();
			throw e;
	}
	}


	public void update(LimiteUsuario limiteUsuario) {
		em.getTransaction().begin();
		em.getTransaction().commit();

		System.out.println("Vendedor atualizado com sucesso! ");

	}


	public void deleteById(Integer id) {
		em.getTransaction().begin();
		LimiteUsuario limiteUsuario = em.find(LimiteUsuario.class, id);
				em.remove(limiteUsuario);
		em.getTransaction().commit();

		System.out.println("Vendedor deletado com sucesso! ");

	}


	public LimiteUsuario findById(Integer id) {

		return em.find(LimiteUsuario.class, id);
	}

	
	public List<LimiteUsuario> findAll() {

		return em.createQuery("From Seller", LimiteUsuario.class).getResultList();
	}
}
