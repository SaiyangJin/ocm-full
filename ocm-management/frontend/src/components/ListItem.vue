<template>
  <div class="list-aside" :class="{ active: active }">
    <span style="margin-left: 10px"><slot></slot></span>
    <div>
      <el-button @click="emit('edit')" text type="primary" size="small" class="ml-auto px-1"
        ><el-icon :size="12"><Edit /></el-icon
      ></el-button>
      <el-popconfirm
        title="确定删除?"
        confirmButtonText="确定"
        cancelButtonText="取消"
        confirmButtonType="primary"
        cancelButtonType="text"
        icon="el-icon-question"
        iconColor="#f90"
        @confirm="emit('delete')"
      >
        <template #reference>
          <el-button text type="primary" size="small" class="ml-auto px-1">
            <el-icon :size="12"><Close /></el-icon
          ></el-button>
        </template>
      </el-popconfirm>
    </div>
  </div>
</template>

<script setup>
const emit = defineEmits(["edit", "delete"]);
defineProps({
  active: {
    type: Boolean,
    default: false,
  },
});
</script>

<style scoped>
@import "tailwindcss";
.list-aside {
  @apply flex items-center h-12 justify-between
  border-b-2 border-b-gray-200 cursor-pointer;
}
.list-aside:hover {
  background-color: #f0f8ff;
}
.active {
  background-color: #f0f8ff;
}
</style>
