<template>
  <span class="text-2xl font-bold margin-y">数据总览</span>

  <el-row :gutter="25" class="margin-y">
    <template v-if="cards.length > 0">
      <el-col :span="6" :offset="0" v-for="(item, index) in cards" :key="index">
        <el-card class="el-card-header" shadow="hover">
          <template #header>
            <div class="flex justify-between items-center">
              <span class="font-medium">{{ item.title }}</span>
              <el-tag type="success">{{ item.unit }}</el-tag>
            </div>
          </template>
          <span class="font-bold text-4xl my-20 text-gray-700">
            <CountTo :value="item.number" />
          </span>
          <el-divider></el-divider>
          <div class="flex justify-between items-center font-normal text-gray-600">
            <span>{{ item.subTitle }}</span>
            <span class="font-bold text-2xl" v-if="item.subNumber">
              <CountTo :value="item.subNumber" />
            </span>
            <span>{{ item.subUnit }}</span>
          </div>
        </el-card>
      </el-col>
    </template>
    <template v-else>
      <el-col :span="6" :offset="0" v-for="i in 4" :key="i">
        <el-skeleton>
          <template #template>
            <el-card class="el-card-header" shadow="hover">
              <template #header>
                <div class="flex justify-between items-center">
                  <el-skeleton-item style="width: 50%"></el-skeleton-item>
                  <el-skeleton-item style="width: 10%"></el-skeleton-item>
                </div>
              </template>
              <div class="flex items-center h-17">
                <el-skeleton-item style="width: 50%" variant="h3"></el-skeleton-item>
              </div>

              <el-divider></el-divider>
              <div class="flex justify-between items-center font-normal text-gray-600">
                <el-skeleton-item style="width: 30%"></el-skeleton-item>
                <el-skeleton-item style="width: 30%"></el-skeleton-item>
                <el-skeleton-item style="width: 20%"></el-skeleton-item>
              </div>
            </el-card>
          </template>
        </el-skeleton>
      </el-col>
    </template>
  </el-row>
  <el-divider></el-divider>

  <span class="text-2xl font-bold margin-y">最近访问</span>
  <QuickNavigation class="margin-y"></QuickNavigation>

  <el-divider></el-divider>

  <span class="text-2xl font-bold margin-y">更多数据</span>
  <el-row :gutter="15" class="margin-y">
    <el-col :span="12">
      <Echarts></Echarts>
    </el-col>
    <el-col :span="12">
      <div class="flex flex-col gap-5">
        <IndexCard title="普通猫" tag="更多普通猫数据" :cards="cats"></IndexCard>
        <IndexCard title="珍惜猫" tag="更多珍惜猫数据" :cards="rareCat"></IndexCard>
      </div>
    </el-col>
  </el-row>
</template>

<!-- //114514 -->
<script setup>
import IndexCard from "@/components/IndexCard.vue";
import Echarts from "@/components/Echarts.vue";
import QuickNavigation from "@/components/QuickNavigation.vue";
import CountTo from "@/components/CountTo.vue";
import { ref } from "vue";
import { getCardStatistic } from "@/api/statistic";
const cards = ref([]);

//=====================事件管理===================
const getCards = async () => {
  const res = await getCardStatistic();
  cards.value = res.cards;
};
getCards();

import { getDetailStatistic } from "@/api/statistic";

const cats = ref([]);
const rareCat = ref([]);

const getDetailCards = async () => {
  const detailCards = await getDetailStatistic();
  cats.value = detailCards.cat;
  rareCat.value = detailCards.rareCat;
};
getDetailCards();
</script>

<style>
@import "tailwindcss";
.el-card-header {
  @apply h-65 p-3;
}
.margin-y {
  margin-top: 10px;
  margin-bottom: 10px;
}
</style>
