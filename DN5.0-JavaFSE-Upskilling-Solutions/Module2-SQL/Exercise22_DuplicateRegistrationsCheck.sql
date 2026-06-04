-- Exercise 22: Duplicate Registrations Check
-- Module: Module 2 - SQL
-- Question: Detect users who registered more than once for the same event.
SELECT u.full_name, e.event_name, COUNT(*) AS duplicate_count
FROM Registrations r
JOIN Users u ON u.user_id = r.user_id
JOIN Events e ON e.event_id = r.event_id
GROUP BY u.full_name, e.event_name
HAVING COUNT(*) > 1
ORDER BY duplicate_count DESC, u.full_name;