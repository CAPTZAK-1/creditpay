import Vue from "vue";
import App from "./App.vue";
import router from "./router";
import store from "./store";
import axios from "axios";
import oidc from "./oidc";

axios.defaults.baseURL = process.env.VUE_APP_API_BASE;

axios.interceptors.request.use(async (config) => {
  const user = await oidc.getUser();
  if (user && !user.expired) {
    config.headers.Authorization = `Bearer ${user.access_token}`;
  }
  return config;
});

Vue.config.productionTip = false;

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount("#app");