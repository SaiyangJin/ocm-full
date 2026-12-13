package com.heima.ocmcatmanagement.controller;

import com.heima.ocmcatmanagement.entity.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

import static com.heima.ocmcatmanagement.constant.FileUploadConstant.UNCORRECT_FILE_MESSAGE;

@RequestMapping("/upload")
@RestController
public class UploadController {
    @PostMapping("/image")
    public Result imageUpload(@RequestParam("img") MultipartFile file){
        //1,确定前端图片目录
        String address="C:\\Users\\30580\\Desktop\\项目\\电子猫猫后台管理\\电子猫后台Vue\\OnlineCatManage\\public";
        //2,验证上传
        if(file.isEmpty()){
            //被耍了
            return Result.error(UNCORRECT_FILE_MESSAGE);
        }
        try{
            //目录存在吗？
            File dir = new File(address);
            if(!dir.exists()){
                dir.mkdirs();
            }
            //目录存在,创建文件名
            String fileName =System.currentTimeMillis() +"_" + file.getOriginalFilename()   ;
            //根据新文件名，创建鲜目录
            File newFile = new File(address + File.separator+ fileName);
            file.transferTo(newFile);

            return Result.success();
        } catch (Exception e) {
            return Result.error("上传文件失败,请联系更高级的管理员");
        }

    }
}
