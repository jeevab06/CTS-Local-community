-- Exercise 06: Event Resource Summary
-- Module: Module 2 - SQL
-- Question: Count PDFs, images, and links per event.
SELECT e.event_name,
       SUM(CASE WHEN r.resource_type = 'PDF' THEN 1 ELSE 0 END) AS pdf_count,
       SUM(CASE WHEN r.resource_type = 'IMAGE' THEN 1 ELSE 0 END) AS image_count,
       SUM(CASE WHEN r.resource_type = 'LINK' THEN 1 ELSE 0 END) AS link_count
FROM Events e
LEFT JOIN Resources r ON r.event_id = e.event_id
GROUP BY e.event_id, e.event_name
ORDER BY e.event_name;