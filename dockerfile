FROM eclipse-temurin:25-jre
WORKDIR /opt
COPY ./app/build/distributions/app.tar app.tar
RUN tar -xvf app.tar
EXPOSE 7070
WORKDIR /opt/app/bin
ENTRYPOINT ["/opt/app/bin/app"]

