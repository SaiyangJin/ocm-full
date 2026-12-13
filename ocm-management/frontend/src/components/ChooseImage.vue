<template>
  <div class="border" @click="open">
    <el-icon :size="25">
      <plus />
    </el-icon>
  </div>
  <el-dialog
    title="上传图片"
    v-model="dialogVisibility"
    width="75%"
    class="dialog overflow-hidden"
    top="5vh"
  >
    <el-card>
      <div>
        <el-container style="height: calc(100vh - 210px)">
          <el-header class="border-b-2 border-b-gray-200">
            <el-button type="primary" size="default" @click="createCategory"
              >添加图库分类</el-button
            >
            <el-button type="success" size="default" @click="addImage">添加图片</el-button>
          </el-header>
          <el-container>
            <image-left ref="imageLeft" @loadMainData="loadMainData"></image-left>
            <image-main ref="imageRight" @choose="handleImageChoose"></image-main>
          </el-container>
        </el-container>
      </div>
    </el-card>
    <template #footer>
      <span>
        <el-button @click="dialogVisibility = false">取消</el-button>
        <el-button type="primary" @click="handleConfirm">确认</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup>
import { onMounted, ref } from "vue";
import ImageLeft from "@/components/ListAside.vue";
import ImageMain from "@/components/ListMain.vue";
import { ElMessage } from "#/element-plus/es";

defineProps({
  modelValue: {
    type: [String, Array],
    default: "",
  },
});
const emit = defineEmits(["update:modelValue"]);

const open = () => {
  dialogVisibility.value = true;
};
const close = () => {
  dialogVisibility.value = false;
};
const dialogVisibility = ref(false);

const imageLeft = ref(null);

const createCategory = () => {
  imageLeft.value.handleCreate();
};

const imageRight = ref(null);

const loadMainData = async (id) => {
  //加载右边图库的data
  await imageRight.value.getData(id);
};

// onMounted(() => {
//   createCategory();
// });
const addImage = () => {
  imageRight.value.openUploadDrawer();
};
const urls = ref([]);

const handleImageChoose = (items) => {
  urls.value = items.map((o) => o.url);
  emit("update:modelValue", urls.value[0]);
};
const handleConfirm = () => {
  ElMessage.success("添加成功");
  close();
};
</script>

<style scoped>
@import "tailwindcss";
.border {
  @apply cursor-pointer h-25 w-25 flex justify-center items-center bg-gray-100 hover:bg-gray-300 rounded-lg border-2 border-gray-200;
}
.dialog {
  height: 40vh;
}
</style>
