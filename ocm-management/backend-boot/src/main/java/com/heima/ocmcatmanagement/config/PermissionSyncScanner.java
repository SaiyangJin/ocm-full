package com.heima.ocmcatmanagement.config;

import com.heima.ocmcatmanagement.annotate.RequirePermission;
import com.heima.ocmcatmanagement.entity.PermissionEntity;
import com.heima.ocmcatmanagement.service.impl.PermissionService;
import jakarta.annotation.Resource;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;

import static com.heima.ocmcatmanagement.constant.HttpMethodTextConstant.*;
import static com.heima.ocmcatmanagement.constant.PointConstant.COMMA;

//1，继承ApplicationRunner，sb启动完成之后调用run方法。
@Component
class PermissionSyncScanner implements ApplicationRunner{
    //2,拿一个spring容器上下文来，spring大管家，用于获得所有的controller对象什么的。
    @Resource
    private ApplicationContext applicationContext;
    //3,拿一个数据库服务
    @Resource
    private PermissionService permissionService;
    //4,定义run方法。
    @Override
    public void run(ApplicationArguments args) {
        //4.1用上下文对象获取带有restController.class注解的对象（controller类）
        Map<String, Object> beansWithAnnotation = applicationContext.getBeansWithAnnotation(RestController.class);
        //4.2双重for循环，一个循环controller
        ArrayList<PermissionEntity> scanList = new ArrayList<>();
        for (Object controller : beansWithAnnotation.values()) {
            //4.25getClass()获得类图纸，再获得方法们。
            Class<?> aClass = controller.getClass();
            //4.3循环一个类里面的方法。
            Method[] methodsInController = aClass.getDeclaredMethods();
            for (Method method : methodsInController) {
                //4.4检查方法上面有没有我们的RequirePermission注解。
                  if(method.isAnnotationPresent(RequirePermission.class)){

                    //4.5有就获取到注解信息。
                    //4.6获取到code规则名
                    RequirePermission permission = method.getAnnotation(RequirePermission.class);
                    String httpMethod = getHttpMethodHelper(method);
                    String ruleName = permission.ruleName()+COMMA+httpMethod;
                    String desc = permission.desc();
                    int level = permission.level();

                    //4.7获取到请求方法
                    String apiPath = getPathHelper(method, aClass);
                    //4.6创建一个新实体对象
                    PermissionEntity permissionEntity = new PermissionEntity();
                    //4.7调用辅助方法获取请求类型和请求路径。
                    permissionEntity.setApiPath(apiPath);
                    permissionEntity.setDescription(desc);
                    permissionEntity.setRuleName(ruleName);
                    permissionEntity.setHttpMethod(httpMethod);
                    permissionEntity.setPermissionLevel(level);
                    //4.8封装插入临时链表里。
                    scanList.add(permissionEntity);
                }
            }

        }
        //4.9临时链表调用service的数据库方法，插入数据库
        permissionService.syncPermissions(scanList);
    }
    //5,辅助方法。


    public String getPathHelper(Method method,Class<?> aclass){
        RequestMapping requestMapping = aclass.getAnnotation(RequestMapping.class);
        //1,获取类路径。
        String classPath="";
        if (requestMapping!=null&&requestMapping.value().length>0){
            classPath=requestMapping.value()[0];
        }
        //2,获取方法路径。
        String methodPath="";
        String methodRequestMapping = getMappingObject(method);
        if (methodRequestMapping!=null){
            methodPath=methodRequestMapping;
        }


        return classPath+methodPath;
        //3,拼贴成路径
    }
    public String getMappingObject(Method method){
        PostMapping post = method.getAnnotation(PostMapping.class);
        GetMapping get = method.getAnnotation(GetMapping.class);
        DeleteMapping delete = method.getAnnotation(DeleteMapping.class);
        PutMapping put = method.getAnnotation(PutMapping.class);
        if(get!=null){
            return get.value()[0];
        }
        if(post!=null){
            return post.value()[0];
        }
        if(put!=null){
            return put.value()[0];
        }
        return delete.value()[0];
    }
    //2.5获取请求方法。
    public String getHttpMethodHelper(Method method){
        //1,模糊获得注解。
        if (method.isAnnotationPresent(PostMapping.class)) {
            return POST;
        }
        if (method.isAnnotationPresent(GetMapping.class)) {
            return GET;
        }
        if (method.isAnnotationPresent(PutMapping.class)) {
            return PUT;
        }
        if (method.isAnnotationPresent(DeleteMapping.class)) {
            return DELETE;
        }
        return UNKOWN;
    }

}




























