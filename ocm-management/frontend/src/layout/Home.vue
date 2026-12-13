<template>
  <el-container>
    <el-header class="z-1000"><MainHeader></MainHeader></el-header>
    <el-container>
      <el-aside :width="menuWidth">
        <MainMenu> </MainMenu>
      </el-aside>
      <el-main>
        <TopTabs></TopTabs>
        <div class="overflow-hidden">
          <router-view v-slot="{ Component }">
            <transition name="fade">
              <keep-alive :max="10">
                <component :is="Component"></component>
              </keep-alive>
            </transition>
          </router-view>
        </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import TopTabs from "./components/TopTabs.vue";
import MainHeader from "./components/MainHeader.vue";
import DashBoard from "@/MainArea/DashBoard.vue";
import MainMenu from "./components/MainMenu.vue";

import { useLayoutStore } from "@/pinia/layout";

import { storeToRefs } from "pinia";
//==========================状态管理==========================
const { changeMenuWidth } = useLayoutStore();
//需要toRef，不然就不是响应式属性了，这点要记住了。
const { menuWidth } = storeToRefs(useLayoutStore());
</script>

<style scoped>
.el-aside {
  transition: all 0.1s;
}
</style>
