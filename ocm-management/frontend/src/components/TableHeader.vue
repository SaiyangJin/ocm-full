<template>
  <div class="flex justify-between items-center">
    <el-button type="success" size="default" @click="emit('add')"> 新增 </el-button>
    <el-tooltip effect="dark" content="刷新列表" placement="top">
      <el-button type="text" size="large" @click="emit('refresh')">
        <el-icon :size="24"><Refresh /></el-icon>
      </el-button>
    </el-tooltip>
  </div>
</template>

<script setup>
const emit = defineEmits(["add", "refresh"]);
</script>
