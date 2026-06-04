-- Exercise 08: Sessions per Upcoming Event
-- Module: Module 2 - SQL
-- Question: List upcoming events with the number of sessions scheduled.
SELECT e.event_name, e.event_date, COUNT(s.session_id) AS session_count
FROM Events e
LEFT JOIN Sessions s ON s.event_id = e.event_id
WHERE e.event_date > CURRENT_DATE
GROUP BY e.event_id, e.event_name, e.event_date
ORDER BY e.event_date;