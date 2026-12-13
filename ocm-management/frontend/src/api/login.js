import axios from "@/axios";
// import { useCookies } from "@vueuse/integrations/useCookies";

export const loginApi = async (username, password) => {
  const loginRes = await axios.post("/api/admin/login", { username, password });
  return loginRes;
};
export const changePasswordApi = async (oldPassword, newPassword, newPasswordAgain) => {
  await axios.post("/api/admin/changePassword", {
    oldPassword,
    newPassword,
    newPasswordAgain,
  });
};
export const logoutApi = async () => {
  await axios.post("/api/admin/logout");
};
export const checkTokenApi = async () => {
  return await axios.post("/api/admin/checkToken");
};
