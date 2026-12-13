import { defineStore } from "pinia";
import { ref } from "vue";
import { getInfo } from "@/api/menu";
import { useRulesStore } from "@/pinia/rules";
import { clear } from "#/idb-keyval/dist";

export const useLayoutStore = defineStore("layout", () => {
  //侧边栏折叠属性。
  const menuWidth = ref("250px");
  const menus = ref([]);
  //改变MenuWdith
  const changeMenuWidth = () => {
    menuWidth.value = menuWidth.value == "250px" ? "64px" : "250px";
  };
  const getInfoMethod = async () => {
    const rulesStore = useRulesStore();
    const res = await getInfo();
    //保存菜单信息。
    menus.value = res.menus;
    //保存rules信息。
    rulesStore.setRules(res.ruleNames);
  };
  const clearMenu = () => {
    menus.value = [];
  };
  return { menuWidth, menus, changeMenuWidth, getInfoMethod, clearMenu };
});
