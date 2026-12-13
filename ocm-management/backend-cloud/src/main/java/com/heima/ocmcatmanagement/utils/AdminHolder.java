package com.heima.ocmcatmanagement.utils;

import cn.hutool.core.bean.BeanUtil;
import com.heima.ocmcatmanagement.domain.dto.AdminDTO;
import com.heima.ocmcatmanagement.entity.Admin;
import org.springframework.stereotype.Component;

@Component
public class AdminHolder {
    //更强大的InhertiableThreadLocal()-----》实现父子线程数据的传递,new出来一个ThreadLocal(线程局部变量);
    //private final static ThreadLocal<Admin> threadLocal=new InheritableThreadLocal<>();
    //基础threadLocal()不能实现父子线程的数据共享。

    //final static防修改，这是为了并发安全。
    private final static ThreadLocal<AdminDTO> threadLocal=new ThreadLocal<>();
    //threadlocal创建的时候，会自动返回当前线程的线程局部变量的副本。

    /**
     * 保存管理员到threadLocal
     */
    public boolean saveAdminDTO(Admin admin){
        AdminDTO adminDTO = BeanUtil.copyProperties(admin, AdminDTO.class);
        //指定泛型就可以存储泛型诶。
        try {
            threadLocal.set(adminDTO);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 到threadLocal获取管理员
     */
    public AdminDTO getAdminDTO(){

        //指定泛型就可以存储泛型诶。
        return threadLocal.get();

    }

    /**
     * 到threadLocal清除当前管理员信息.
     */
    public boolean removeAdminDTO(){
        //指定泛型就可以存储泛型诶。
        try {
            threadLocal.remove();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
//    /**
//     * 判断有没有这个admin存储，没有说明未登录，有说明已经登录。
//     */
//    public boolean haveAdmin(){
//        //指定泛型就可以存储泛型诶。
//        Admin admin = getAdmin();
//        if(admin==null){
//            return false;
//        }
//        return true;
//    }

}
