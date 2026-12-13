import { useRulesStore } from "@/pinia/rules";
//定义permission指令

//指令对象
const permissionDirective = {
  //挂载之后，传入元素和指令本身
  mounted(el, binding) {
    //只需要检查rule在pinia中有无，就能决定元素显示与否。
    checkPermission(el, binding);
  },
  updated(el, binding) {
    checkPermission(el, binding);
  },
};
//检查指令的方法
const checkPermission = (el, binding) => {
  //传入el元素,和binding指令
  const rulesStore = useRulesStore();
  //1,获取指令内的value看看在不在pinia中。
  if (rulesStore.checkPermissionInRules(binding.value)) {
    //2,如果在，元素状态不为空
    el.style.display = "";
  } else {
    //3,如果不在，元素状态为空。
    el.style.display = "none";
  }
};
export default permissionDirective;
