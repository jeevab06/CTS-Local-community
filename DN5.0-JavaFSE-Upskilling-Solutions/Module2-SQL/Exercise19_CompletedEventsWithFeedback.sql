-- Exercise 19: Completed Events with Feedback
-- Module: Module 2 - SQL
-- Question: Show completed events with total registrations and average feedback rating.
SELECT e.event_name,
       COUNT(DISTINCT r.registration_id) AS total_registrations,
       AVG(f.rating) AS average_rating
FROM Events e
LEFT JOIN Registrations r ON r.event_id = e.event_id
LEFT JOIN Feedback f ON f.event_id = e.event_id
WHERE e.status = 'completed'
GROUP BY e.event_id, e.event_name
ORDER BY e.event_name;