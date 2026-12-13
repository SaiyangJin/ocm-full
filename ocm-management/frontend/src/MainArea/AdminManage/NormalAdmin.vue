<template>
  <el-form label-width="80px" size="normal">
    <el-row :gutter="20">
      <el-col :span="12">
        <el-form-item label="搜索表单">
          <el-input v-model="searchForm.keyWord" placeholder="用户名查询"></el-input>
          {{ searchForm.keyWord }}
        </el-form-item>
      </el-col>
      <el-col :span="12">
        <div class="justify-end items-center flex">
          <el-button type="primary" @Click="search">搜索</el-button>
          <el-button @Click="reset">重置</el-button>
        </div>
      </el-col>
    </el-row>
  </el-form>
  <el-card shadow="never">
    <template #header>
      <TableHeader @add="handleAdd" @refresh="handleRefresh"></TableHeader>
    </template>

    <div class="w-full">
      <el-table
        :data="tableData"
        stripe
        style="width: 100%"
        class="table"
        :cell-style="{ height: '60px', padding: '0' }"
      >
        <el-table-column prop="avatar" label="管理员">
          <template #default="scope">
            <div class="flex gap-x-2 items-center">
              <el-avatar size="normal" shape="circle" :src="scope.row.avatar"> </el-avatar>
              <div class="flex flex-col justify-center">
                <span class="text-xl text-gray-400 font-bold">{{ scope.row.username }}</span>
                <span class="text-sm text-gray-400 font-medium">ID:{{ scope.row.id }}</span>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="roleVO.name" label="角色" />
        <el-table-column label="状态">
          <template #default="scope">
            <el-switch
              v-model="scope.row.status"
              :active-value="1"
              :inactive-value="0"
              @change="handleStatusChange(scope.row.id, $event)"
            >
            </el-switch>
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template #default="scope">
            <el-button type="primary" size="small" @click="handleEdit(scope.row)"> 修改 </el-button>

            <el-popconfirm
              title="确定删除?"
              confirmButtonText="确定"
              cancelButtonText="取消"
              confirmButtonType="primary"
              cancelButtonType="text"
              icon="el-icon-question"
              iconColor="#f90"
              @confirm="handleDelete(scope.row.id)"
            >
              <template #reference>
                <el-button type="danger" size="small"> 删除 </el-button>
              </template>
            </el-popconfirm>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="flex justify-center items-center" style="height: 54px">
      <el-pagination
        background
        layout="prev, next"
        :total="count"
        :page-size="limit"
        :current-page="currentPage"
        @current-change="pageChange"
      />
    </div>
  </el-card>
  <FromDrawer ref="formDrawerRef" :title="drawerTitle" @submit="submit">
    <el-form :model="form" ref="formRef" label-width="80px" :rules="rules" :inline="false">
      <el-form-item label="用户名" prop="username">
        <el-input v-model="form.username"></el-input>
      </el-form-item>
      <el-form-item label="密码" prop="password">
        <el-input v-model="form.password"></el-input>
      </el-form-item>
      <el-form-item label="头像" prop="avatar">
        <!-- <el-input v-model="form.avatar"></el-input> -->
        <el-image
          v-if="form.avatar"
          class="border"
          :src="form.avatar"
          fit="fill"
          :lazy="true"
          style="margin-right: 10px"
        ></el-image>

        <ChooseImage v-model="form.avatar"></ChooseImage>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-switch v-model="form.status" :active-value="1" :inactive-value="0"> </el-switch>
      </el-form-item>
      <el-form-item label="角色" prop="role">
        <el-select v-model="form.roleCode" placeholder="选择角色" @change="handleSelectChange">
          <el-option v-for="item in roles" :key="item.id" :label="item.name" :value="item.id" />
        </el-select>
        {{ form }}
      </el-form-item>
    </el-form>
  </FromDrawer>
</template>

<script setup>
import { ElMessage } from "#/element-plus/es";
import { ref, reactive, computed } from "vue";
import { getAdminList, changeAdminStatus, modifyAdmin, addAdmin, deleteAdmin } from "@/api/admin";
import FromDrawer from "@/components/FromDrawer.vue";
import ChooseImage from "@/components/ChooseImage.vue";
import usePagination from "@/composables/usePageAndSearch";
import useInitForm from "@/composables/useInitForm";
import TableHeader from "@/components/TableHeader.vue";
// const count = ref(10);
// const currentPage = ref(1);
// const tableData = ref([]);
// const limit = ref(8);
// const currentId = ref(0);
const keyWord = ref("");
const roles = ref([]);

const handleSelectChange = () => {
  const item = roles.value.find((item) => item.id === form.roleCode);
  if (item) {
    form.role = item.level;
  } else {
    form.role = 0;
  }
};
const afterFetchData = (res) => {
  count.value = res.count;
  tableData.value = res.records;
  handleSelectChange();
  roles.value = res.roles;
};

const {
  count,
  currentPage,
  tableData,
  limit,
  searchForm,
  currentId,
  getData,
  pageChange,
  search,
  reset,
  handleRefresh,
  handleStatusChange,
} = usePagination({
  fetchData: getAdminList,
  afterFetchData: afterFetchData,
  searchFormParam: {
    keyWord: "",
  },
  StatusChangeMethod: changeAdminStatus,
});

getData(1);

//******************************表单api********************************* */
const {
  rules,
  formRef,
  formDrawerRef,
  drawerTitle,
  form,
  submit,
  handleAdd,
  handleDelete,
  handleEdit,
} = useInitForm({
  doAfterOpenDrawer: handleSelectChange,
  form: {
    password: "",
    username: "",
    avatar: "",
    role: 1,
    roleCode: 1,
    status: 1,
  },
  getData: getData,
  AddMethod: addAdmin,
  ModifyMethod: modifyAdmin,
  DeleteMethod: deleteAdmin,
});
</script>

<style scoped>
@import "tailwindcss";
.border {
  @apply cursor-pointer h-25 w-25 flex justify-center items-center bg-gray-100 hover:bg-gray-300 rounded-lg border-2 border-gray-200;
}
</style>
