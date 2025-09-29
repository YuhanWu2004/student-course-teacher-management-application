<template>
  <div id="app">
    <!--Global Nvigetion -->
    <header>
      <h1>My Student App</h1>
      <nav>
        <router-link to="/">Home</router-link>
        <router-link to="/students">Studentts</router-link>
      </nav>
    </header>

    <main>
      <!-- This is where the current page loads -->
      <router-view />
    </main>
  </div>
</template>


<script