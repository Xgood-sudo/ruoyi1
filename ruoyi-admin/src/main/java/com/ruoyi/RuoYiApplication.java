package com.ruoyi;

import cn.hutool.core.util.StrUtil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * 启动程序
 * 
 * @author ruoyi
 * <ul>
 *     <li>swagger地址</li>
 *     <li>2的访问地址是 ： <a href='http://127.0.0.1:10007/swagger-ui.html'>swagger2</a></li>
 *     <li>3的访问地址是： <a href='http://127.0.0.1:10007/swagger-ui/index.html'>swagger3</a></li>
 * </ul>
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class },
        scanBasePackages = {"com.ruoyi", "com.neuhis"}) //修改：controller扫描包路径
public class RuoYiApplication
{
    public static void main(String[] args) throws UnknownHostException {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        ConfigurableApplicationContext run = SpringApplication.run(RuoYiApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  若依启动成功   ლ(´ڡ`ლ)ﾞ  \n" +
                " .-------.       ____     __        \n" +
                " |  _ _   \\      \\   \\   /  /    \n" +
                " | ( ' )  |       \\  _. /  '       \n" +
                " |(_ o _) /        _( )_ .'         \n" +
                " | (_,_).' __  ___(_ o _)'          \n" +
                " |  |\\ \\  |  ||   |(_,_)'         \n" +
                " |  | \\ `'   /|   `-'  /           \n" +
                " |  |  \\    /  \\      /           \n" +
                " ''-'   `'-'    `-..-'              ");
        Environment env = run.getEnvironment();
        String ip = InetAddress.getLocalHost().getHostAddress();
        String port = env.getProperty("server.port");
        String path = StrUtil.blankToDefault(env.getProperty("server.servlet.context-path"), "") + "/swagger-ui/index.html";
        String active = env.getProperty("spring.profiles.active");

        System.err.println("\n----------------------------------------------------------\n\t" +
                "Application roc-order is running! Access URLs:\n\t" +
                "Active: \t\t" + active + "/\n\t" +
                "Local: \t\thttp://localhost:" + port + path + "\n\t" +
                "External: \thttp://" + ip + ":" + port + path + "\n\t" +
                "----------------------------------------------------------");
        System.out.println("***************his-ruoyi运维工具 启动成功*****************\n");
    }
}