import { createRouter, createWebHistory } from 'vue-router'
import EmployeForm from './components/EmployeForm.vue'
import ResultPage from './components/ResultPage.vue'

const routes = [
  { path: '/', component: EmployeForm },
  { path: '/result/:idEmploye/:mois/:annee', component: ResultPage, props: true }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
