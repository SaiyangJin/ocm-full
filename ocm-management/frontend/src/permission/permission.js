import { addRoutes, router } from "@/router/index";
import { getTokenFromCookie, removeTokenFromCookie } from "@/utils/auth";
import { startNProgress, endNProgress } from "@/utils/nprogress";
import { checkTokenApi } from "@/api/login";
import { ElMessage } from "#/element-plus/es";
import { useLayoutStore } from "@/pinia/layout";
import { storeToRefs } from "pinia";
//路由守卫，全局路由拦截器。

import { useUserStore } from "@/pinia/user";

router.beforeEach(async (to) => {
  let hasNewRoute = false;
  //-1,发一次请求，检查token状态。
  const layoutStore = useLayoutStore();
  const { menus } = storeToRefs(useLayoutStore());
  //0,开启加载条
  startNProgress();

  //1,获得token
  const token = getTokenFromCookie();

  //2,定制白名单。
  const whiteList = ["/login"];
  //3,如果在白名单---->有token,返回刚刚来的界面
  if (!whiteList.includes(to.path)) {
    //4,如果不在白名单，就检查token，有就放心，没有就去登录页。
    try {
      await checkTokenApi();
    } catch (e) {
      const pagaName = "登录页 -O.C.M管理系统";
      document.title = pagaName;
      //清楚token
      removeTokenFromCookie();
      return {
        path: "/login",
        query: {
          redirect: to.fullPath,
        },
      };
    }
  }
  //设置当前页面标题。

  if (token && !useUserStore().hasGetInfo) {
    //1.5如果用户登录了，把登录信息保存到pinia中。添加路由

    await layoutStore.getInfoMethod();
    hasNewRoute = addRoutes(menus.value);
    useUserStore().changeHasGetInfo();
  }
  const pagaName = to.meta.name + "-O.C.M管理系统";
  document.title = pagaName;

  return hasNewRoute ? to.fullPath : null;
});
router.afterEach(() => {
  endNProgress();
});
