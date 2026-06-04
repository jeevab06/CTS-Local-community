-- Exercise 03: Inactive Users
-- Module: Module 2 - SQL
-- Question: List users with no registrations in the last 90 days.
SELECT u.user_id, u.full_name, u.city
FROM Users u
LEFT JOIN Registrations r
  ON r.user_id = u.user_id
 AND r.registered_at >= DATE_SUB(CURRENT_DATE, INTERVAL 90 DAY)
WHERE r.registration_id IS NULL;