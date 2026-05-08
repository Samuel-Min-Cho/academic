#! /bin/bash

# dirs 
modules=("service-frontend" "service-invite" "service-reinvite" "service-search")
services=("frontend" "invite" "reinvite" "search")

# Base package path
src_path="src/main/java/myapp"
resource_path="src/main/resources"
base_port=8081

for module in "${modules[@]}"; do 
    modules="${modules[$i]}"
    service="${services[$i]}"

    mkdir -p "$module/$src_path" "$module/$resource_path" 
    
    CLASS_NAME="$(tr '[:lower:]' '[:upper:]' <<< ${service:0:1})${service:1}Application"

    # java/myapp/
    touch "$module/$src_path/pom.xml"
    touch "$module/$src_path/${service}Application.java"

    # dynamic port 
    port=$((base_port + i))

    # resource/application.properties
    cat <<EOF > "$module/$resource_path/application.properties"
spring.application.name=$module
server.port=$port

spring.datasource.url=jdbc:mysql://localhost:3306/${service}db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=rootpassword
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

kubemq.address=localhost:50000
EOF

done
