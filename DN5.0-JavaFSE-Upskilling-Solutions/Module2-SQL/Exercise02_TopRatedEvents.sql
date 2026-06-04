-- Exercise 02: Top Rated Events
-- Module: Module 2 - SQL
-- Question: Find the highest average rated events with at least 10 feedback submissions.
SELECT e.event_name, AVG(f.rating) AS avg_rating, COUNT(*) AS feedback_count
FROM Events e
JOIN Feedback f ON f.event_id = e.event_id
GROUP BY e.event_id, e.event_name
HAVING COUNT(*) >= 10
ORDER BY avg_rating DESC, e.event_name;