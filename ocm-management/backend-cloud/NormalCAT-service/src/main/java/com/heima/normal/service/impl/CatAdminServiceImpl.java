package com.heima.normal.service.impl;


import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.heima.api.client.AdminClient;
import com.heima.common.domain.dto.AdminDTO;
import com.heima.common.entity.Result;
import com.heima.common.utils.AdminHolder;
import com.heima.common.utils.ConvertUtil;
import com.heima.normal.domain.dto.AdminCatDTO;
import com.heima.normal.entity.CatAdmin;
import com.heima.normal.mapper.CatAdminMapper;
import com.heima.normal.service.ICatAdminService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author computer114514
 * @since 2026-04-12
 */
@Service
@RequiredArgsConstructor
public class CatAdminServiceImpl extends ServiceImpl<CatAdminMapper, CatAdmin> implements ICatAdminService {
    @Resource
    private AdminHolder adminHolder;
    @Resource
    private CatAdminMapper catAdminMapper;
    @Resource
    private ConvertUtil convertUtil;

    private final AdminClient adminClient;



    @Override
    public Result addCat(AdminCatDTO adminCatDTO) {
        String imageUrl = adminCatDTO.getImageUrl();
        String name = adminCatDTO.getName();
        //1,记录下当前管理员,运用feign和转化工具类
        Integer adminId = adminHolder.getAdminId();
        Result admin = adminClient.getAdmin(adminId);
        //object怎么转化为类？
        AdminDTO adminDTO = convertUtil.ObjectJSONToClass(admin.getData(), AdminDTO.class);

        Long curAdmin = adminDTO.getId();
        //2,创建catadmin，并插入数据库
        CatAdmin catAdmin = new CatAdmin();
        //2.5猫id随机生成。低并发就很简单了。
        long now = System.currentTimeMillis();
        String prefix = UUID.randomUUID().toString().replace("-", "").substring(0, 6);
        String catId = prefix + now;
        catAdmin.setCatId(catId);
        catAdmin.setName(name);
        catAdmin.setImageUrl(imageUrl);
        catAdmin.setCreateBy(curAdmin);
        //2.7插入数据库
        catAdminMapper.insert(catAdmin);
        //3,返回
        return Result.success();
    }

    /**
     * 获取随机的猫
     * @return
     */
//    @Override
//    public Result getRandomCat() {
//        //0，查出cat个数。依据这个取中间一位。
//        Long count = catAdminMapper.selectCount(new LambdaQueryWrapper<CatAdmin>().ne(CatAdmin::getIsDeleted, true));
//        if(count==null){
//            return Result.success();
//        }
//        //1,随机生成一位数字0-99.
//        long offset=(long)(Math.random()*count);
//        //2,拼贴limit num 1；偏移num取1位。
//        LambdaQueryWrapper<CatAdmin> last = new LambdaQueryWrapper<CatAdmin>().last("limit " + offset + ",1");
//        CatAdmin catAdmin = getOne(last);
//        //3,不敏感的VO
//        CatAdminVO catAdminVO = BeanUtil.copyProperties(catAdmin, CatAdminVO.class);
//        return Result.success(catAdminVO);
//    }

}
