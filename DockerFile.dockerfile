FROM tomcat:10.1-jdk21

LABEL project="WebChat Application" \
      version="1.0.0"

WORKDIR /usr/local/tomcat/webapps

ADD target/webchat-app.war .

EXPOSE 8080

CMD ["catalina.sh", "run"]