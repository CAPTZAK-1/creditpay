<template>
  <div>
    <h1>Bienvenue {{ userName }}</h1>
    <p>Votre activité de gestion des crédits:</p>

    <div>
      <div v-for="card in cards" :key="card.title">
        <h3>{{ card.title }}</h3>
        <p>{{ card.value }}</p>
      </div>
    </div>

    <div>
      <button @click="$router.push('/customers')">Gérer Clients</button>
      <button @click="$router.push('/stores')">Gérer Magasins</button>
      <button @click="$router.push('/accounts')">Gérer Comptes</button>
      <button @click="$router.push('/transactions')">Voir Transactions</button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import axios from "axios";

const userName = ref("Utilisateur");
const cards = ref([
  { title: "Clients", value: 0 },
  { title: "Magasins", value: 0 },
  { title: "Crédits en cours", value: 0 },
  { title: "Transactions", value: 0 }
]);

onMounted(async () => {
  const user = JSON.parse(localStorage.getItem("oidc.user:http://localhost:8081/realms/creditpay:vue-client"));
  if (user?.profile) {
    userName.value = user.profile.name || user.profile.preferred_username;
  }

  const [c, s, a, t] = await Promise.all([
    axios.get("/customers/count"),
    axios.get("/stores/count"),
    axios.get("/accounts/total-credit"),
    axios.get("/transactions/count")
  ]);

  cards.value = [
    { title: "Clients", value: c.data },
    { title: "Magasins", value: s.data },
    { title: "Crédits en cours", value: a.data + " €" },
    { title: "Transactions", value: t.data }
  ];
});
</script>