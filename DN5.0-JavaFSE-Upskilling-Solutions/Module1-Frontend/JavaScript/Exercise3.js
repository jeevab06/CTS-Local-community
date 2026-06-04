// Exercise 3: Conditionals, Loops, and Error Handling
// Module: Module 1 - JavaScript
// Description: Filters event states, iterates a list, and wraps registration logic in try-catch.

const eventList = [
  { name: 'Cleanup Drive', status: 'upcoming' },
  { name: 'Old Workshop', status: 'past' },
  { name: 'Music Fest', status: 'full' }
];

eventList.forEach(function (eventItem) {
  if (eventItem.status === 'upcoming') {
    console.log(`${eventItem.name} is available.`);
  } else if (eventItem.status === 'full') {
    console.log(`${eventItem.name} is full.`);
  } else {
    console.log(`${eventItem.name} has already happened.`);
  }
});

try {
  const registration = JSON.parse('{"name":"Asha"}');
  console.log(`Registered: ${registration.name}`);
} catch (error) {
  console.error('Registration failed', error);
}