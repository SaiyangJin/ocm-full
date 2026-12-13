import { createRouter, createWebHashHistory } from "vue-router";

import NotFound from "@/pages/NotFound.vue";
import DashBoard from "@/MainArea/DashBoard.vue";
import login from "@/pages/Login.vue";
import home from "@/layout/Home.vue";
import CatList from "@/MainArea/CatList.vue";
import RareCatList from "@/MainArea/RareCatList.vue";
import NormalUserManage from "@/MainArea/NormalUserManage.vue";
import AdminLog from "@/MainArea/AdminLog.vue";
import UserLog from "@/MainArea/UserLog.vue";
import SystemTheme from "@/MainArea/SystemTheme.vue";
import NormalAdmin from "@/MainArea/AdminManage/NormalAdmin.vue";
import ImageClass from "@/MainArea/ImageClass.vue";
import List from "@/MainArea/notice/List.vue";
import MenuList from "@/MainArea/access/MenuList.vue";
import RoleList from "@/MainArea/role/RoleList.vue";
import HomePage from "@/MainArea/homePage/HomePage.vue";
const routes = [
  {
    path: "/:pathMatch(.*)*",
    component: NotFound,
    name: "NotFound",
    meta: {
      name: "404",
    },
  },
  {
    path: "/",
    name: "admin",
    redirect: "/home/homePage",
    component: home,
    meta: {
      name: "主页",
    },
    children: [
      {
        path: "/home/homePage",
        name: "/home/homePage",
        component: HomePage,
        meta: {
          name: "首页",
        },
      },
    ],
  },
  {
    path: "/login",
    component: login,
    name: "login",
    meta: {
      name: "登录页",
    },
  },
];
const asyncRoutes = [
  {
    path: "/home/dashBoard",
    name: "/home/dashBoard",
    component: DashBoard,
    meta: {
      name: "控制台",
    },
  },
  {
    path: "/cat/catList",
    component: CatList,
    name: "/cat/catList",
    meta: {
      name: "普通CAT管理",
    },
  },
  {
    path: "/cat/rareCatList",
    name: "/cat/rareCatList",
    component: RareCatList,
    meta: {
      name: "稀有CAT管理",
    },
  },
  {
    path: "/user/userList",
    name: "/user/userList",
    component: NormalUserManage,
    meta: {
      name: "普通用户管理",
    },
  },
  {
    path: "/admin/adminList",
    name: "/admin/adminList",
    component: NormalAdmin,
    meta: {
      name: "普通管理员管理",
    },
  },
  {
    path: "/log/adminLog",
    name: "/log/adminLog",
    component: AdminLog,
    meta: {
      name: "管理员操作日志",
    },
  },
  {
    path: "/log/userLog",
    name: "/log/userLog",
    component: UserLog,
    meta: {
      name: "用户操作日志",
    },
  },
  {
    path: "/system/theme",
    name: "/system/theme",
    component: SystemTheme,
    meta: {
      name: "主题设置",
    },
  },
  {
    path: "/other/image",
    name: "/other/image",
    component: ImageClass,
    meta: {
      name: "图库管理",
    },
  },
  {
    path: "/other/notice",
    name: "/other/notice",
    component: List,
    meta: {
      name: "公告列表",
    },
  },
  {
    path: "/other/menu",
    name: "/other/menu",
    component: MenuList,
    meta: {
      name: "菜单列表",
    },
  },
  {
    path: "/admin/role",
    name: "/admin/role",
    component: RoleList,
    meta: {
      name: "角色管理",
    },
  },
];

export const router = createRouter({
  history: createWebHashHistory(),
  routes,
});
export const addRoutes = (menus) => {
  let hasNewRoute = false;
  //添加路由。
  const addRoutesByMenus = (menus) => {
    menus.forEach((menu) => {
      let item = asyncRoutes.find((route) => route.path == menu.frontPath);
      //如果async路由里有，而且没有注册，就注册
      if (item && !router.hasRoute(item.name)) {
        router.addRoute("admin", item);
        //如果menu还有孩子，那孩子也加入。
        hasNewRoute = true;
      }
      if (menu.child && menu.child.length > 0) {
        addRoutesByMenus(menu.child);
      }
    });
  };
  addRoutesByMenus(menus);
  return hasNewRoute;
};
