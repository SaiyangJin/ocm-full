import axios from "@/axios";

export const getImageList = (id, page, limit) => {
  return axios.get(`/api/image/getImageList/` + id + "/" + page + `?limit=${limit}`);
};
export const changeImage = (id, name) => {
  return axios.post(`/api/image/changeImage/` + id, { name });
};
export const deleteImage = (ids) => {
  return axios.post(`/api/image/deleteImage`, { ids });
};
