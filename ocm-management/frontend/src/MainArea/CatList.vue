<template>
  <div>
    <el-button @Click="CustomAdd" v-permission="'addCat,Post'">自定义添加</el-button>
    <el-button @Click="AddByThird" v-permission="'addCat,Post'">第三方添加</el-button>

    <el-dialog v-model="showCustomForm" title="自定义添加"></el-dialog>
    <el-dialog v-model="showThirdForm" title="第三方添加">
      <CatFetch @confirm="confirmSaveCat"></CatFetch>
    </el-dialog>
  </div>
</template>
<script setup>
import { ElMessage } from "#/element-plus/es";
import { saveCat } from "@/api/cat";
import CatFetch from "@/components/CatFetch.vue";
import { ref } from "vue";
const showCustomForm = ref(false);
const showThirdForm = ref(false);

const CustomAdd = () => {
  showCustomForm.value = true;
};
const AddByThird = () => {
  showThirdForm.value = true;
};
//确认保持猫调用的方法。
const confirmSaveCat = async (saveInfo) => {
  try {
    await saveCat(saveInfo);
    ElMessage.success("添加成功");
  } catch (e) {
    ElMessage.error("添加失败");
  }
  // } finally {
  //   showThirdForm.value = false;
  // }
};
</script>
