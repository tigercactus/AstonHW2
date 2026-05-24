package org.hibernateHW;

import org.hibernateHW.dao.UserDao;
import org.hibernateHW.dao.UserDaoImpl;
import org.hibernateHW.entity.User;
import org.hibernateHW.util.HibernateUtil;


//это мой тест, пусть висит, но он не участвует в работе
public class Test1 {
    public static void main(String[] args) {
        UserDao userDao = new UserDaoImpl();

        // создание пользователя
        User user = new User("Ivan", "ivan@mail.ru", 25);
        userDao.create(user);
        System.out.println("Создан: " + user);

        // поиск
//        User found = userDao.findById(user.getId());
//        System.out.println("Найден: " + found);

        // обновление
//        found.setAge(26);
//        userDao.update(found);
//        System.out.println("Обновлён: " + userDao.findById(found.getId()));

        // Все пользователи
        System.out.println("Все пользователи:");
        userDao.findAll().forEach(System.out::println);

        // удаление
        /*userDao.delete(found);
        System.out.println("После удаления, количество: " + userDao.findAll().size());*/

        // закрыть SessionFactory
        HibernateUtil.shutdown();
    }
}
