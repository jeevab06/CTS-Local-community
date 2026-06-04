// Exercise 4: Functions, Scope, Closures, Higher-Order Functions
// Module: Module 1 - JavaScript
// Description: Defines reusable portal functions and uses a closure to count registrations.

function addEvent(eventList, eventItem) {
  eventList.push(eventItem);
  return eventList;
}

function registerUser(userName, eventName) {
  return `${userName} registered for ${eventName}`;
}

function filterEventsByCategory(events, category, callback) {
  return callback(events.filter(function (eventItem) {
    return eventItem.category === category;
  }));
}

function createCategoryCounter() {
  let totalRegistrations = 0;
  return function () {
    totalRegistrations += 1;
    return totalRegistrations;
  };
}

const countRegistrations = createCategoryCounter();
console.log(registerUser('Priya', 'Community Dance'));
console.log(countRegistrations());
console.log(filterEventsByCategory([{ category: 'music' }, { category: 'sports' }], 'music', function (items) {
  return items.length;
}));