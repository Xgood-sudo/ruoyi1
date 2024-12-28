## 新南楼小程序后台管理及小程序接口模块


## 访问路径
http://182.43.228.249:8086/index

# docker 
## 编译命令

``ocker build -t xinnanlou:1.3 .
``
## 启动命令  

``docker run -d -v /app/xinnanlou/uploadFiles:/app/xinnanlou/uploadFiles -v/app/xinnanlou/logs:/home/ruoyi/logs -p 8086:8086 xinnanlou:1.6``

## 停止命令
``docker stop ``