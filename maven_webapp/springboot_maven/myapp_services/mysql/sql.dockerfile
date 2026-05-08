# official MySQL image
FROM mysql:5.7

# root pwd & db
ENV MYSQL_ROOT_PASSWORD=student
ENV MYSQL_DATABASE=LMS

# INIT
COPY init.sql /docker-entrypoint-initdb.d/

# Port config
EXPOSE 3306

