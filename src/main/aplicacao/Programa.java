package aplicacao;

import com.mysql.cj.x.protobuf.MysqlxDatatypes;
import entidades.Pessoa;
import entidades.Produto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Programa {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa(null, "João Carlos", "jc@gmail.com");
        Pessoa p2 = new Pessoa(null, "Helena Maria", "Helena@gmail.com");
        Pessoa p3 = new Pessoa(null, "Tadeu de Freitas", "tadel@gmail.com");


        Produto pd1 = new Produto(null, "Café", 7.00);
        Produto pd2 = new Produto(null, "Café com Leite", 7.50);
        Produto pd3 = new Produto(null, "Café Arabico", 17.00);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("aula-jpa");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        em.persist(pd1);
        em.persist(pd2);
        em.persist(pd3);

//        em.persist(p1);
//        em.persist(p2);
//        em.persist(p3);

        em.getTransaction().commit();

        em.close();
        emf.close();

//        System.out.println(p1);
//        System.out.println(p2);
//        System.out.println(p3);
    }

}
