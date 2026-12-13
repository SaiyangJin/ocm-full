<template>
  <el-card>
    <template #header>
      <div class="flex justify-between items-center">
        <span>{{ title }}</span>
        <el-tag>{{ tag }}</el-tag>
      </div>
    </template>
    <div class="flex justify-around items-center">
      <el-card v-for="item in cards">
        <div class="flex flex-col justify-around items-center w-18 h-18">
          <span class="font-bold text-3xl mb-10">{{ item.num }}</span>
          <span class="text-base font-normal">{{ item.label }}</span>
        </div>
      </el-card>
    </div>
  </el-card>
</template>

<script setup>
const props = defineProps({
  title: String,
  tag: String,
  cards: Array,
});
</script>

<style></style>
