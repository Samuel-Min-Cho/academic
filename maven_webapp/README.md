# Maven Web App 

- Simple webapp project to test and learn java fullstack env. 
    - The project should contain at least three different features (microservices), FrontEnd, Search, and Invite. 
    - The project should have its own database (mysql) in order to store/fetch/update user information from it. 

- There are 3 different projects designed to serve the same goal described above. Below describes briefly about how each project approaches to achieve it.  

1) SpringBoot_maven 
    - Local maven webapp using Springboot framework. 
    - No IDE support. Plain maven project with dockerfile and pom.xml files for each microservice project.  
2) Maven on GCP 
    - Designed to deploy each maven java web project (.war) on Google Cloud Platform via Kubernetes. 
    - It is the step after of the project 2 in below. It transformes the local project to cloud based project by deploying it on GCP. 
3) Maven_webapp_local 
    - Initial local projects running in localhost. 
    - Apache netbean IDE support for creating the webapp project.  
    - One step before deploying on GCP. 

## Config: 
    - org.springframework.boot : springbook framework config 
    - Jakarta.xml.bind: XML Marshalling 
    - io.jsonwebtoken: jwt verification & authentication 
        - Project doesn't have the databae for the actual user verification/authentication. Instead, it uses the java data obj.
    - jakarta.servlet : to create java web servlet
    - org.apache.tomcat.embed : middleware which runs the .war package 
    - com.mysql : mysql server connection 

## Design 
1) Mono = monolithic
    - Running all the features within a single maven project. 
    - Couldn't debug each feature -> transformed into microservices 
        
2) service = mircroservices   
    - Transformed each features into separate mavne projects. 
    - Each project includes its own pom.xml and dockerfile. 
    - Parent pom.xml configures the versions of dependencies in order to sync throughout the projects. 
    - All the microservices are then orchastrated via docker-compose.yml file

### Diagrams
1) ER Diagram 
![Alt text](diagrams/er.png)

2) Sequence Diagram
![Alt text](diagrams/sequence.png)

3) Component Diagram
![Alt text](diagrams/component.png)


