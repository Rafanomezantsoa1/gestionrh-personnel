<!-- App.vue -->
<script>
import './assets/style.css'

export default {
  name: "App"
};
</script>

<template>
  <div id="app">
    <header class="app-header">
      <div class="header-content">
        <div class="logo-section">
          <div class="logo-text">
            <h1 class="app-title">Gestion Fiche de Paie</h1>
            <p class="app-subtitle">Système de gestion des salaires</p>
          </div>
        </div>
        <div class="header-info">
          <span class="current-date">{{ currentDate }}</span>
        </div>
      </div>
    </header>
    
    <main class="app-main">
      <router-view></router-view>
    </main>
    
    <footer class="app-footer">
      <p>© 2025 - Système de Gestion RH</p>
    </footer>
  </div>
</template>