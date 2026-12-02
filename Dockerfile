# Build file .war bằng Maven & JDK 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copy pom.xml và tải trước dependencies để tận dụng Docker cache
COPY pom.xml .
RUN mvn dependency:go-offline -B || true

# Copy mã nguồn và đóng gói file .war
COPY src ./src
RUN mvn clean package -DskipTests

# Chạy ứng dụng bằng Tomcat 10.1 (Jakarta EE 10) & JRE 21
FROM tomcat:10.1-jdk21-temurin

WORKDIR /usr/local/tomcat

# Xóa các ứng dụng mặc định trong Tomcat
RUN rm -rf webapps/*

# Copy file .war vừa build và đổi tên thành ROOT.war
# ROOT.war sẽ chạy trực tiếp tại domain gốc
COPY --from=build /app/target/*.war webapps/ROOT.war

# Khai báo port mặc định
EXPOSE 8080

# Tự động thay đổi port của Tomcat theo biến $PORT do Render cung cấp (nếu có), sau đó khởi động Tomcat
CMD ["sh", "-c", "sed -i \"s/port=\\\"8080\\\"/port=\\\"${PORT:-8080}\\\"/g\" conf/server.xml && catalina.sh run"]
