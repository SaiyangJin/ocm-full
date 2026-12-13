<template>
  <el-card>
    <template #header>
      <div class="flex justify-between">
        <span>新增用户</span>
        <div class="flex gap-5">
          <el-check-tag
            v-for="item in cardOption"
            :key="item.value"
            :checked="item.value == current"
            @change="handleChange(item.value)"
            class="mx-10"
          >
            {{ item.text }}
          </el-check-tag>
        </div>
      </div>
    </template>
    <div id="myChart" class="w-full h-75"></div>
  </el-card>
</template>

<script setup>
import * as echarts from "echarts";
import { onMounted, ref } from "vue";
import { getChartStatistic } from "@/api/statistic";
var option;
option = {
  xAxis: {
    type: "category",
    data: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"],
  },
  yAxis: {
    type: "value",
  },
  series: [
    {
      data: [120, 200, 150, 80, 70, 110, 130],
      type: "bar",
    },
  ],
};
const current = ref("week");

const cardOption = [
  {
    text: "近一周",
    value: "week",
  },
  { text: "近一个月", value: "month" },
];
const handleChange = (value) => {
  current.value = value;

  getData();
};
const getData = async () => {
  //发送新的请求。
  const res = await getChartStatistic(current.value);
  option.xAxis.data = res.x;
  option.series[0].data = res.y;
  option && myChart.setOption(option);
};
var myChart = null;
onMounted(() => {
  var chartDom = document.getElementById("myChart");
  myChart = echarts.init(chartDom);

  getData();
});
</script>
