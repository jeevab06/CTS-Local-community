-- Exercise 13: Average Rating per City
-- Module: Module 2 - SQL
-- Question: Calculate the average feedback rating for each city.
SELECT e.city, AVG(f.rating) AS average_rating
FROM Feedback f
JOIN Events e ON e.event_id = f.event_id
GROUP BY e.city
ORDER BY average_rating DESC, e.city;