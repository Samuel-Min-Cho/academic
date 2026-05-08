## Setup
- JDK & javac
- Maven project
```
mvn archetype:generate \
    -DgroupId=com.maven_webapp \
    -DartifactId=my-webapp \
    -DarchetypeArtifactId=maven-archetype-webapp \
    -DinteractiveMode=false
```

```
mvn clean compilemvn dependency:tree
mvn dependency:tree

mvn clean package
```

- Tomcat
```
brew service start tomcat
mvn cargo:run
```

- Docker
```
brew install --cask docker
brew service start docker
```

## Dir Skeleton
maven_webapp_local/
| my-webapp/
| | .settings/
| | src/
| | | main/
| | | | java/
| | | | | SearchEvent/
| | | | | | business/
| | | | | | | SearchBusiness.java
                - EventsXML getEventsByQuery (query)
            endpoint/
| | | | | | | ApplicationConfig.java
                - @jakarta.ws.rs.Application("webresources")
                - public class Applicationconfig extends application
                - @Override public Set<class<?>> getClasses()
                - private void addRestResourceClasses(Set<Class<??>> resources)
| | | | | | | SearchResource.java
                - @Path("search/{query}")
                - @Context private UriInfo context
                - @Get @produces(MediaType.Application)xml + ";charset=utf-8")
                    - public String getXml(@PathParam("query") String query))
                - @PUT @Consumes (MediaType.Application_XML)
                    - public void putXml (string content)
| | | | | | helper/
| | | | | | | Event.java
                - @xmlRootElement (name = "event")
                - void setCode(String code)
                - string getCode()
                - sring getEventName()
                - void setEventName(STring EventName)
                - ArrayList<Friend> getFriends()
                - void addFriends (ArrayList<Friend> friends)
                - void setFriends (ArrayList<Friend> friends)
                - Event (code, userName, eventName, dateCreated, ArrayList <Friend> friends)
| | | | | | | EventsXML.java
                - @xmlRootElement(name = "events")
                - @xmlElement(name = "event")
                - List<Event> getEvents()
                - void setEvent (ArrayList<Event> ev)
| | | | | | | Friend.java
| | | | | | | Item.java
| | | | | | persistence/
| | | | | | | Event_CRUD.java
| | | | | | | Friend_CRUD.java
| | | | | | | Item_CRUD.java

| | | | | frontEnd/
| | | | | | business/
| | | | | | | Business.java
                - public static boolean isAuthenticated (username, password)
                - public static String invitePost(code, friendName)
                - public static EventsXML getServices(query, token, hiddenparam) tthrows IOException
                - private static EventsXML eventxmltoObjects(xml)
                - private static FriendXML friendInvitedXmltoObjects (xml)
| | | | | | | XMLParser.java
                - public static String ConvertXmlToHtmlTable (String xml)
                - public static String getChildText(Node node )
| | | | | | frontend/
| | | | | | | Authenticate.java
                - public String createJWT(issuer, username, ttlMillis )
                - public Entry<Boolean, string>: verify (string jwt) throws UnsupportedEncodingException
| | | | | | | FrontEnd.java: processRequest
                - @webServelt(name = "FrontEnd", urlPatterns = {"/FronteEnd"})
                    - public class FrontEnd extends HttpServlet
                - private Map.Entry<string, string> isAuthenticated (HttpServletReq request)
                - protected void processReq (HttpSErvletReq req, HttpSErvletresponse response)
                    - Switch (hiddenParam): login | search | invite
                - @Override protected void doGet(HttpServletReq req, httpservletREs res)
                - @Override protected void doPost(req, res)
                - private EventesXML retreiveServicesFromBackend(query, token, hiddenparam)
| | | | | | helper/
| | | | | | | Event.java
                - @XmlRootElement(name = "Event")
                - @XmlAccessorType(XmlAccessType.Field)
                - public class Event:
                    - void  setCode(String node)
                    - String getCode()
                    - String getEventName()
                    - void setEventName(STring EventName)
                    - Date getDate()
                    - void setDate (Date date)
                    - ArrayList<Friend> getFriends()
                    - void addFriends (ArrayList<Friend> friends)
                    - void setFriends(ArrayList<Friend> friends)
                    - Event(code, username, eventName, dateCreated, friends)
| | | | | | | EventsXML.java
                - @XmlRootElement(name = "events")
                - @xmlAccessorType(XmlAccessType.FIELD)
                - @XmlElement(name="event")
                - List<Event> getEvents()
                - void setBoox(ArrayList<Event> ev)
| | | | | | | Friend.java
                - public class Friend:
                    - int getNumInv()
                    - void setNumInv (int numInv)
                    - String getCode()
                    - void setDate (String date)
                    - String getDate()
                    - void setUser (String friendName)
                    - String getUser()
                    - ArrayList<Item> getItems()
                    - void addItems(ArrayList<Item> items)
                    - void setFriends(ArrayList<Item> items)
                    - void setAcceptance (boolean acceptance)
                    - String getAcceptanceString()
                    - boolean getAcceptance()
                    - Friend(code, friendName, items)
| | | | | | | FriendXML.java
                - @XmlRootElement(name = "friend")
                - @XmlAccessorType(XmlAccessType.FIELD)
                - FriendXml(code, friendNAme, date)
                - String getCode()
                - String getDate()
                - String getFriendName()
| | | | | | | Item.java
                - String getCode()
                - String getFriendName()
                - void setName (String name)
                - String getName()
                - void setPrice (double price)
                - double getPrice ()
                - Item (code, name, price, friendname)

| | | | | inviteFriends/
| | | | | | Business/
| | | | | | | InviteFriend.java
| | | | | | | Messaging.java
| | | | | | Endpoint/
| | | | | | | ApplicationConfig.java
| | | | | | | HoldResource.java
| | | | | | Helper/
| | | | | | | FriendInvited.java
| | | | | | Persistence/
| | | | | | | Friend_Invited_CRUD.java

| | | | | reInviteFriends/
| | | | | | Business/
| | | | | | | Messaging.java
| | | | | | | ReInviteFriend.java
| | | | | | Endpoint/
| | | | | | | ApplicationConfig.java
| | | | | | | HoldResource.java
| | | | | | | MyAppServletContextListener.java
| | | | | | Helper/
| | | | | | | ReInvited.java
| | | | | | Persistence/
| | | | | | | Friend_Invited_CRUD.java
| | | | | | | Friend_ReInvited_CRUD.java

| | | | webapp/
| | | | | frontpageWithLogin.jsp
| | | | | frontpageWithoutLogin.jsp
| | | | | update.jsp
| | | | | index.html
| | | | | WEB-INF/
| | | | | | web.xml
| | target/
| | | classes/
| | | maven-status/
| | | test-classes/
| | .classpath
| | .project
| | maven.txt
| | pom.xml
| setup.md

## Dependencies
com.maven_webapp:my-webapp:war:1.0-SNAPSHOT
+- jakarta.servlet:jakarta.servlet-api:jar:5.0.0:provided
+- jakarta.servlet.jsp:jakarta.servlet.jsp-api:jar:3.1.1:provided
+- jakarta.ws.rs:jakarta.ws.rs-api:jar:3.1.0:provided
+- jakarta.servlet.jsp.jstl:jakarta.servlet.jsp.jstl-api:jar:2.0.0:compile
|  \- jakarta.el:jakarta.el-api:jar:4.0.0:compile

+- org.glassfish.web:jakarta.servlet.jsp.jstl:jar:2.0.0:compile
+- org.glassfish.jersey.core:jersey-client:jar:3.1.3:compile
|  +- org.glassfish.jersey.core:jersey-common:jar:3.1.3:compile
|  |  +- jakarta.annotation:jakarta.annotation-api:jar:2.1.1:compile
|  |  \- org.glassfish.hk2:osgi-resource-locator:jar:1.0.3:compile
|  \- jakarta.inject:jakarta.inject-api:jar:2.0.1:compile

+- org.glassfish.jersey.inject:jersey-hk2:jar:3.1.3:compile
|  \- org.glassfish.hk2:hk2-locator:jar:3.0.4:compile
|     +- org.glassfish.hk2.external:aopalliance-repackaged:jar:3.0.4:compile
|     +- org.glassfish.hk2:hk2-api:jar:3.0.4:compile
|     \- org.glassfish.hk2:hk2-utils:jar:3.0.4:compile

+- jakarta.xml.bind:jakarta.xml.bind-api:jar:4.0.0:compile
|  \- jakarta.activation:jakarta.activation-api:jar:2.1.0:compile

+- org.glassfish.jaxb:jaxb-runtime:jar:4.0.4:compile
|  \- org.glassfish.jaxb:jaxb-core:jar:4.0.4:compile
|     +- org.eclipse.angus:angus-activation:jar:2.0.1:runtime
|     +- org.glassfish.jaxb:txw2:jar:4.0.4:compile
|     \- com.sun.istack:istack-commons-runtime:jar:4.1.2:compile

+- io.jsonwebtoken:jjwt-api:jar:0.11.5:compile
+- io.jsonwebtoken:jjwt-impl:jar:0.11.5:runtime
+- io.jsonwebtoken:jjwt-jackson:jar:0.11.5:runtime
|  \- com.fasterxml.jackson.core:jackson-databind:jar:2.12.6.1:compile
|     +- com.fasterxml.jackson.core:jackson-annotations:jar:2.12.6:compile
|     \- com.fasterxml.jackson.core:jackson-core:jar:2.12.6:compile

+- io.kubemq.sdk:kubemq-sdk-Java:jar:2.0.5:compile
|  +- io.grpc:grpc-netty-shaded:jar:1.69.0:compile
|  |  +- io.grpc:grpc-util:jar:1.69.0:runtime
|  |  |  \- org.codehaus.mojo:animal-sniffer-annotations:jar:1.24:runtime
|  |  +- io.grpc:grpc-core:jar:1.69.0:compile
|  |  |  +- com.google.code.gson:gson:jar:2.11.0:compile
|  |  |  \- com.google.android:annotations:jar:4.1.1.4:runtime
|  |  +- com.google.guava:guava:jar:33.3.1-android:compile
|  |  |  +- com.google.guava:failureaccess:jar:1.0.2:compile
|  |  |  +- com.google.guava:listenablefuture:jar:9999.0-empty-to-avoid-conflict-with-guava:compile
|  |  |  +- org.checkerframework:checker-qual:jar:3.43.0:compile
|  |  |  \- com.google.j2objc:j2objc-annotations:jar:3.0.0:compile
|  |  +- com.google.errorprone:error_prone_annotations:jar:2.30.0:compile
|  |  +- io.perfmark:perfmark-api:jar:0.27.0:runtime
|  |  \- io.grpc:grpc-api:jar:1.69.0:compile
|  +- io.grpc:grpc-alts:jar:1.69.0:compile
|  |  +- io.grpc:grpc-auth:jar:1.69.0:compile
|  |  |  \- com.google.auth:google-auth-library-credentials:jar:1.24.1:compile
|  |  +- io.grpc:grpc-context:jar:1.69.0:compile
|  |  +- io.grpc:grpc-grpclb:jar:1.69.0:compile
|  |  |  \- com.google.protobuf:protobuf-java-util:jar:3.25.5:runtime
|  |  +- org.conscrypt:conscrypt-openjdk-uber:jar:2.5.2:compile
|  |  \- com.google.auth:google-auth-library-oauth2-http:jar:1.24.1:compile
|  |     +- com.google.auto.value:auto-value-annotations:jar:1.10.4:compile
|  |     +- com.google.http-client:google-http-client:jar:1.44.2:compile
|  |     |  +- org.apache.httpcomponents:httpclient:jar:4.5.14:compile
|  |     |  |  \- commons-codec:commons-codec:jar:1.11:compile
|  |     |  +- org.apache.httpcomponents:httpcore:jar:4.4.16:compile
|  |     |  +- io.opencensus:opencensus-api:jar:0.31.1:compile
|  |     |  \- io.opencensus:opencensus-contrib-http-util:jar:0.31.1:compile
|  |     \- com.google.http-client:google-http-client-gson:jar:1.44.2:compile
|  +- io.grpc:grpc-protobuf:jar:1.69.0:compile
|  |  +- com.google.code.findbugs:jsr305:jar:3.0.2:compile
|  |  +- com.google.api.grpc:proto-google-common-protos:jar:2.48.0:compile
|  |  \- io.grpc:grpc-protobuf-lite:jar:1.69.0:runtime
|  +- io.grpc:grpc-stub:jar:1.69.0:compile
|  +- com.google.protobuf:protobuf-java:jar:4.28.2:compile
|  +- org.apache.commons:commons-lang3:jar:3.14.0:compile
|  +- ch.qos.logback:logback-classic:jar:1.4.12:compile
|  |  +- ch.qos.logback:logback-core:jar:1.4.12:compile
|  |  \- org.slf4j:slf4j-api:jar:2.0.7:compile
|  \- javax.annotation:javax.annotation-api:jar:1.3.2:compile

+- commons-io:commons-io:jar:2.15.1:compile
\- org.javassist:javassist:jar:3.30.2-GA:compile


## Architecture
### UML

### N-layerd
-

### Diagrams
- Deployment
- Sequence

## Appendix
- war : Application Bundle
- Tomcat: runtime env
    - deploy war to run app in local
- Jetty: testing jsp files
- xml: Extensible Markup Lanugage = standard in industries
    - pom.xml
    - web.xml: defines how servelt behaves
