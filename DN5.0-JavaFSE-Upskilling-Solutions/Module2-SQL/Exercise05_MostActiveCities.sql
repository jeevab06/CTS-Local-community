-- Exercise 05: Most Active Cities
-- Module: Module 2 - SQL
-- Question: Find the top 5 cities by distinct user registrations.
SELECT u.city, COUNT(DISTINCT r.user_id) AS distinct_registrations
FROM Users u
JOIN Registrations r ON r.user_id = u.user_id
GROUP BY u.city
ORDER BY distinct_registrations DESC, u.city
LIMIT 5;