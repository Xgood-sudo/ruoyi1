FROM java:8

WORKDIR /usr/local/xnl

ADD ruoyi-admin.jar .

RUN mkdir -p /app/xinnanlou && mkdir /app/xinnanlou/uploadFiles

ENV TZ=Asia/Shanghai

EXPOSE 8086

# 启动 Java 应用
CMD ["java", "-jar", "ruoyi-admin.jar", "--server.port=8086", "--spring.profiles.active=dev"]
