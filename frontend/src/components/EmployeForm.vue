<script>
export default {
  data() {
    return {
      idEmploye: "",
      mois: "",
      annee: new Date().getFullYear()
    };
  },
  methods: {
    goToResult() {
      this.$router.push(`/result/${this.idEmploye}/${this.mois}/${this.annee}`);
    }
  }
};
</script>

<template>
  <div class="search-container">
    <div class="search-card">
      
      <div class="card-header">
        <div class="header-icon">🔍</div>
        <div class="header-text">
          <h2 class="card-title">Recherche de Fiche de Paie</h2>
          <p class="card-description">Entrez les informations de l'employé pour consulter sa fiche</p>
        </div>
      </div>

      <form @submit.prevent="goToResult" class="search-form">
        
        <div class="form-group">
          <label for="idEmploye" class="form-label">
            <span class="label-icon">👤</span>
            Identifiant Employé
          </label>
          <input 
            id="idEmploye"
            v-model="idEmploye" 
            type="text"
            class="form-input"
            placeholder="Ex: EMP001" 
            required 
          />
          <span class="input-hint">Saisissez l'ID unique de l'employé</span>
        </div>

        <div class="form-row">
          <div class="form-group">
            <label for="mois" class="form-label">
              Mois
            </label>
            <select 
              id="mois"
              v-model="mois" 
              class="form-input form-select"
              required
            >
              <option value="" disabled>Sélectionner</option>
              <option value="1">Janvier</option>
              <option value="2">Février</option>
              <option value="3">Mars</option>
              <option value="4">Avril</option>
              <option value="5">Mai</option>
              <option value="6">Juin</option>
              <option value="7">Juillet</option>
              <option value="8">Août</option>
              <option value="9">Septembre</option>
              <option value="10">Octobre</option>
              <option value="11">Novembre</option>
              <option value="12">Décembre</option>
            </select>
          </div>

          <div class="form-group">
            <label for="annee" class="form-label">
              <span class="label-icon"></span>
              Année
            </label>
            <input 
              id="annee"
              v-model="annee" 
              type="number"
              class="form-input"
              placeholder="2025" 
              min="2000" 
              max="2100" 
              required 
            />
          </div>
        </div>

        <button type="submit" class="submit-button">
          <span class="button-icon"></span>
          <span class="button-text">Afficher la fiche de paie</span>
          <span class="button-arrow">→</span>
        </button>

      </form>
    </div>
  </div>
</template>
