// Exercise 13: Debugging and Testing
// Module: Module 1 - JavaScript
// Description: Logs fetch payload details to support Chrome DevTools Console and Network debugging.

function logPayload(payload) {
  console.log('Outgoing payload:', payload);
}

logPayload({ event: 'Community Meetup', status: 'draft' });