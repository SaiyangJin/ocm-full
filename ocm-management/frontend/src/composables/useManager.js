import { ref } from "vue";

import { changePasswordApi, logoutApi } from "@/api/login";
import { router } from "@/router";
import { ElMessage } from "#/element-plus/es";
import { removeTokenFromCookie } from "@/utils/auth";
import { useUserStore } from "@/pinia/user";
import { useRulesStore } from "@/pinia/rules";
import { useLayoutStore } from "@/pinia/layout";
import { useTapUtils } from "@/utils/tapUtils";
import { useCookies } from "@vueuse/integrations";

//这个文件是点击头像之后，弹出的功能(退出登录，修改密码)
export function rePassword() {
  const { loginOutMethod } = logout();
  const changeFromRef = ref(null);
  const fromDrawerRef = ref(null);
  const changeFrom = ref({
    oldPassword: "",
    newPassword: "",
    newPasswordAgain: "",
  });
  const openRePasswordFrom = () => {
    fromDrawerRef.value.open();
  };


  const onSubmitted = async () => {
    try {
      if (!changeFromRef.value?.validate) {
        console.error('[rePassword] 表单实例未就绪或已销毁');
        return;
      }

      await changeFromRef.value.validate();

      await changePasswordApi(
        changeFrom.value.oldPassword,
        changeFrom.value.newPassword,
        changeFrom.value.newPasswordAgain,
      );

      await loginOutMethod();
    } catch (e) {
      // ElementPlus 表单验证失败会抛出 false，避免误报
      if (e !== false) {
        ElMessage.error("修改密码或退出失败");
      }
    }
  };

  return { changeFromRef, fromDrawerRef, changeFrom, openRePasswordFrom, onSubmitted };
}



export function logout() {
  const tabUtils = useTapUtils();

  const loginOutMethod = async () => {
    try {
      await logoutApi();
    } catch (e) {
      console.warn("登出接口异常，继续执行本地清理", e);
    }

    // 先跳转，避免路由守卫在状态清空后误触发 getInfoMethod
    router.push("/login");

    // 跳转后再清理
    tabUtils.clearTabList();
    removeTokenFromCookie();

    const userStore = useUserStore();
    const rulesStore = useRulesStore();
    const layoutStore = useLayoutStore();

    userStore.removeUser();
    rulesStore.removeRules();
    layoutStore.clearMenu();
    userStore.changeHasGetInfo();

    ElMessage.success("退出成功");
  };

  return { loginOutMethod };
}
