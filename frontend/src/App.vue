<script setup>
import { ref } from 'vue'

const code = ref('')
const analysis = ref('')
const error = ref('')
const loading = ref(false)

async function analyze() {
  error.value = ''
  analysis.value = ''
  loading.value = true
  try {
    const res = await fetch('/api/analyses', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ code: code.value })
    })
    if (!res.ok) throw new Error(`Could not analyze the code (error ${res.status}).`)
    analysis.value = (await res.json()).analysis
  } catch (e) {
    error.value = e.message
  } finally {
    loading.value = false
  }
}
</script>

<template>
  <main>
    <h1>COBOL Modernization Assistant</h1>
    <textarea v-model="code" rows="16" placeholder="Paste a COBOL snippet"></textarea>
    <button :disabled="loading || !code.trim()" @click="analyze">
      {{ loading ? 'Analyzing...' : 'Analyze' }}
    </button>
    <p v-if="error" class="error">{{ error }}</p>
    <pre v-if="analysis">{{ analysis }}</pre>
  </main>
</template>

<style>
body { font-family: system-ui, sans-serif; margin: 0; }
main { max-width: 860px; margin: 0 auto; padding: 24px; }
textarea { width: 100%; box-sizing: border-box; font-family: monospace; }
button { margin-top: 12px; padding: 10px 24px; }
pre { white-space: pre-wrap; background: #f4f4f4; padding: 16px; }
.error { color: #b00020; }
</style>
