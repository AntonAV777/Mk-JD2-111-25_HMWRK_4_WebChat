package by.homework.controller.listener;

import by.homework.api.dao.IMessageDao;
import by.homework.api.dao.IUserDao;
import by.homework.api.service.IMessageService;
import by.homework.api.service.IUserService;
import by.homework.dao.MessageDao;
import by.homework.dao.UserDao;
import by.homework.exceptions.ServiceException;
import by.homework.service.MessageService;
import by.homework.service.UserService;
import by.homework.util.DataSourceSingleton;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ContextLoaderListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();

        initDatabase();
        initServices(context);
        createDefaultAdmin((IUserService) context.getAttribute("userService"));

        System.out.println("[ContextLoaderListener] Services and listeners initialized successfully.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("[ContextLoaderListener] Context is being destroyed — releasing resources...");
        DataSourceSingleton.getInstance().closeDataSource();
    }

    private void initDatabase() {
        DataSourceSingleton.getInstance();
    }

    private void initServices(ServletContext context) {
        IUserDao userDao = new UserDao();
        IMessageDao messageDao = new MessageDao();

        IUserService userService = new UserService(userDao);
        IMessageService messageService = new MessageService(messageDao, userDao);

        context.setAttribute("userService", userService);
        context.setAttribute("messageService", messageService);
    }

    private void createDefaultAdmin(IUserService userService) {
        try {
            userService.createDefaultAdmin();
            System.out.println("[ContextLoaderListener] Default admin successfully created or already exists.");
        } catch (ServiceException e) {
            System.err.printf("[ContextLoaderListener] Error while creating default admin: %s%n", e.getMessage());
            e.printStackTrace();
        }
    }
}