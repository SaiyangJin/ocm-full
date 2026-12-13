import axios from "@/axios";

export const getNoticeList = (page) => {
  return axios.get(`/api/notice/getNoticeList/` + page);
};
export const addNotice = (data) => {
  return axios.post(`/api/notice/addNotice`, data);
};
export const changeNotice = (id, data) => {
  return axios.post(`/api/notice/changeNotice/` + id, data);
};
export const deleteNotice = (id) => {
  return axios.post(`/api/notice/deleteNotice/` + id);
};
