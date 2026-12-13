import { ref } from "vue";

export function useLoading(fn, ...args) {
  //复用的loading状态。
  const loading = ref(false);

  //2,执行异步fn函数。
  const run = async (fn, ...args) => {
    //2.1防止不法分子通过非常手段反复点击按钮。
    if (loading.value) {
      return;
    }
    loading.value = true;
    try {
      await fn(args);
    } finally {
      loading.value = false;
    }
  };

  //3,加载完毕

  return { loading, run };
}
