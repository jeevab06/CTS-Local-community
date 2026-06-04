// Exercise 2: Syntax, Data Types, and Operators
// Module: Module 1 - JavaScript
// Description: Demonstrates const, let, template literals, and increment/decrement operators.

const eventName = 'Community Music Night';
const eventDate = '2026-07-18';
let seats = 50;

const eventInfo = `${eventName} is scheduled for ${eventDate} with ${seats} seats.`;
console.log(eventInfo);
seats++;
seats--;
console.log(`Updated seats: ${seats}`);