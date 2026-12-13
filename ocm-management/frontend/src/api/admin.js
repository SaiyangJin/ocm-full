import axios from "@/axios";
export const getAdminList = (page = 1, query = {}) => {
  return axios.get(`/api/admin/getAdminList/` + page, {
    params: query,
  });
};
export const changeAdminStatus = (id, status) => {
  return axios.post(`/api/admin/changeAdminStatus/${id}?status=${status}`);
};
export const addAdmin = (data) => {
  return axios.post(`/api/admin/addAdmin`, data);
};
export const modifyAdmin = (id, data) => {
  return axios.post(`/api/admin/modifyAdmin/` + id, data);
};
export const deleteAdmin = (id) => {
  return axios.post(`/api/admin/deleteAdmin/` + id);
};
