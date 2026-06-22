# 1. 告訴雲端電腦：請幫我準備一台裝有 Java 25 的乾淨環境
FROM eclipse-temurin:25-jdk

# 2. 在雲端電腦裡建立一個工作資料夾
WORKDIR /app

# 3. 把你 GitHub 上的所有程式碼複製進雲端電腦
COPY . .

# 4. 賦予權限並執行打包指令
RUN chmod +x mvnw
RUN ./mvnw clean package -DskipTests

# 5. 開放 8080 端口，並啟動打包好的 jar 檔
EXPOSE 8080
CMD java -jar target/*.jar