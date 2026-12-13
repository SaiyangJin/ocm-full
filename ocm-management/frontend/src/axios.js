//导入axios
import axios from "axios";
import { useCookies } from "@vueuse/integrations/useCookies";
import { ElMessage } from "element-plus";
import { router } from "./router";
//以axios创建axios实例
const service = axios.create({
  // baseURL: "http://ceshi13.dishait.cn",
  // baseURL: "api",
});
//响应拦截器。拦截data，统一返回错误
service.interceptors.response.use(
  (response) => {
    const { code, msg, data } = response.data;
    if (code == 200) {
      return data;
    } else if (code == 401) {
      ElMessage.error(msg || "错误,用户认证失败!");
      router.push("/login");
      //Promise好像是个处理异步操作的对象，对象.reject代表在主动终端程序，中断原因是new Error（主动抛异常属于是，catch能抓到）
      return Promise.reject(new Error("用户认证失败"));
    } else {
      ElMessage.error("错误 " + msg || "状态错误");
      //Promise好像是个处理异步操作的对象，对象.reject代表在主动终端程序，中断原因是new Error
      return Promise.reject(new Error(msg || "请求错误"));
    }
  },
  // 这边的error不是业务错误，是网络错误。
  (error) => {
    console.log("拦截器拦截错误", error);
    ElMessage.error("错误 " + error);
    return Promise.reject(error);
  },
);
service.interceptors.request.use(
  (config) => {
    const cookie = useCookies();
    const token = cookie.get("token");
    config.headers["token"] = token;
    //修改了config，要返回回去
    return config;
  },
  (error) => {
    ElMessage.error("错误! ", error);
  },
);

export default service;
