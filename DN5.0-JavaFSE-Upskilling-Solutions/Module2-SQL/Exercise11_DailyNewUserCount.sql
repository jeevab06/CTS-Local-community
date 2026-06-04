-- Exercise 11: Daily New User Count
-- Module: Module 2 - SQL
-- Question: Count users created each day in the last 7 days.
SELECT created_at, COUNT(*) AS new_user_count
FROM Users
WHERE created_at >= DATE_SUB(CURRENT_DATE, INTERVAL 7 DAY)
GROUP BY created_at
ORDER BY created_at;