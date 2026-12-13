<template>
  <div class="flex items-center justify-between">
    <el-icon :size="20" v-if="modelValue" style="margin: 5px">
      <component :is="modelValue"></component>
    </el-icon>
    <el-select
      :modelValue="props.modelValue"
      placeholder="选择图标"
      style="width: 210px"
      @change="handleChange"
    >
      <el-option v-for="item in icons" :key="item" :label="item" :value="item">
        <div class="flex items-center justify-between">
          <div class="iconLeft">
            <el-icon>
              <component :is="item"></component>
            </el-icon>
          </div>
          <div class="iconRight">{{ item }}</div>
        </div>
      </el-option>
    </el-select>
  </div>
</template>

<script setup>
import * as iconList from "@element-plus/icons-vue";

const emit = defineEmits(["update:modelValue"]);
const props = defineProps({
  modelValue: String,
});

const icons = Object.keys(iconList);

const handleChange = (e) => {
  console.log("e", e);
  emit("update:modelValue", e);
};
</script>
