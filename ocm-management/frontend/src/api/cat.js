import axios from "@/axios";

export const saveCat = async (saveInfo) => {
  //保存CAt接口
  await axios.post("/api/catAdmin/addCat", saveInfo);
};
