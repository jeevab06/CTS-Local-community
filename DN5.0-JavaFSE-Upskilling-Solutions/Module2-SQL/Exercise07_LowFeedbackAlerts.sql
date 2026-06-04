-- Exercise 07: Low Feedback Alerts
-- Module: Module 2 - SQL
-- Question: Show feedback entries with ratings below 3, along with comments and event name.
SELECT u.full_name, e.event_name, f.rating, f.comments
FROM Feedback f
JOIN Users u ON u.user_id = f.user_id
JOIN Events e ON e.event_id = f.event_id
WHERE f.rating < 3
ORDER BY f.rating, e.event_name;