package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.TipoArquivo;



public class TipoArquivoDAO {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("orcamento_familiar-jpa");
	EntityManager em = emf.createEntityManager();
	
	public void insert(TipoArquivo tipoArquivo) {
		try {
		em.getTransaction().begin();
		em.persist(tipoArquivo);
		em.getTransaction().commit();
		
		System.out.println("Vendedor incluido com sucesso, id: " + tipoArquivo.getId());
		}catch(Exception e) {
			em.getTransaction().rollback();
			throw e;
	}
	}


	public void update(TipoArquivo tipoArquivo) {
		em.getTransaction().begin();
		em.getTransaction().commit();

		System.out.println("Vendedor atualizado com sucesso! ");

	}


	public void deleteById(Integer id) {
		em.getTransaction().begin();
		TipoArquivo tipoArquivo = em.find(TipoArquivo.class, id);
				tipoArquivo.setAtivo(false);
		em.getTransaction().commit();

		System.out.println("Vendedor deletado com sucesso! ");

	}


	public TipoArquivo findById(Integer id) {

		return em.find(TipoArquivo.class, id);
	}

	
	public List<TipoArquivo> findAll() {

		return em.createQuery("From Seller", TipoArquivo.class).getResultList();
	}
}
