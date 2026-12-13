import axios from "../axios";

export async function getRoles(page = 1, query = {}) {
  return await axios.get("api/role/getRolesPage/" + page);
}

export async function addRole(data) {
  return await axios.post("api/role/addRole", data);
}
export async function changeRole(id, data) {
  return await axios.post("api/role/changeRole/" + id, data);
}
export const deleteRole = async (id) => {
  return await axios.post(`/api/role/deleteRole/` + id);
};
export const changeRoleStatus = (id, status) => {
  axios.post(`/api/role/changeRoleStatus/${id}?status=${status}`);
};
