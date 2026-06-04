-- Exercise 21: Top Feedback Providers
-- Module: Module 2 - SQL
-- Question: Show the top 5 users by number of feedback entries.
SELECT u.full_name, COUNT(f.feedback_id) AS feedback_count
FROM Users u
JOIN Feedback f ON f.user_id = u.user_id
GROUP BY u.user_id, u.full_name
ORDER BY feedback_count DESC, u.full_name
LIMIT 5;