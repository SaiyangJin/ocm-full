import { ref, computed, reactive } from "vue";

import { ElMessage } from "#/element-plus/es";

const useInitForm = (opt = {}) => {
  const rules = {};
  const formRef = ref(null);
  // const rules = ref();
  const formDrawerRef = ref(null);
  const currentId = ref(0);
  let form = null;
  let refreshForm = null;

  const drawerTitle = computed(() => (currentId.value ? "修改" : "添加"));
  if (opt.form != null) {
    form = reactive({ ...opt.form });
    refreshForm = () => {
      for (const key in form) {
        form[key] = opt.form[key];
      }
    };
  }

  const submit = async () => {
    await formRef.value.validate();
    //判断是更改还是新增。
    currentId.value == 0
      ? await opt.AddMethod(form)
      : await opt.ModifyMethod(currentId.value, form);
    console.log("opt");

    opt.getData();

    //只获取了数据，但是没有保存到res中，没用。
    ElMessage.success(drawerTitle.value + "成功！");
    //无论如何都要关闭drawer,都要清空from
    formDrawerRef.value.close();
    refreshForm();
  };

  const handleAdd = async () => {
    refreshForm();
    currentId.value = 0;
    formDrawerRef.value.open();
  };
  const handleDelete = async (id) => {
    await opt.DeleteMethod(id);
    opt.getData();
    ElMessage.success("删除成功");
  };

  const handleEdit = async (row) => {
    console.log(row);

    for (const key in form) {
      form[key] = row[key];
    }
    if (row["roleVO"] != null) {
      form.roleCode = row["roleVO"].id;
      form.role = row["roleVO"].level;
      console.log("form", form);
    }
    // form = row;
    if (opt.doAfterOpenDrawer) {
      opt.doAfterOpenDrawer(row);
    }
    currentId.value = row.id;
    formDrawerRef.value.open();
  };
  return {
    rules,
    formRef,
    formDrawerRef,
    drawerTitle,
    form,
    currentId,
    submit,
    handleAdd,
    handleDelete,
    handleEdit,
    refreshForm,
  };
};
export default useInitForm;
