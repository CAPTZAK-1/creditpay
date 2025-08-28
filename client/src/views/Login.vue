<template>
  <div>
    <h2>Bienvenue dans CreditPay</h2>
    <p>Veuillez vous connecter pour continuer.</p>
    <button @click="login">Se connecter</button>
  </div>
</template>

<script setup>
import oidc from "@/oidc";

function login() {
  oidc.signinRedirect();
}
</script>