-- Exercise 04: Peak Session Hours
-- Module: Module 2 - SQL
-- Question: Show sessions scheduled between 10 AM and 12 PM for each event.
SELECT e.event_name, s.session_title, s.start_time, s.end_time
FROM Sessions s
JOIN Events e ON e.event_id = s.event_id
WHERE s.start_time >= '10:00:00'
  AND s.start_time < '12:00:00'
ORDER BY e.event_name, s.start_time;