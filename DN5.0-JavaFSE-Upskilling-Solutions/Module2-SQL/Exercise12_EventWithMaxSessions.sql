-- Exercise 12: Event with Maximum Sessions
-- Module: Module 2 - SQL
-- Question: Find the event or events with the highest session count.
WITH session_counts AS (
  SELECT e.event_id, e.event_name, COUNT(s.session_id) AS session_count
  FROM Events e
  LEFT JOIN Sessions s ON s.event_id = e.event_id
  GROUP BY e.event_id, e.event_name
)
SELECT event_name, session_count
FROM session_counts
WHERE session_count = (SELECT MAX(session_count) FROM session_counts);