-- Exercise 24: Average Session Duration per Event
-- Module: Module 2 - SQL
-- Question: Calculate the average session duration in minutes for each event.
SELECT e.event_name,
       AVG(TIMESTAMPDIFF(MINUTE, s.start_time, s.end_time)) AS avg_session_duration_minutes
FROM Events e
JOIN Sessions s ON s.event_id = e.event_id
GROUP BY e.event_id, e.event_name
ORDER BY avg_session_duration_minutes DESC, e.event_name;