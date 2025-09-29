import {createRouter, createWebHashHistory} from 'vue-router'
import StudentPage from '../views/StudentPage.vue'
import CoursePage from '../views/CoursePage.vue'
import EnrollmentPage from '../views/EnrollmentPage.vue'
const rountes = [
    {path:"/", name:"StudentPage",  component:StudentPage},
    {path:"/course", name:"CoursePage",  component:CoursePage},
    {path:"/enrollment", name:"EnrollmentPage",  component:EnrollmentPage},
]
const router = createRouter({
  history: createWebHashHistory(),
  routes: rountes
});

export default router;