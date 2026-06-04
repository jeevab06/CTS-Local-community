// Exercise 1: JavaScript Basics & Setup
// Module: Module 1 - JavaScript
// Description: Logs the welcome message and shows a load-time alert for the community portal.

console.log('Welcome to the Community Portal');

if (window.location.pathname.endsWith('Exercise1.html')) {
  window.addEventListener('load', function () {
    alert('Welcome to the Community Portal');

    const banner = document.createElement('div');
    banner.textContent = 'Community pulse is live';
    banner.style.position = 'fixed';
    banner.style.inset = '1rem 1rem auto auto';
    banner.style.padding = '0.7rem 1rem';
    banner.style.borderRadius = '999px';
    banner.style.background = 'linear-gradient(135deg, #17324d, #f97316)';
    banner.style.color = '#fff';
    banner.style.boxShadow = '0 16px 30px rgba(15, 23, 42, 0.2)';
    banner.style.zIndex = '9999';
    banner.style.opacity = '0';
    banner.style.transform = 'translateY(-8px)';
    banner.style.transition = 'opacity 220ms ease, transform 220ms ease';
    document.body.appendChild(banner);

    requestAnimationFrame(function () {
      banner.style.opacity = '1';
      banner.style.transform = 'translateY(0)';
    });

    window.setTimeout(function () {
      banner.style.opacity = '0';
      banner.style.transform = 'translateY(-8px)';
      window.setTimeout(function () {
        banner.remove();
      }, 240);
    }, 2200);
  });
}