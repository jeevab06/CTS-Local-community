// Exercise 5: Objects and Prototypes
// Module: Module 1 - JavaScript
// Description: Uses a constructor, prototype method, and Object.entries for event details.

function Event(title, seats) {
  this.title = title;
  this.seats = seats;
}

Event.prototype.checkAvailability = function () {
  return this.seats > 0 ? 'Seats available' : 'Fully booked';
};

const communityEvent = new Event('Volunteer Meet', 12);
console.log(communityEvent.checkAvailability());
console.log(Object.entries(communityEvent));