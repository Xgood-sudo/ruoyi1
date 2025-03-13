#!/bin/bash
echo '================>停止服务开始..........'
APP_NAME=ruoyi-admin-neuhisutools-1.0.0.jar
PID=$(ps -ef|grep $APP_NAME|grep -v grep|awk '{print $2}')
if [ "$PID" != "" ]; then
	echo '================>停止服务结束..........'
	kill -9 ${PID}
	sleep 3s
fi

