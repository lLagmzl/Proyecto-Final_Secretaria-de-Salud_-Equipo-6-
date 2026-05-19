FROM tomcat:10.1-jdk17

# Elimina apps default
RUN rm -rf /usr/local/tomcat/webapps/*

# Copia el WAR
COPY target/SecretariaSalud.war /usr/local/tomcat/webapps/ROOT.war

EXPOSE 8080