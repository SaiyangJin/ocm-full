<template>
  {{ n.num.toFixed(0) }}
</template>
<script setup>
import gsap from "gsap";
import { reactive, watch } from "vue";

const n = reactive({
  num: 0,
});

const props = defineProps({
  value: {
    type: Number,
    default: 0,
  },
});

const scrollTo = () => {
  gsap.to(n, {
    duration: 0.5,
    num: props.value,
  });
};
scrollTo();
watch(
  () => props.value,
  () => {
    scrollTo();
  },
);
</script>
<style></style>
