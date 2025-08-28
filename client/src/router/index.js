import { createRouter, createWebHistory } from "vue-router";
import Home from "@/views/Home.vue";
import Login from "@/views/Login.vue";
import Callback from "@/views/Callback.vue";
import Customers from "@/views/Customers.vue";
import oidc from "@/oidc";

const routes = [
  { path: "/", component: Home, meta: { requiresAuth: true } },
  { path: "/login", component: Login },
  { path: "/callback", component: Callback },
  { path: "/customers", component: Customers, meta: { requiresAuth: true } }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

router.beforeEach(async (to, from, next) => {
  if (!to.meta.requiresAuth) return next();
  const user = await oidc.getUser();
  if (user && !user.expired)
    {
      console.log("Token :", user.access_token);
      console.log("Nom :", user.profile.name);
      return next();
    } 
  await oidc.signinRedirect();
});

export default router;
