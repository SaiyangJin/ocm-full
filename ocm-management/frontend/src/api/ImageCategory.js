import { da } from "#/element-plus/es/locale";
import axios from "@/axios";

export const getImageCategory = async (page, limit) => {
  return await axios.get(`/api/imageCategory/getCategoryList/${page}?limit=${limit}`);
};
//page是路径(资源位置)，limit是查询参数(过滤筛选)。
export const addImageCategory = async (data) => {
  return await axios.post(`/api/imageCategory/addCategoryList`, data);
};

export const changeImageCategory = async (id, data) => {
  return await axios.post(`/api/imageCategory/changeCategoryList/` + id, data);
};
export const deleteImageCategory = async (id) => {
  return await axios.post(`/api/imageCategory/deleteCategoryList/` + id);
};
