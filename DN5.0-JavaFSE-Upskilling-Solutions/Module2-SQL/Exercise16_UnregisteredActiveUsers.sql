-- Exercise 16: Unregistered Active Users
-- Module: Module 2 - SQL
-- Question: Find accounts created in the last 30 days with no registrations.
SELECT u.user_id, u.full_name, u.city
FROM Users u
LEFT JOIN Registrations r ON r.user_id = u.user_id
WHERE u.created_at >= DATE_SUB(CURRENT_DATE, INTERVAL 30 DAY)
  AND r.registration_id IS NULL
ORDER BY u.full_name;