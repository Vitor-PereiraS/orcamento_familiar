package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.ParametroAnexo;

public class ParametroAnexoDAO {


	EntityManagerFactory emf = Persistence.createEntityManagerFactory("orcamento_familiar-jpa");
	EntityManager em = emf.createEntityManager();
	
	public void insert(ParametroAnexo parametroAnexo) {
		try {
		em.getTransaction().begin();
		em.persist(parametroAnexo);
		em.getTransaction().commit();
		
		System.out.println("Vendedor incluido com sucesso, id: " + parametroAnexo.getId());
		}catch(Exception e) {
			em.getTransaction().rollback();
			throw e;
	}
	}


	public void update(ParametroAnexo parametroAnexo) {
		em.getTransaction().begin();
		em.getTransaction().commit();

		System.out.println("Vendedor atualizado com sucesso! ");

	}


	public void deleteById(Integer id) {
		em.getTransaction().begin();
		ParametroAnexo parametroAnexo = em.find(ParametroAnexo.class, id);
				parametroAnexo.setAtivo(false);
		em.getTransaction().commit();

		System.out.println("Vendedor deletado com sucesso! ");

	}


	public ParametroAnexo findById(Integer id) {

		return em.find(ParametroAnexo.class, id);
	}

	
	public List<ParametroAnexo> findAll() {

		return em.createQuery("From Seller", ParametroAnexo.class).getResultList();
	}
}
