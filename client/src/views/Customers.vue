<template>
  <div>
    <h2>Liste des clients</h2>
    <ul>
      <li v-for="customer in customers" :key="customer.id">
        {{ customer.name }} - Crédit : {{ customer.credit }} €
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from "vue";
import axios from "axios";

const customers = ref([]);

onMounted(async () => {
  try {
    const res = await axios.get("/customers");
    customers.value = res.data;
  } catch (e) {
    console.error("Erreur chargement clients", e);
  }
});
</script>