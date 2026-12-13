<template>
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
        <el-table-column prop="name" label="角色名称" />
        <el-table-column prop="level" label="安全等级" />

        <el-table-column label="操作">
          <template #default="scope">
            <el-switch
              v-model="scope.row.status"
              :active-value="1"
              :inactive-value="0"
              @change="handleStatusChange(scope.row.id, $event)"
            >
            </el-switch>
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
    <el-form :model="form" ref="formRef" :rules="rules" label-width="80px" :inline="false">
      <el-form-item label="角色名称" prop="name">
        <el-input v-model="form.name"></el-input>
      </el-form-item>
      <el-form-item label="访问等级" prop="level">
        <el-select v-model="form.level">
          <el-option
            v-for="item in permissionLevelList"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status" v-if="menuLevel == '2'">
        <el-select v-model="form.status" @change="handleSelectChange">
          <el-option
            v-for="item in statusList"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
    </el-form>
  </FromDrawer>
</template>

<script setup>
import TableHeader from "@/components/TableHeader.vue";
import usePagination from "@/composables/usePageAndSearch";
import useInitForm from "@/composables/useInitForm";
import { ref, reactive } from "vue";
import FromDrawer from "@/components/FromDrawer.vue";
import { getRoles, addRole, deleteRole, changeRole, changeRoleStatus } from "@/api/role";
const permissionLevelList = reactive([
  { label: "0级", value: 0 },
  { label: "1级", value: 1 },
  { label: "2级", value: 2 },
]);
const statusList = reactive([
  { label: "禁用", value: 0 },
  { label: "正常", value: 1 },
]);
const {
  count,
  currentPage,
  tableData,
  limit,
  getData,
  pageChange,
  handleRefresh,
  handleStatusChange,
} = usePagination({
  fetchData: getRoles,
  afterFetchData: (res) => {
    count.value = res.count;
    tableData.value = res.records;
  },
  StatusChangeMethod: changeRoleStatus,
});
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
  form: {
    name: "",
    level: 0,
    status: 1,
  },
  getData: getData,
  AddMethod: addRole,
  ModifyMethod: changeRole,
  DeleteMethod: deleteRole,
});

getData(1);
</script>
