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
        <el-table-column prop="title" label="标题" />
        <el-table-column prop="content" label="内容" />
        <el-table-column prop="createTime" label="创建时间" />
        <el-table-column prop="updateTime" label="更改时间" />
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
    <el-form :model="form" ref="formRef" :rules="rules" label-width="80px" :inline="false">
      <el-form-item label="公告名称" prop="title">
        <el-input v-model="form.title"></el-input>
      </el-form-item>
      {{ form }}
      <el-form-item label="公告内容" prop="content">
        <el-input
          v-model="form.content"
          type="textarea"
          :count-graphemes="calc"
          rows="24"
        ></el-input>
      </el-form-item>
    </el-form>
  </FromDrawer>
</template>

<script setup>
import { ElMessage } from "#/element-plus/es";
import { ref, reactive, computed } from "vue";
import { getNoticeList, addNotice, changeNotice, deleteNotice } from "@/api/notice";
import FromDrawer from "@/components/FromDrawer.vue";
import usePagination from "@/composables/usePageAndSearch";
import useInitForm from "@/composables/useInitForm";
import TableHeader from "@/components/TableHeader.vue";

const { count, currentPage, tableData, limit, getData, pageChange, handleRefresh } = usePagination({
  fetchData: getNoticeList,
  afterFetchData: (res) => {
    count.value = res.count;
    tableData.value = res.records;
  },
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
    title: "",
    content: "",
  },
  getData: getData,
  AddMethod: addNotice,
  ModifyMethod: changeNotice,
  DeleteMethod: deleteNotice,
});
getData(1);
</script>

<style scoped></style>
