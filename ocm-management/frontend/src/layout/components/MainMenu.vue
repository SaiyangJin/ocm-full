<template>
  <div class="el-menu">
    <el-menu
      :default-active="defaultActive"
      @select="hadnleSelect"
      :collapse="menuWidth == '64px'"
      class="border-0"
      :style="{ width: menuWidth }"
      :collapse-transition="false"
      unique-opened
    >
      <template v-for="(item, index) in menus" :key="index">
        <el-sub-menu v-if="item.child && item.child.length > 0" :index="item.menuName">
          <template #title>
            <el-icon><component :is="item.icon"></component></el-icon>
            <span>{{ item.menuName }}</span>
          </template>
          <el-menu-item
            v-for="(item2, index2) in item.child"
            :key="index2"
            :index="item2.frontPath"
          >
            <span>{{ item2.menuName }}</span>
          </el-menu-item>
        </el-sub-menu>
        <el-menu-item v-else :index="item.frontPath">
          <el-icon><component :is="item.icon"></component></el-icon>
          <span>{{ item.menuName }}</span>
        </el-menu-item>
      </template>
    </el-menu>
  </div>
</template>

<script setup>
import { ref } from "vue";
import { onMounted } from "vue";
import { useRouter, useRoute, onBeforeRouteUpdate } from "vue-router";
import { storeToRefs } from "pinia";
import { useLayoutStore } from "@/pinia/layout";

//==========================状态管理==========================
const { menuWidth, menus } = storeToRefs(useLayoutStore());

const router = useRouter();
const route = useRoute();
const defaultActive = ref(route.path);

//==========================事件管理=======================
const hadnleSelect = (e) => {
  router.push(e);
};
onBeforeRouteUpdate((to) => {
  defaultActive.value = to.path;
});
</script>

<style scoped>
@import "tailwindcss";
.el-menu {
  transition: all 0.2s;
  @apply fixed bottom-0 left-0 top-16 shadow-md overflow-y-auto
    overflow-x-hidden;
  /* @apply absolute h-full; */
}
</style>
