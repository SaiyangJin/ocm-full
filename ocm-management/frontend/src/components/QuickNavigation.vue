<template>
  <el-row :gutter="25">
    <template v-if="navList.length > 0">
      <el-col :span="3" v-for="(item, index) in navList" :key="index">
        <el-card class="h-30 cursor-pointer" shadow="hover" @click="handleClick(item.path)">
          <div class="flex flex-col justify-around items-center h-full w-full">
            <el-icon :size="32" :class="item.color">
              <component :is="item.icon"></component>
            </el-icon>
            <span class="font-normal text-sm align-middle">{{ item.name }}</span>
          </div>
        </el-card>
      </el-col>
    </template>
    <!-- <template v-else>
      <el-col :span="6" :offset="0" v-for="i in 4" :key="i">
        <el-skeleton>
          <template #template>
            <el-card class="el-card-header" shadow="hover">
              <template #header>
                <div class="flex justify-between items-center">
                  <el-skeleton-item style="width: 50%"></el-skeleton-item>
                  <el-skeleton-item style="width: 10%"></el-skeleton-item>
                </div>
              </template>
              <div class="flex items-center h-17">
                <el-skeleton-item style="width: 50%" variant="h3"></el-skeleton-item>
              </div>

              <el-divider></el-divider>
              <div class="flex justify-between items-center font-normal text-gray-600">
                <el-skeleton-item style="width: 30%"></el-skeleton-item>
                <el-skeleton-item style="width: 30%"></el-skeleton-item>
                <el-skeleton-item style="width: 20%"></el-skeleton-item>
              </div>
            </el-card>
          </template>
        </el-skeleton>
      </el-col>
    </template> -->
  </el-row>
</template>

<!-- //114514 -->
<script setup>
import { useRouter } from "vue-router";
const navList = [
  {
    name: "普通猫",
    path: "/cat/catList",
    icon: "help",
    color: "text-orange-500",
  },
  {
    name: "稀有猫",
    path: "/cat/rareCatList",
    icon: "help",
    color: "text-purple-500",
  },
  {
    name: "普通用户",
    path: "/user/userList",
    icon: "user",
    color: "text-blue-500",
  },
  {
    name: "普通管理员",
    path: "/admin/adminList",
    icon: "UserFilled",
    color: "text-red-500",
  },
  {
    name: "控制台",
    path: "/home/dashBoard",
    icon: "view",
    color: "text-green-500",
  },
  {
    name: "管理员日志",
    path: "/log/adminLog",
    icon: "List",
    color: "text-indigo-500",
  },
  {
    name: "用户日志",
    path: "/log/userLog",
    icon: "List",
    color: "text-cyan-500",
  },
  {
    name: "主题设置",
    path: "/system/theme",
    icon: "Setting",
    color: "text-gray-600",
  },
];
const router = useRouter();
const handleClick = (path) => {
  router.push(path);
};
</script>

<style>
@import "tailwindcss";
.el-card-header {
  @apply h-65 p-3;
}
</style>
