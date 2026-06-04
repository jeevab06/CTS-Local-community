// Exercise 8: Event Handling
// Module: Module 1 - JavaScript
// Description: Wires click, change, and keydown handlers for quick portal interactions.

window.addEventListener('DOMContentLoaded', function () {
  const registerButton = document.querySelector('#registerBtn');
  const categorySelect = document.querySelector('#categoryFilter');
  const searchInput = document.querySelector('#searchByName');

  if (registerButton) {
    registerButton.onclick = function () {
      console.log('Register button clicked');
    };
  }

  if (categorySelect) {
    categorySelect.onchange = function () {
      console.log(`Category selected: ${this.value}`);
    };
  }

  if (searchInput) {
    searchInput.onkeydown = function (event) {
      console.log(`Searching for: ${event.key}`);
    };
  }
});