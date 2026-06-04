// Exercise 7: DOM Manipulation
// Module: Module 1 - JavaScript
// Description: Builds event cards and updates the UI when users register or cancel.

function renderEventCard(containerSelector, title) {
  const container = document.querySelector(containerSelector);
  if (!container) {
    return;
  }
  const card = document.createElement('article');
  card.className = 'event-card';
  card.style.padding = '0.95rem 1rem';
  card.style.borderRadius = '1rem';
  card.style.marginTop = '0.75rem';
  card.style.background = 'linear-gradient(180deg, rgba(255, 255, 255, 0.96), rgba(243, 247, 251, 0.92))';
  card.style.border = '1px solid rgba(15, 118, 110, 0.15)';
  card.style.boxShadow = '0 16px 32px rgba(15, 23, 42, 0.08)';
  card.style.transition = 'transform 180ms ease, box-shadow 180ms ease';
  card.innerHTML = '<strong>' + title + '</strong><div style="color:#4f6478; margin-top:0.25rem;">Tap register to reserve your spot.</div>';

  card.addEventListener('mouseenter', function () {
    card.style.transform = 'translateY(-3px)';
    card.style.boxShadow = '0 20px 40px rgba(15, 23, 42, 0.12)';
  });

  card.addEventListener('mouseleave', function () {
    card.style.transform = 'translateY(0)';
    card.style.boxShadow = '0 16px 32px rgba(15, 23, 42, 0.08)';
  });

  container.appendChild(card);
}

function updateRegistrationStatus(message) {
  const status = document.querySelector('#registrationStatus');
  if (status) {
    status.textContent = message;
    status.style.padding = '0.75rem 0.9rem';
    status.style.borderRadius = '0.9rem';
    status.style.background = 'rgba(15, 118, 110, 0.1)';
    status.style.color = '#0f766e';
    status.animate([
      { transform: 'scale(0.98)', opacity: 0.6 },
      { transform: 'scale(1)', opacity: 1 }
    ], { duration: 220, easing: 'ease-out' });
  }
}

if (window.location.pathname.endsWith('Exercise7.html')) {
  window.addEventListener('DOMContentLoaded', function () {
    const noteField = document.querySelector('#note');
    const eventType = document.querySelector('#eventType');
    const visitorName = document.querySelector('#visitorName');
    const saveButton = document.querySelector('#savePreference');
    const clearButton = document.querySelector('#clearStorage');
    const savedPreference = document.querySelector('#savedPreference');
    const passTitle = document.querySelector('#passTitle');
    const passType = document.querySelector('#passType');
    const passNote = document.querySelector('#passNote');

    function renderSavedPreference() {
      const saved = JSON.parse(localStorage.getItem('communityPreference') || 'null');

      if (!saved) {
        if (savedPreference) savedPreference.textContent = 'Nothing saved yet';
        if (passType) passType.textContent = 'Community Pass';
        if (passTitle) passTitle.textContent = 'Pick an event';
        if (passNote) passNote.textContent = 'Your saved choice appears here after you press Save.';
        return;
      }

      if (eventType) eventType.value = saved.eventType;
      if (visitorName) visitorName.value = saved.name;
      if (noteField) noteField.value = saved.note;
      if (savedPreference) savedPreference.textContent = saved.eventType;
      if (passType) passType.textContent = saved.name ? saved.name + "'s Pass" : 'Saved Pass';
      if (passTitle) passTitle.textContent = saved.eventType;
      if (passNote) passNote.textContent = saved.note || 'No note saved yet.';
      updateRegistrationStatus('Restored your saved preference from localStorage.');
    }

    if (noteField) {
      window.addEventListener('beforeunload', function (event) {
        if (noteField.value.trim().length > 0) {
          event.preventDefault();
          event.returnValue = 'You have an unfinished form.';
        }
      });
    }

    if (saveButton && eventType) {
      saveButton.addEventListener('click', function () {
        const preference = {
          eventType: eventType.value,
          name: visitorName ? visitorName.value.trim() : '',
          note: noteField ? noteField.value.trim() : ''
        };

        localStorage.setItem('communityPreference', JSON.stringify(preference));
        renderSavedPreference();
        updateRegistrationStatus('Saved to localStorage: ' + preference.eventType + '.');
      });
    }

    if (clearButton) {
      clearButton.addEventListener('click', function () {
        localStorage.removeItem('communityPreference');
        if (visitorName) visitorName.value = '';
        if (noteField) noteField.value = '';
        renderSavedPreference();
        updateRegistrationStatus('Storage cleared. Ready for a new preference.');
      });
    }

    renderEventCard('#eventCards', 'Neighborhood Art Fair');
    renderEventCard('#eventCards', 'Food Market Meetup');
    renderEventCard('#eventCards', 'Skill Workshop Studio');
    updateRegistrationStatus('Ready to capture community energy.');
    renderSavedPreference();
  });
}
