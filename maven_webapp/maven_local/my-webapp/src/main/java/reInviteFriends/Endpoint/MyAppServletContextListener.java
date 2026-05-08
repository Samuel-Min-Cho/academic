/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package reInviteFriends.Endpoint;

import reInviteFriends.Business.Messaging;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

/**
 *
 * @author student
 */
public class MyAppServletContextListener implements ServletContextListener {

    private static final Logger logger = Logger.getLogger(MyAppServletContextListener.class.getName());

    @Override
    public void contextDestroyed(ServletContextEvent arg0) {
        System.out.println("ServletContextListener destroyed");
    }

    @Override
    public void contextInitialized(ServletContextEvent arg0){
        Runnable r = new Runnable() {
            @Override
            public void run() {
                try {
                    Messaging.Receiving_Events_Store("invite_event_channel");
                } catch (Exception ex) {
                    if (ex instanceof SQLException){
                        logger.log(Level.SEVERE, "Database error in background thread", ex);
                    } else{
                        // Catching Exception handles the new SDK's gRPC and runtime errors
                        logger.log(Level.SEVERE, "general error: " + ex.getMessage(), ex);
                    }
                }
            }
        };

        Thread t = new Thread(r);
        t.setDaemon(true); // Recommended: mark as daemon so it doesn't block JVM shutdown
        t.start();
    }
}
