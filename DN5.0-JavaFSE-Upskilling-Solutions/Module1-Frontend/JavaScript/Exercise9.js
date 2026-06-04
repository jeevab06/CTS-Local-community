// Exercise 9: Async JS, Promises, Async/Await
// Module: Module 1 - JavaScript
// Description: Demonstrates mock fetch flows with promise chains and async/await.

const mockEndpoint = 'https://jsonplaceholder.typicode.com/todos/1';

if (window.location.pathname.endsWith('Exercise9.html')) {
  function ensureLoader() {
    let loader = document.querySelector('#loadingSpinner');
    if (!loader) {
      loader = document.createElement('div');
      loader.id = 'loadingSpinner';
      loader.hidden = true;
      loader.textContent = 'Loading event intelligence...';
      loader.style.position = 'fixed';
      loader.style.bottom = '1rem';
      loader.style.right = '1rem';
      loader.style.padding = '0.75rem 1rem';
      loader.style.borderRadius = '999px';
      loader.style.background = 'rgba(23, 50, 77, 0.95)';
      loader.style.color = '#fff';
      loader.style.boxShadow = '0 16px 30px rgba(15, 23, 42, 0.2)';
      document.body.appendChild(loader);
    }
    return loader;
  }

  const loader = ensureLoader();

  fetch(mockEndpoint)
    .then(function (response) {
      return response.json();
    })
    .then(function (data) {
      console.log('Promise result', data);
    })
    .catch(function (error) {
      console.error('Fetch failed', error);
    });

  async function loadMockData() {
    if (loader) {
      loader.hidden = false;
    }
    try {
      const response = await fetch(mockEndpoint);
      const data = await response.json();
      console.log('Async result', data);
    } catch (error) {
      console.error('Async fetch failed', error);
    } finally {
      if (loader) {
        loader.hidden = true;
      }
    }
  }

  loadMockData();
}