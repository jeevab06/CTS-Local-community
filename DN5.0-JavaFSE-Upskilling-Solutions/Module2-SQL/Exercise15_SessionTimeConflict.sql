-- Exercise 15: Event Session Time Conflict
-- Module: Module 2 - SQL
-- Question: Detect overlapping sessions within the same event.
SELECT s1.event_id, e.event_name, s1.session_title AS session_one, s2.session_title AS session_two
FROM Sessions s1
JOIN Sessions s2
  ON s1.event_id = s2.event_id
 AND s1.session_id < s2.session_id
 AND s1.start_time < s2.end_time
 AND s2.start_time < s1.end_time
JOIN Events e ON e.event_id = s1.event_id
ORDER BY e.event_name;