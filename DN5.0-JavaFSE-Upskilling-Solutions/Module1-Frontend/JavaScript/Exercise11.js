// Exercise 11: Working with Forms
// Module: Module 1 - JavaScript
// Description: Reads form elements, prevents default submission, and validates input inline.

window.addEventListener('DOMContentLoaded', function () {
  const form = document.querySelector('#communityForm');
  if (!form) {
    return;
  }

  const status = document.querySelector('#formStatus');

  function showFieldError(field, message) {
    if (!field) {
      return;
    }
    field.setAttribute('aria-invalid', 'true');
    field.style.borderColor = '#f97316';
    field.style.boxShadow = '0 0 0 4px rgba(249, 115, 22, 0.12)';
    if (status) {
      status.textContent = message;
      status.style.color = '#9a3412';
    }
  }

  function clearFieldError(field) {
    if (!field) {
      return;
    }
    field.removeAttribute('aria-invalid');
    field.style.borderColor = '';
    field.style.boxShadow = '';
  }

  form.addEventListener('submit', function (event) {
    event.preventDefault();
    const { name, email, selectedEvent } = form.elements;
    if (!name.value.trim()) {
      showFieldError(name, 'Please enter your name.');
      return;
    }
    if (!email.value.includes('@')) {
      showFieldError(email, 'Please enter a valid email address.');
      return;
    }
    if (!selectedEvent.value) {
      showFieldError(selectedEvent, 'Choose an event before submitting.');
      return;
    }

    clearFieldError(name);
    clearFieldError(email);
    clearFieldError(selectedEvent);

    if (status) {
      status.textContent = `${name.value} signed up for ${selectedEvent.value} using ${email.value}`;
      status.style.color = '#0f766e';
      status.animate([
        { transform: 'translateY(6px)', opacity: 0.4 },
        { transform: 'translateY(0)', opacity: 1 }
      ], { duration: 240, easing: 'ease-out' });
    }
  });
});