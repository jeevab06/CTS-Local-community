-- Exercise 23: Registration Trends
-- Module: Module 2 - SQL
-- Question: Show month-wise registration counts over the last 12 months.
SELECT DATE_FORMAT(registered_at, '%Y-%m') AS registration_month,
       COUNT(*) AS registration_count
FROM Registrations
WHERE registered_at >= DATE_SUB(CURRENT_DATE, INTERVAL 12 MONTH)
GROUP BY DATE_FORMAT(registered_at, '%Y-%m')
ORDER BY registration_month;