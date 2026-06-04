-- Exercise 14: Most Registered Events
-- Module: Module 2 - SQL
-- Question: Return the top 3 events by registration count.
SELECT e.event_name, COUNT(r.registration_id) AS registration_count
FROM Events e
LEFT JOIN Registrations r ON r.event_id = e.event_id
GROUP BY e.event_id, e.event_name
ORDER BY registration_count DESC, e.event_name
LIMIT 3;