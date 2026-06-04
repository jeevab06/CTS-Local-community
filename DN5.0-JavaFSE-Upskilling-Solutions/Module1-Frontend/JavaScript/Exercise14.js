// Exercise 14: jQuery and JS Frameworks
// Module: Module 1 - JavaScript
// Description: Uses jQuery click and fade effects when available, and notes why React or Vue can scale this UI.

window.addEventListener('DOMContentLoaded', function () {
  if (window.jQuery) {
    $('#registerBtn').click(function () {
      $('#eventCards').fadeIn(220).addClass('pulse-ring');
    });
    $('.event-card').fadeOut(0).fadeIn(300).css({ transform: 'translateY(0)' });
  }

  const cards = document.querySelectorAll('.event-card');
  cards.forEach(function (card, index) {
    card.style.transition = 'transform 180ms ease, box-shadow 180ms ease';
    card.style.animationDelay = index * 80 + 'ms';
    card.addEventListener('mouseenter', function () {
      card.style.transform = 'translateY(-4px) scale(1.01)';
      card.style.boxShadow = '0 20px 36px rgba(15, 23, 42, 0.12)';
    });
    card.addEventListener('mouseleave', function () {
      card.style.transform = 'translateY(0) scale(1)';
      card.style.boxShadow = '';
    });
  });

  // React or Vue would help when portal state and reusable cards grow beyond simple page scripting.
});