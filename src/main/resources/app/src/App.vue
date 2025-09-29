<template>
  <div id="app">
    <header>
      <nav>
        <!-- Router navigation links -->
        <router-link to="/">Student Page</router-link> |
        <router-link to="/course">Course Page</router-link> |
        <router-link to="/enrollment">Enrollment Page</router-link>

      </nav>
    </header>

    <!-- Main content: this is where your page gets injected -->
    <main>
      <router-view />
    </main>
  </div>
</template>
<script>
export default {
  name: "App",
};
</script>