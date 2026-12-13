import axios from "../axios";

export async function getInfo() {
  return await axios.get("api/menu/getInfo");
}
export async function getMenus(page = 1, query = {}) {
  return await axios.get("api/menu/getMenuPage/" + page);
}
export async function addMenu(data) {
  return await axios.post("api/menu/addMenu", data);
}
export async function changeMenu(id, data) {
  return await axios.post("api/menu/changeMenu/" + id, data);
}
export const deleteMenu = async (id) => {
  return await axios.post(`/api/menu/deleteMenu/` + id);
};
export const changeMenuStatus = (id, status) => {
  console.log("id", id, status);

  return axios.post(`/api/menu/changeMenuStatus/${id}?status=${status}`);
};
