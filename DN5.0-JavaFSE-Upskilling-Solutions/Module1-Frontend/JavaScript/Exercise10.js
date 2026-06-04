// Exercise 10: Modern JavaScript Features (ES6+)
// Module: Module 1 - JavaScript
// Description: Uses default parameters, destructuring, and spread to manage event lists.

function formatEvent({ name, city = 'Unknown City' }) {
  return `${name} - ${city}`;
}

const originalEvents = [{ name: 'Cleanup Drive', city: 'Chennai' }];
const copiedEvents = [...originalEvents, { name: 'Book Fair', city: 'Bengaluru' }];

console.log(formatEvent(copiedEvents[0]));