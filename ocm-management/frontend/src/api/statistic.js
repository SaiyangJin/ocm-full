import axios from "@/axios";

export const getCardStatistic = async () => {
  return await axios.get("/api/statistic/total");
};
export const getChartStatistic = async (type) => {
  return await axios.get(`/api/statistic/chart?type=${type}`);
};

export const getDetailStatistic = async () => {
  return await axios.get(`/api/statistic/detail`);
};
