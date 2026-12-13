import { onBeforeRouteUpdate, useRoute } from "vue-router";
import { ref } from "vue";
import { useCookies } from "@vueuse/integrations";
import { router } from "@/router/index";

export const useTapUtils = () => {
  const route = useRoute();
  const cookie = useCookies();
  const activeTab = ref("");
  if (route) {
    activeTab.value = route.path;
  }
  const tabList = ref([
    {
      title: "后台主页",
      path: "/home/homePage",
    },
  ]);
  const handleClose = (command) => {
    if (command == "closeOther") {
      tabList.value = tabList.value.filter(
        (tab) => tab.path === activeTab.value || tab.path === "/",
      );
    } else if (command == "closeAll") {
      tabList.value = tabList.value.filter((tab) => tab.path === "/");
      router.push("/");
    }
    cookie.set("tabList", tabList.value);
  };
  const initTabList = () => {
    const res = cookie.get("tabList");
    if (res) {
      tabList.value = res;
    }
  };
  initTabList();
  const addTab = (newTab) => {
    if (!tabList.value.find((tab) => tab.path == newTab.path)) {
      tabList.value.push({ title: newTab.title, path: newTab.path });
    }
  };
  //切换tab触发的事件。
  const handleTabChange = (tab) => {
    activeTab.value = tab;
    router.push(tab);
  };
  //删除tab触发的事件。
  const handleTabRemove = (tabToDelete) => {
    //判断tab是不是当前激活的
    if (activeTab.value == tabToDelete) {
      //如果是，那就要获取下一个上一个。
      let nextTab;
      tabList.value.forEach((tab, index) => {
        if (tabToDelete == tab.path) {
          nextTab = tabList.value[index + 1] || tabList.value[index - 1];
        }
      });
      handleTabChange(nextTab.path);
      //router也要跳转
    }
    //无论怎么样，都要过滤
    tabList.value = tabList.value.filter((tab) => tab.path != tabToDelete);
  };
  onBeforeRouteUpdate((to) => {
    //添加标签。
    addTab({
      title: to.meta.name,
      path: to.path,
    });
    //保存tablist到cookie.
    cookie.set("tabList", tabList.value);
    //点亮标签
    activeTab.value = to.path;
  });
  //清除tablist
  const clearTabList = () => {
    tabList.value = [
      {
        title: "后台主页",
        path: "/",
      },
    ];
  };
  return {
    activeTab,
    tabList,
    handleClose,
    initTabList,
    handleTabRemove,
    handleTabChange,
    addTab,
    clearTabList,
  };
};
