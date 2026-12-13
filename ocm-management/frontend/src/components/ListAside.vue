<template>
  <el-aside width="200px" class="relative border-2 border-gray-200">
    <div class="absolute top-0 bottom-16 left-0 right-0 overflow-auto">
      <ListItem
        @edit="handleEdit(item)"
        @delete="handleDelete(item)"
        v-for="item in lists"
        :key="item.id"
        :active="activeId == item.id"
        @click="handleSelect(item.id)"
        >{{ item.name }}</ListItem
      >
    </div>
    <div
      class="absolute bottom-0 left-0 right-0 flex justify-center items-center"
      style="height: 54px"
    >
      <el-pagination
        background
        layout="prev, next"
        :total="count"
        :page-size="limit"
        :current-page="currentPage"
        @current-change="pageChange"
      />
    </div>
    <!-- 这是添加表单 -->

    <FromDrawer ref="fromDrawerRef" :title="drawerTitle" @submit="submit">
      <el-form :model="form" ref="formRef" :rules="rules" label-width="80px" :inline="false">
        <el-form-item label="分类名称">
          <el-input v-model="form.name"></el-input>
        </el-form-item>
        <el-form-item label="次序">
          <el-input-number v-model="form.order" :min="1" :max="1000" />
        </el-form-item>
      </el-form>
    </FromDrawer>
  </el-aside>
</template>

<script setup>
//又是setup背大锅，我还不了解原理
import { reactive, ref } from "vue";
import ListItem from "@/components/ListItem.vue";
import {
  getImageCategory,
  changeImageCategory,
  addImageCategory,
  deleteImageCategory,
} from "@/api/ImageCategory";
import FromDrawer from "./FromDrawer.vue";
import { ElMessage } from "#/element-plus/es";

const lists = ref([]);
const count = ref();
const currentPage = ref(1);
const form = reactive({
  name: "",
  order: 0,
});
const formRef = ref(null);
const rules = ref({
  name: {
    min: 2,
    max: 10,
    message: "分类名称长度不对",
  },
});
const fromDrawerRef = ref(null);

const activeId = ref(0);

const limit = ref(10);

const drawerTitle = ref();

const currentCategoryId = ref(0);

const pageChange = (p) => {
  //pageChange转换

  currentPage.value = p;
  getData(currentPage.value, limit.value);
};

const handleCreate = () => {
  drawerTitle.value = "新增分类";
  fromDrawerRef.value.open();
};

const getData = async (currentPage = 1, limit = 10) => {
  const res = await getImageCategory(currentPage, limit);
  count.value = res.count;
  lists.value = res.records;

  if (lists.value[0] != null) {
    activeId.value = lists.value[0].id;
  }
  handleSelect(currentCategoryId.value);
};
const handleEdit = (item) => {
  currentCategoryId.value = item.id;
  form.name = item.name;
  form.order = item.categoryOrder;
  drawerTitle.value = "修改分类";
  fromDrawerRef.value.open();
};

const handleDelete = async (item) => {
  await deleteImageCategory(item.id);
  getData();
  ElMessage.success("删除成功");
};
const submit = async () => {
  await formRef.value.validate();
  //判断是更改还是新增。
  currentCategoryId.value == 0
    ? await addImageCategory(form)
    : await changeImageCategory(currentCategoryId.value, form);
  await getData(currentPage.value, limit.value);
  ElMessage.success(drawerTitle.value + "成功！");

  //无论如何都要关闭drawer,都要清空from
  fromDrawerRef.value.close();
};

const emit = defineEmits(["loadMainData"]);

const handleSelect = (id) => {
  activeId.value = id;
  emit("loadMainData", id);
};

getData(currentPage.value, limit.value);

defineExpose({ handleCreate });
</script>

<style scoped></style>
