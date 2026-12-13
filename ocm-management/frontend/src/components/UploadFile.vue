<template>
  <el-upload
    class="upload-demo"
    drag
    action="/api/upload/image"
    multiple
    name="img"
    :on-success="uploadSuccess"
    :on-error="uploadFailed"
    :headers="{
      token,
    }"
  >
    <el-icon class="el-icon--upload"><upload-filled /></el-icon>
    <div class="el-upload__text">把文件拖至这里 或者 <em>点击上传</em></div>
    <template #tip>
      <div class="el-upload__tip">只支持jpg,png;小于500KB</div>
    </template>
  </el-upload>
</template>

<script setup>
import { getTokenFromCookie } from "@/utils/auth";
const emit = defineEmits("success", "error");
const token = getTokenFromCookie();
const uploadSuccess = (response, uploadFile) => {
  emit("success", {
    response,
    uploadFile,
  });
};
const uploadFailed = (error, uploadFile) => {
  emit("error", {
    error,
    uploadFile,
  });
};
</script>
