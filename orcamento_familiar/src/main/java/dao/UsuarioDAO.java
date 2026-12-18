package dao;

import java.util.List;

import javax.enterprise.context.Dependent;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;

import entity.Lancamento;
import entity.Usuario;

@Dependent
public class UsuarioDAO {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("orcamento_familiar-jpa");
	EntityManager em = emf.createEntityManager();
	
	
	public Usuario salvar(Usuario usuario) {
		try {
			em.getTransaction().begin();
			if (usuario.getId() == null) {
				em.persist(usuario);
				System.out.println("Usuario incluido com sucesso, id: " + usuario.getId());
				em.getTransaction().commit();
				return usuario;
			} else {
				usuario = em.merge(usuario);
				em.getTransaction().commit();
				System.out.println("Usuario atualizado com sucesso! ");
				return usuario;
			}
		} catch (Exception e) {
			em.getTransaction().rollback();
			throw e;
		}
	}
	

	public void deleteById(Long id) {
		em.getTransaction().begin();
		Usuario usuario = em.find(Usuario.class, id);
				usuario.setAtivo(false);
		em.getTransaction().commit();

		System.out.println("Usuario deletado com sucesso! ");

	}


	public Usuario findById(Long  id) {

		return em.find(Usuario.class, id);
	}

	
	public List<Usuario> findAll() {

		return em.createQuery("From Usuario", Usuario.class).getResultList();
	}
	
	 public Usuario buscarPorLogin(String login) {
	        if (login == null || login.trim().isEmpty()) {
	            return null;
	        }
	        try {
	            return em.createQuery(
	                    "SELECT u FROM Usuario u WHERE LOWER(u.login) = :login AND u.ativo = true",
	                    Usuario.class)
	                    .setParameter("login", login.trim().toLowerCase())
	                    .getSingleResult();
	        } catch (NoResultException e) {
	            return null;
	        }
	    }
	
}