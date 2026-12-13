import { defineStore } from "pinia";
import { ref } from "vue";

export const useUserStore = defineStore(
  "auth",
  () => {
    //属性
    const user = ref({});
    //是否已经获取信息。
    let hasGetInfo = false;

    //方法
    const saveUser = (newUser) => {
      user.value = newUser;
    };
    const removeUser = () => {
      user.value = {};
    };
    const changeHasGetInfo = () => {
      hasGetInfo = hasGetInfo ? false : true;
    };

    //记得返回
    return { user, hasGetInfo, saveUser, removeUser, changeHasGetInfo };
  },
  {
    persist: true,
  },
);
