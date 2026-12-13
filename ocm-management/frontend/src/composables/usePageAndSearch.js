import { ElMessage } from "#/element-plus/es";
import { af } from "#/element-plus/es/locale";
import { ref, reactive, computed } from "vue";

const usePagination = ({
  fetchData,
  afterFetchData = null,
  searchFormParam = {},
  StatusChangeMethod = null,
}) => {
  const count = ref(10);
  const currentPage = ref(1);
  const tableData = ref([]);
  const limit = ref(8);
  // const searchForm = reactive({
  //   keyWord: "",
  // });
  let searchForm = null;
  let reset = null;

  if (searchFormParam) {
    searchForm = reactive({ ...searchFormParam });
    reset = async () => {
      for (const key in searchForm) {
        searchForm[key] = searchFormParam[key];
      }
      await getData();
    };
  }

  const getData = async (page = 1, query = {}) => {
    const res = await fetchData(page, query);
    console.log("afterFetchData", afterFetchData);

    if (afterFetchData != null) {
      afterFetchData(res);
      console.log("tableData", tableData.value);
    }
  };
  const pageChange = (p) => {
    //pageChange转换
    currentPage.value = p;
    getData(currentPage.value, limit.value);
  };
  const search = async () => {
    const searchParams = { ...searchForm };
    await getData(1, searchParams);
    console.log("searchForm", searchParams);

    ElMessage.success("查询成功");
  };
  const handleStatusChange = async (id, status) => {
    console.log("id", status, id);

    await StatusChangeMethod(id, status);

    ElMessage.success("修改状态成功");
    // form.status = status;
  };
  const handleRefresh = () => {
    getData();
    ElMessage.success("刷新成功");
  };
  return {
    count,
    currentPage,
    tableData,
    limit,
    searchForm,
    getData,
    pageChange,
    search,
    reset,
    handleRefresh,
    handleStatusChange,
  };
};
export default usePagination;
