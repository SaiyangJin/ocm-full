#依靠JRE17镜像：JRE17是这个项目的java运行环境，有了这个jre，SpringBoot项目才能运行
FROM library/eclipse-temurin:17.0.20_8-jre-ubi10-minimal

#设置工作目录是/app,工作目录就是后面的文件操作都会在/app总文件夹下，结构更加清楚，推荐写
WORKDIR /app

#把当前目录下的jar包拷贝到容器里面
#第一个参数是相对于docker-compose.yml下的context的，没有docker-compose默认为当前目录
#有docker-compose必须相对于docker-compose里配置的context
COPY OCM-backend/target/*.jar /app/app.jar

#这个端口只起到一个契约作用，告诉开发者默认他应该在哪个端口，但并不指定端口
#他没有"用"，只是个标签，写给人看的，告诉别人这个应用默认应该跑在8080
EXPOSE 8080

#设置入口，执行jar包
ENTRYPOINT ["java","-jar","/app/app.jar"]