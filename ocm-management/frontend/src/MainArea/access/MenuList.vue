<template>
  <el-card style="padding: 10px">
    <TableHeader @add="handleAdd" @refresh="handleRefresh"></TableHeader>
    <el-tree
      :data="tableData"
      :props="{
        label: 'menuName',
        children: 'child',
      }"
      node-key="id"
      :default-expanded-keys="defaultExpandedKeys"
    >
      <template #default="{ node, data }">
        <div class="custom-tree-node">
          <div class="contentArea">
            <el-tag size="small" :type="data.child != null ? '' : 'info'">
              {{ data.child != null ? "一级" : "二级" }}
            </el-tag>
            <el-icon :size="20" v-if="data.icon" style="margin: 5px">
              <component :is="data.icon"></component>
            </el-icon>
            <span>
              {{ data.menuName }}
            </span>
          </div>

          <div class="editArea">
            <el-switch
              v-model="data.status"
              :active-value="1"
              :inactive-value="0"
              @change="handleStatusChange(data.id, $event)"
              v-if="data.child == null"
            >
            </el-switch>

            <el-button type="primary" size="small" @Click.stop="handleEdit(data)"> 修改 </el-button>
            <el-popconfirm
              title="确定删除?"
              confirmButtonText="确定"
              cancelButtonText="取消"
              confirmButtonType="primary"
              cancelButtonType="text"
              icon="el-icon-question"
              iconColor="#f90"
              @confirm.stop="handleDelete(data.id)"
            >
              <template #reference>
                <el-button type="danger" size="small" @Click.stop=""> 删除 </el-button>
              </template>
            </el-popconfirm>
          </div>
        </div>
      </template>
    </el-tree>
  </el-card>
  <FromDrawer ref="formDrawerRef" :title="drawerTitle" @submit="submit">
    <el-form :model="form" ref="formRef" label-width="80px" :rules="rules" :inline="false">
      <el-form-item v-if="form.menuName == ''">
        <el-tag type="text">一级</el-tag>
        <el-switch
          style="margin-left: 5px; margin-right: 5px"
          v-model="menuLevel"
          :active-value="2"
          :inactive-value="1"
          @change="handleFormLevelSelect"
        ></el-switch>
        <el-tag type="text">二级</el-tag>
        {{ form.parentId }}
      </el-form-item>
      <el-form-item label="菜单名" prop="menuName">
        <el-input v-model="form.menuName"></el-input>
      </el-form-item>

      <el-form-item label="访问等级" prop="permissionLevel">
        <el-select v-model="form.permissionLevel">
          <el-option
            v-for="item in permissionLevelList"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="描述" prop="description">
        <el-input v-model="form.description"></el-input>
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
      <el-form-item label="上级菜单" prop="parentId" v-if="menuLevel == '2'">
        <el-select v-model="form.parentId" placeholder="请选择父菜单">
          <el-option
            v-for="item in LevelOneMenuList"
            :key="item.id"
            :label="item.menuName"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="图标" prop="icon" v-if="menuLevel == '1'">
        <IconSelect v-model="form.icon" />
      </el-form-item>
      <el-form-item label="路由路径" prop="frontPath" v-if="menuLevel == '2'">
        <el-input v-model="form.frontPath"></el-input>
      </el-form-item>
    </el-form>
  </FromDrawer>
</template>

<script setup>
import IconSelect from "@/components/IconSelect.vue";
import { reactive, ref, computed } from "vue";
import TableHeader from "@/components/TableHeader.vue";
import usePagination from "@/composables/usePageAndSearch";
import { changeMenuStatus, deleteMenu, getMenus } from "@/api/menu";
import useInitForm from "@/composables/useInitForm";
import { addMenu, changeMenu } from "@/api/menu";
import FromDrawer from "@/components/FromDrawer.vue";

let LevelOneMenuList = null;
const menuLevel = ref(1);
const permissionLevelList = reactive([
  { label: "0级", value: 0 },
  { label: "1级", value: 1 },
  { label: "2级", value: 2 },
]);
const statusList = reactive([
  { label: "禁用", value: 0 },
  { label: "正常", value: 1 },
]);
let defaultExpandedKeys = ref([]);
const handleFormLevelSelect = (menuLevel) => {
  console.log("menuLevel", menuLevel);

  if (menuLevel == 1) {
    form.parentId = 0;
  } else {
    form.parentId = LevelOneMenuList && LevelOneMenuList.length > 0 ? LevelOneMenuList[0].id : null;
  }
};

const doAfterOpenDrawer = (row) => {
  console.log("row", row);

  console.log("row", row.child);

  menuLevel.value = row.child != null ? "1" : "2";
  console.log("changed", menuLevel.value);
};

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
  fetchData: getMenus,
  afterFetchData: (res) => {
    count.value = res.count;
    tableData.value = res.records;
    defaultExpandedKeys.value = res.records.map((o) => o.id);
    LevelOneMenuList = tableData.value.map((one) => {
      return { menuName: one.menuName, id: one.id };
    });
  },
  StatusChangeMethod: changeMenuStatus,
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
    menuName: "",
    parentId: 0,
    icon: "",
    frontPath: "",
    permissionLevel: 0,
    status: 1,
    description: "",
  },
  getData: getData,
  AddMethod: addMenu,
  ModifyMethod: changeMenu,
  DeleteMethod: deleteMenu,
  doAfterOpenDrawer: doAfterOpenDrawer,
});

getData();
</script>

<style scoped>
@import "tailwindcss";
.custom-tree-node {
  @apply flex justify-between items-center;

  width: 100%; /* 添加 w-full 确保宽度100% */
}
.editArea {
  @apply flex justify-around items-center;
  margin-right: 10px;
}
.el-tree-node__content {
  padding-bottom: 20px;
  padding-top: 20px;
}
</style>
