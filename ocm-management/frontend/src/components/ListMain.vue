<template>
  <el-main class="relative border-2 border-gray-200">
    <div class="absolute top-0 bottom-16 left-0 right-0 overflow-hidden">
      <el-row :gutter="20" class="flex p-3" :body-style="{ padding: 10 }">
        <template v-if="lists.length != 0">
          <el-col :span="6" v-for="item in lists">
            <el-card
              shadow="hover"
              :body-style="{ padding: 0 }"
              class="relative"
              style="margin: 5px"
              :class="{ 'border-8 border-blue-500': item.checked }"
            >
              <el-image
                :src="item.url"
                fit="fill"
                class="h-40 w-full"
                :preview-src-list="[item.url]"
                show-progress
                :initial-index="0"
              ></el-image>

              <div class="imageTitle">
                {{ item.name }}
              </div>
              <div class="center">
                <el-checkbox
                  style="margin-right: 10px"
                  v-model="item.checked"
                  @change="handleChange(item, e)"
                />

                <el-button type="primary" @click="open(item.id, item.name)"> 重命名 </el-button>

                <el-popconfirm
                  title="确定删除?"
                  confirmButtonText="确定"
                  cancelButtonText="取消"
                  confirmButtonType="primary"
                  cancelButtonType="text"
                  icon="el-icon-question"
                  iconColor="#f90"
                  @confirm="handleDelete(item.id)"
                >
                  <template #reference>
                    <el-button type="danger"> 删除 </el-button>
                  </template>
                </el-popconfirm>
              </div>
            </el-card>
          </el-col>
        </template>
        <template v-else>
          <div class="w-full h-50 center text-5xl font-normal text-gray-400">图片列表为空</div>
        </template>
      </el-row>
    </div>
    <div
      class="absolute bottom-0 left-0 right-0 flex justify-center items-center"
      style="height: 54px"
    >
      <el-pagination background layout="prev,pager, next" :total="count" />
    </div>
  </el-main>

  <el-drawer v-model="drawer" title="添加图片">
    <UploadFile></UploadFile>
  </el-drawer>
</template>

<script setup>
import { computed, reactive, ref } from "vue";
import { getImageList, changeImage, deleteImage } from "@/api/image";
import { ElMessage, ElMessageBox } from "element-plus";
import UploadFile from "./UploadFile.vue";

const lists = ref([]);
const count = ref();
const currentPage = ref(1);
const limit = ref(10);
const currentCategoryId = ref(0);
const currentImageId = ref(0);
const drawer = ref(false);
const checkedImageList = computed(() => {
  return lists.value.filter((o) => o.checked);
});

const emit = defineEmits(["choose"]);

const getData = async (id, currentPage = 1, limit = 10) => {
  const res = await getImageList(id, currentPage, limit);
  count.value = res.count;
  lists.value = res.records.map((o) => {
    o.checked = false;
    return o;
  });
};
const handleDelete = async (id) => {
  const ids = [];
  ids.push(id);
  await deleteImage(ids);
  ElMessage.success("删除成功");
  getData(id, currentPage.value, limit.value);
};
//重命名确认框
const open = (id, oldName) => {
  currentImageId.value = id;
  ElMessageBox.prompt("重命名", "", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    inputValue: oldName,
  })
    .then(async ({ value }) => {
      await changeImage(currentImageId.value, value);
      ElMessage.success("更改成功！");
      getData(id, currentPage.value, limit.value);
    })
    .catch(async () => {
      ElMessage.primary("取消修改");
    });
};
const openUploadDrawer = () => {
  drawer.value = true;
};

const handleChange = (item) => {
  if (item.checked && checkedImageList.value.length > 1) {
    item.checked = false;
    ElMessage.error("只能选择一张哦");
    return;
  }

  emit("choose", checkedImageList.value);
};
//到底
defineExpose({ getData, openUploadDrawer });
</script>

<style scoped>
@import "tailwindcss";
.center {
  @apply flex justify-center items-center;
}
.imageTitle {
  @apply flex justify-center absolute top-34 left-0 right-0  text-white text-sm bg-gray-800/50 truncate;
}
</style>
