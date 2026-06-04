// Exercise 6: Arrays and Methods
// Module: Module 1 - JavaScript
// Description: Adds, filters, and maps events for display cards.

const events = ['Music Night', 'Food Drive'];
events.push('Workshop Day');

const musicEvents = events.filter(function (eventName) {
  return eventName.toLowerCase().includes('music');
});

const cards = events.map(function (eventName) {
  return `<div class="event-card">${eventName}</div>`;
});

console.log(musicEvents);
console.log(cards);