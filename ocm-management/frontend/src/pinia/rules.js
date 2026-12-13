import { defineStore } from "pinia";
import { ref } from "vue";

export const useRulesStore = defineStore("useRulesStore", () => {
  //rules
  const rules = ref([]);

  //获取rules方法。
  const setRules = (rule) => {
    rules.value = rule;
  };
  //清楚rules
  const removeRules = () => {
    rules.value = [];
  };
  const checkPermissionInRules = (permission) => {
    return rules.value.includes(permission);
  };
  return { rules, setRules, removeRules, checkPermissionInRules };
});
