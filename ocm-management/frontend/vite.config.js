import { defineConfig } from "vite";
import vue from "@vitejs/plugin-vue";
import tailwindcss from "@tailwindcss/vite";
import { fileURLToPath, URL } from "node:url"; // 1. 引入 node:url 模块

// 2. 手动定义 __dirname，兼容 ES 模块环境

// https://vite.dev/config/
export default defineConfig({
  resolve: {
    alias: {
      //new URL：后面那个是绝对路径，前面是相对路径，由此获得一个url，指向src，因为电脑电脑各不相同，需要这样获取
      "@": fileURLToPath(new URL("./src", import.meta.url)),
      "#": fileURLToPath(new URL("./node_modules", import.meta.url)),
    },
  },
  //浏览器直接发因为安全问题会被拦截。
  server: {
    proxy: {
      "/api": {
        target: "http://localhost:8081",
        changeOrigin: true,
        // 骗目标服务器。
        rewrite: (path) => {
          return path.replace(/^\/api/, "");
        },
      },
    },
  },
  plugins: [vue(), tailwindcss()],
});
