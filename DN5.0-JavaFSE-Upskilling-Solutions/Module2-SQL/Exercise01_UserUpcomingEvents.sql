-- Exercise 01: User Upcoming Events
-- Module: Module 2 - SQL
-- Question: Find upcoming events a user is registered for in their city, sorted by date.
SELECT e.event_name, e.event_date, e.city
FROM Users u
JOIN Registrations r ON r.user_id = u.user_id
JOIN Events e ON e.event_id = r.event_id
WHERE u.user_id = 1
  AND e.city = u.city
  AND e.event_date > CURRENT_DATE
ORDER BY e.event_date;