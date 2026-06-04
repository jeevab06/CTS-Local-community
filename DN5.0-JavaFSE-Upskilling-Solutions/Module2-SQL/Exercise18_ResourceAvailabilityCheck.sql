-- Exercise 18: Resource Availability Check
-- Module: Module 2 - SQL
-- Question: Identify events with no uploaded resources.
SELECT e.event_name
FROM Events e
LEFT JOIN Resources r ON r.event_id = e.event_id
GROUP BY e.event_id, e.event_name
HAVING COUNT(r.resource_id) = 0
ORDER BY e.event_name;