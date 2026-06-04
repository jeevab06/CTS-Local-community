-- Exercise 10: Feedback Gap
-- Module: Module 2 - SQL
-- Question: Find events that have registrations but zero feedback.
SELECT e.event_name
FROM Events e
JOIN Registrations r ON r.event_id = e.event_id
LEFT JOIN Feedback f ON f.event_id = e.event_id
GROUP BY e.event_id, e.event_name
HAVING COUNT(r.registration_id) > 0 AND COUNT(f.feedback_id) = 0
ORDER BY e.event_name;