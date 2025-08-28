<template>
  <div>
    <p>Connexion en cours...</p>
  </div>
</template>

<script setup>
import { onMounted } from "vue";
import oidc from "@/oidc";

onMounted(async () => {
  try {
    await oidc.signinRedirectCallback();
    window.location.href = "/"; // après login, retour vers Home
  } catch (e) {
    console.error("Erreur callback OIDC", e);
  }
});
</script>