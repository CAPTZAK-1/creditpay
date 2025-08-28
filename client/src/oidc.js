import { UserManager } from "oidc-client-ts";

const oidc = new UserManager({
  authority: "http://localhost:8081/realms/creditpay", // ton realm Keycloak
  client_id: "vue-client",                            // client créé dans Keycloak
  redirect_uri: "http://localhost:5173/callback",     // callback côté front
  response_type: "code",
  scope: "openid profile email",
  post_logout_redirect_uri: "http://localhost:5173/",
});

export default oidc;