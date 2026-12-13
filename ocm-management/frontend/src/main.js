import { createApp } from "vue";
import App from "./App.vue";
import ElementPlus from "element-plus";
import "element-plus/dist/index.css";
import { router } from "./router";
import * as ElementPlusIconsVue from "@element-plus/icons-vue";
import { createPinia } from "pinia";
import "@/permission/permission";
import "@/style.css";
// import "#/nprogress/nprogress.css";
import piniaPluginPersistedstate from "pinia-plugin-persistedstate";
import permissionDirective from "./directives/permission";

const app = createApp(App);
const pinia = createPinia();
pinia.use(piniaPluginPersistedstate);
//告诉pinia使用这个插件

for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component);
}
//use
app.use(router);
app.use(pinia);
app.use(ElementPlus);
//指令

app.directive("permission", permissionDirective);

app.mount("#app");
