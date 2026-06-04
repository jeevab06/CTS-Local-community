-- Exercise 25: Events Without Sessions
-- Module: Module 2 - SQL
-- Question: Find events that do not have any sessions scheduled.
SELECT e.event_name
FROM Events e
LEFT JOIN Sessions s ON s.event_id = e.event_id
GROUP BY e.event_id, e.event_name
HAVING COUNT(s.session_id) = 0
ORDER BY e.event_name;