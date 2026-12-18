package dao;

import java.io.Serializable;
import java.util.List;

import javax.enterprise.context.Dependent;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import entity.Lancamento;

@Dependent
public class LancamentoDAO implements Serializable{

	private static final long serialVersionUID = 1L;

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("orcamento_familiar-jpa");
	EntityManager em = emf.createEntityManager();

	public Lancamento salvar(Lancamento lancamento) {
		try {
			em.getTransaction().begin();
			if (lancamento.getId() == null) {
				em.persist(lancamento);
				System.out.println("Lançamento incluido com sucesso, id: " + lancamento.getId());
				em.getTransaction().commit();
				return lancamento;
			} else {
				lancamento = em.merge(lancamento);
				em.getTransaction().commit();
				System.out.println("Lançamento atualizado com sucesso! ");
				return lancamento;
			}
		} catch (Exception e) {
			em.getTransaction().rollback();
			throw e;
		}
	}

	public void deleteById(Long id) {
		em.getTransaction().begin();
		Lancamento lancamento = em.find(Lancamento.class, id);
		lancamento.setAtivo(false);
		em.getTransaction().commit();

		System.out.println("Vendedor deletado com sucesso! ");

	}

	public Lancamento findById(Long id) {

		return em.find(Lancamento.class, id);
	}

	public List<Lancamento> findAll() {

		return em.createQuery("From Lancamento", Lancamento.class).getResultList();
	}
}
