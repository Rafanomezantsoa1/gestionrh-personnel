<script>
export default {
  props: ['idEmploye', 'mois', 'annee'],

  data() {
    return {
      salaire: null,
      loading: true,
      error: null
    };
  },

  async mounted() {
    try {
      const [
        infoRes,
        baseRes,
        retenuRes,
        heureSupRes,
        irsaRes,
        brutRes,
        totalRes,
        detailRes
      ] = await Promise.all([
        fetch(`http://localhost:8020/api/employe/${this.idEmploye}/${this.mois}/${this.annee}/PosteEmploye`).then(r => r.json()),
        fetch(`http://localhost:8020/api/salaire/${this.idEmploye}/${this.mois}/${this.annee}/salaireBase`).then(r => r.json()),
        fetch(`http://localhost:8020/api/salaire/${this.idEmploye}/${this.mois}/${this.annee}/retenuSurAbsence`).then(r => r.json()),
        fetch(`http://localhost:8020/api/salaire/${this.idEmploye}/${this.mois}/${this.annee}/tauxHeureSup`).then(r => r.json()),
        fetch(`http://localhost:8020/api/salaire/${this.idEmploye}/${this.mois}/${this.annee}/irsaTranche`).then(r => r.json()),
        fetch(`http://localhost:8020/api/salaire/${this.idEmploye}/${this.mois}/${this.annee}/salaireBrut`).then(r => r.json()),
        fetch(`http://localhost:8020/api/salaire/${this.idEmploye}/${this.mois}/${this.annee}/retenuTotal`).then(r => r.json()),
        fetch(`http://localhost:8020/api/salaire/${this.idEmploye}/${this.mois}/${this.annee}/details`).then(r => r.json())
      ]);

      this.salaire = {
        info: infoRes || {},
        salaireBase: baseRes?.montant ?? 0,
        retenuAbsence: retenuRes?.montant ?? 0,
        heureSup: heureSupRes?.indemnite ?? 0,
        irsa: irsaRes ?? {},
        salaireBrut: brutRes?.montant ?? 0,
        retenuTotal: totalRes ?? 0,
        cnaps: detailRes?.cnaps ?? 0,
        ostie: detailRes?.ostie ?? 0,
        salaireNet: detailRes?.salaireNet ?? 0
      };

    } catch (err) {
      console.error(err);
      this.error = "Impossible de récupérer les données. Vérifiez que le backend est lancé.";
    } finally {
      this.loading = false;
    }
  }
};
</script>

<template>
  <div class="page-wrapper">
    <div class="fiche-container">

      <div class="header-section">
        <h1 class="title">FICHE DE PAIE</h1>
        <div class="period">{{ mois }}/{{ annee }}</div>
        <div class="employee-id">Employé N° {{ idEmploye }}</div>
      </div>

      <div v-if="loading" class="status-message loading">
        <div class="spinner"></div>
        Chargement des données...
      </div>

      <div v-if="error" class="status-message error">
        {{ error }}
      </div>

      <div v-if="!loading && salaire" class="content-wrapper">

        <!-- Carte Info Employé -->
        <div class="card info-card">
          <div class="card-header">
            <h2>Informations Employé</h2>
          </div>
          <div class="card-body">
            <div class="info-grid">
              <div class="info-item">
                <span class="info-label">Nom</span>
                <span class="info-value">{{ salaire.info.nom }}</span>
              </div>
              <div class="info-item">
                <span class="info-label">Prénom</span>
                <span class="info-value">{{ salaire.info.prenom }}</span>
              </div>
              <div class="info-item full-width">
                <span class="info-label">Poste</span>
                <span class="info-value">{{ salaire.info.poste }}</span>
              </div>
            </div>
          </div>
        </div>

        <!-- Carte Rémunérations -->
        <div class="card remuneration-card">
          <div class="card-header">
            <h2>Rémunérations</h2>
          </div>
          <div class="card-body">
            <div class="line-item">
              <span class="item-label">Salaire de base</span>
              <span class="item-value">{{ salaire.salaireBase.toLocaleString() }} Ar</span>
            </div>
            <div class="line-item">
              <span class="item-label">Heures supplémentaires</span>
              <span class="item-value positive">+ {{ salaire.heureSup.toLocaleString() }} Ar</span>
            </div>
            <div class="line-item total-line">
              <span class="item-label">Salaire Brut</span>
              <span class="item-value total-value">{{ salaire.salaireBrut.toLocaleString() }} Ar</span>
            </div>
          </div>
        </div>

        <!-- Carte Retenues -->
        <div class="card retenues-card">
          <div class="card-header">
            <h2>Retenues</h2>
          </div>
          <div class="card-body">
            <div class="line-item">
              <span class="item-label">Retenu sur absence</span>
              <span class="item-value negative">- {{ salaire.retenuAbsence.toLocaleString() }} Ar</span>
            </div>

            <div class="line-item">
              <span class="item-label">IRSA (Total)</span>
              <span class="item-value negative">- {{ salaire.irsa.totalIrsa?.toLocaleString() || 0 }} Ar</span>
            </div>

            <div v-if="salaire.irsa.tranches" class="tranches-detail">
              <div 
                v-for="t in salaire.irsa.tranches"
                :key="t.libelle"
                class="line-item sub-item"
              >
                <span class="item-label sub-label">{{ t.libelle }}</span>
                <span class="item-value sub-value">{{ t.montant.toLocaleString() }} Ar</span>
              </div>
            </div>

            <div class="line-item total-line">
              <span class="item-label">Retenues Totales</span>
              <span class="item-value total-value negative">- {{ salaire.retenuTotal.toLocaleString() }} Ar</span>
            </div>
          </div>
        </div>

        <!-- Carte Salaire Net - GRAND FORMAT -->
        <div class="card net-card">
          <div class="card-header">
            <h2>Salaire Net</h2>
          </div>
          <div class="card-body">
            <div class="line-item">
              <span class="item-label">CNaPS (1%)</span>
              <span class="item-value">{{ salaire.cnaps.toLocaleString() }} Ar</span>
            </div>

            <div class="line-item">
              <span class="item-label">OSTIE (1%)</span>
              <span class="item-value">{{ salaire.ostie.toLocaleString() }} Ar</span>
            </div>

            <div class="net-final">
              <div class="net-label">Salaire Net à Payer</div>
              <div class="net-amount">{{ salaire.salaireNet.toLocaleString() }} Ar</div>
            </div>
          </div>
        </div>

      </div>

    </div>
  </div>
</template>
