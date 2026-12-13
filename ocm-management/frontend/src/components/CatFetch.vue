<template>
  <div class="bigbox">
    <div class="img">
      <CatFetchImg :key="count" @saveCatUrl="saveCatUrl"></CatFetchImg>
    </div>
    <div class="buttons" @keydown="OneKey">
      <el-button
        type="primary"
        size="large"
        @click="updateIsNew"
        style="padding: 20px; font-size: 20px"
      >
        随机小猫(→切换)</el-button
      >
      <el-button
        type="success"
        size="large"
        @click="updateCatList2"
        style="padding: 20px; font-size: 20px"
        >这个不错(Enter添加)</el-button
      >
    </div>
  </div>

  <el-dialog v-model="dialogFormVisible" title="信息登记" width="300">
    <el-form>
      <el-form-item label="输入昵称" :label-width="formLabelWidth">
        <el-input v-model="currentName" autocomplete="off" />
      </el-form-item>
    </el-form>
    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取消登记</el-button>
        <el-button type="primary" @click="confrim"> 确定登记 </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script lang="js" setup>
const dialogFormVisible = ref(false);
const formLabelWidth = "70px";

const currentName = ref("");

import { onMounted, ref, onUnmounted } from "vue";
import CatFetchImg from "./CatFetchImg.vue";

const emit = defineEmits(["confirm"]);
// defineProps(["currentCat"]);
const count = ref(0);
const saveInfo = ref({
  imageUrl: "",
  name: "",
  catId: "",
});

function OneKey(e) {
  if (e.key === "Enter") {
    updateCatList2();
  }
  if (e.key === "ArrowRight") {
    updateIsNew();
  }
}
onMounted(() => {
  window.addEventListener("keydown", OneKey);
});
onUnmounted(() => {
  window.removeEventListener("keydown", OneKey);
});

function updateIsNew() {
  count.value += 1;
}

function saveCatUrl(url, catId) {
  saveInfo.value = { imageUrl: url, catId: catId };
}

//有请求，所以要异步，懂吗？
function confrim() {
  saveInfo.value.name = currentName.value;
  emit("confirm", { imageUrl: saveInfo.value.imageUrl, name: saveInfo.value.name });
  currentName.value = "";
  dialogFormVisible.value = false;
}

function updateCatList2() {
  dialogFormVisible.value = true;
}
</script>

<style scoped>
* {
  padding: 0;
  margin: 0;
}
.bigbox {
  height: 550px;
  padding: 10px;
  display: flex;
  flex-direction: column;
  background-color: #f5f5f5;
  overflow: hidden;
}
.img {
  height: 550px;
  width: 600px;
  margin: 0 auto;
  overflow: hidden;
}

.buttons {
  /* display:flex; */
  /* justify-content: space-around; */
  /* margin-top:710px; */
  margin-top: 50px;
  display: flex;
  justify-content: space-around;
}
/* .el-button{
        margin:0 230px;
    } */
</style>
