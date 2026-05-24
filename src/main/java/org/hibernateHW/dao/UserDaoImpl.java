package org.hibernateHW.dao;
import org.hibernateHW.entity.User;
import org.hibernateHW.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

public class UserDaoImpl implements UserDao {
    private static final Logger logger = LoggerFactory.getLogger(UserDaoImpl.class);

    @Override
    public void create(User user) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(user);
            transaction.commit();
            logger.info("User created: {}", user);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Failed to create user", e);
            throw new RuntimeException("Database error", e);
        }
    }

    @Override
    public User findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            User user = session.get(User.class, id);
            return user;
        } catch (Exception e) {
            logger.error("Failed to find user by id: {}", id, e);
            return null;
        }
    }

    @Override
    public List<User> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM User", User.class).getResultList();
        } catch (Exception e) {
            logger.error("Failed to find all users", e);
            return List.of();
        }
    }

    @Override
    public void update(User user) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(user);
            transaction.commit();
            logger.info("User updated: {}", user);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Failed to update user", e);
            throw new RuntimeException("Database error", e);
        }
    }

    @Override
    public void delete(User user) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.remove(session.merge(user));  //юзера могло не быть в этой сессии и нужно мерджить.
            transaction.commit();
            logger.info("User deleted: {}", user);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Failed to delete user", e);
            throw new RuntimeException("Database error", e);
        }
    }
}
