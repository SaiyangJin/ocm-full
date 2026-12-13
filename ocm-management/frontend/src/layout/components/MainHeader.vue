<template>
  <div class="whole-header">
    <div class="header-flex" style="margin-left: 30px">
      <el-icon size="30" class="icon"><Management /></el-icon>
      <div class="text-2xl" style="margin-left: 10px">OCM后台管理系统</div>
      <el-icon class="icon" @click="changeMenuWidth">
        <Fold v-if="menuWidth == '250px'"></Fold>
        <Expand v-else></Expand>
      </el-icon>
    </div>
    <div class="header-flex" style="margin-right: 30px">
      <el-icon size="20" class="icon" @click="fullScreen">
        <FullScreen v-if="!isFullscreen" />
        <Minus v-else />
      </el-icon>

      <el-icon size="20" class="icon" @click="refreshPage"><RefreshRight /></el-icon>

      <el-avatar :size="35" :src="userImageUrl" />
      <el-dropdown @command="handleCommand" class="hover:bg-indigo-700">
        <el-button type="primary">
          {{ user.username }}<el-icon class="el-icon--right"><arrow-down /></el-icon>
        </el-button>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item command="loginOut">退出登录</el-dropdown-item>
            <el-dropdown-item command="changePassword">修改密码</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
  <from-drawer
    ref="fromDrawerRef"
    title="修改密码"
    destory-on-close="false"
    size="50%"
    confirm-text="确认修改"
    @submit="onSubmitted"
  >
    <el-form ref="changeFromRef" :model="changeFrom" :rules="rules">
      <el-form-item prop="oldPassword" label="老密码">
        <el-input v-model="changeFrom.oldPassword"> </el-input>
      </el-form-item>
      <el-form-item prop="newPassword" label="新密码">
        <el-input v-model="changeFrom.newPassword"> </el-input>
      </el-form-item>
      <el-form-item prop="newPasswordAgain" label="再次输入新密码">
        <el-input v-model="changeFrom.newPasswordAgain"> </el-input>
      </el-form-item>
    </el-form>
  </from-drawer>
</template>

<script setup>
import { onMounted, ref } from "vue";
//全屏工具
import { useFullscreen } from "@vueuse/core";
//按钮加载工具。
import { useLayoutStore } from "@/pinia/layout";
//布局全局状态。
import { useUserStore } from "@/pinia/user";

//drawer组件。
import FromDrawer from "@/components/FromDrawer.vue";
//修改密码组件
import { logout, rePassword } from "@/composables/useManager";
import { ExpandIcon } from "#/element-plus/es/components/table-v2/src/components";
import { storeToRefs } from "pinia";
//==========================状态管理==========================
const { changeMenuWidth } = useLayoutStore();

//需要toRef，不然就不是响应式属性了，这点要记住了。
const { menuWidth } = storeToRefs(useLayoutStore());
const { user } = storeToRefs(useUserStore());

const { isFullscreen, toggle } = useFullscreen();
//修改表单

const { changeFromRef, fromDrawerRef, changeFrom, openRePasswordFrom, onSubmitted } = rePassword();
const { loginOutMethod } = logout();

const rules = ref({
  oldPassword: [
    {
      required: true,
      message: "请填写老密码",
      trigger: "blur",
    },
    // {
    //   min: 3,
    //   max: 10,
    //   // message: "请填写密码",
    //   message: "用户名长度不对",
    //   trigger: "blur",
    // },
  ],
  newPassword: [
    {
      required: true,
      message: "请填写新密码",
      trigger: "blur",
    },
  ],
  newPasswordAgain: [
    {
      required: true,
      message: "请再次填写新密码",
      trigger: "blur",
    },
  ],
});
//用户头像
const userImageUrl = ref(user.value.avatar);
//又是value错误？陪伴你一生对吗
//==========================事件==============================
//全屏
const fullScreen = () => {
  toggle();
};
//重载页面
const refreshPage = () => {
  location.reload();
};
//修改密码表单提交

//处理下拉栏。
const handleCommand = (e) => {
  switch (e) {
    case "loginOut":
      loginOutMethod();
      break;
    case "changePassword":
      openRePasswordFrom();
      break;
  }
};
</script>

<style scoped>
@import "tailwindcss";

@layer components {
  .header-flex {
    @apply flex justify-between items-center  h-full gap-3;
  }
  .whole-header {
    @apply flex justify-between items-center bg-indigo-500 text-white fixed left-0 right-0 top-0 gap-5;
    height: 64px;
  }
  .icon {
    @apply hover:cursor-pointer h-full hover:bg-indigo-700;
  }
}
</style>
