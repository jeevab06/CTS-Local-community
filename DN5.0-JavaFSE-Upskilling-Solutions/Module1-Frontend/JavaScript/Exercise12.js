// Exercise 12: AJAX & Fetch API
// Module: Module 1 - JavaScript
// Description: Posts registration data to a mock API and simulates network latency.

async function submitRegistration(payload) {
  const resultArea = document.querySelector('#ajaxResult');
  if (resultArea) {
    resultArea.textContent = 'Submitting...';
  }

  try {
    await new Promise(function (resolve) {
      setTimeout(resolve, 800);
    });
    const response = await fetch('https://jsonplaceholder.typicode.com/posts', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(payload)
    });
    if (resultArea) {
      resultArea.textContent = response.ok ? 'Registration saved successfully' : 'Registration failed';
    }
  } catch (error) {
    if (resultArea) {
      resultArea.textContent = 'Registration failed';
    }
  }
}