<template>
  <el-card>
    <div>
      <el-container style="height: calc(100vh - 210px)">
        <el-header class="border-b-2 border-b-gray-200">
          <el-button type="primary" size="default" @click="createCategory">添加图库分类</el-button>
          <el-button type="success" size="default" @click="addImage">添加图片</el-button>
        </el-header>
        <el-container>
          <image-left ref="imageLeft" @loadMainData="loadMainData"></image-left>
          <image-main ref="imageRight"></image-main>
        </el-container>
      </el-container>
    </div>
  </el-card>
</template>

<script setup>
import { onMounted, ref } from "vue";
import ImageLeft from "@/components/ListAside.vue";
import ImageMain from "@/components/ListMain.vue";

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
</script>

<style scoped></style>
