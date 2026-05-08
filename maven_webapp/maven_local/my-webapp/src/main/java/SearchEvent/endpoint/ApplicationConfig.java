/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SearchEvent.endpoint;

/**
 *
 * @author student
 */
import java.util.Set;

import jakarta.ws.rs.core.Application;

/**
 *
 * @author student
 */
@jakarta.ws.rs.ApplicationPath("webresources")
public class ApplicationConfig extends Application {

    // Server runs getClasses once when server starts
    // which java classes should be treated as REST endpoints
    // two ways: classpath scanning (automatic) vs explicit registration (below codes)
    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> resources = new java.util.HashSet<>();
        // Server register resource for the later connection
        // stores the returned classes internally
        addRestResourceClasses(resources);
        return resources;
    }

    private void addRestResourceClasses(Set<Class<?>> resources) {
        // SearchResource class being the endpoint of the REST
        resources.add(SearchEvent.endpoint.SearchResource.class);
    }

}
