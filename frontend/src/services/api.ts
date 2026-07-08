import axios from "axios";

const api = axios.create({
  baseURL: "https://chatwithpdf-5ori.onrender.com",
});

export const uploadPdf = (file: File) => {
  const formData = new FormData();
  formData.append("file", file);

  return api.post("/upload", formData);
};

export const sendMessage = (question: string) => {
  return api.post("/chat", {
    question,
  });
};

export default api;