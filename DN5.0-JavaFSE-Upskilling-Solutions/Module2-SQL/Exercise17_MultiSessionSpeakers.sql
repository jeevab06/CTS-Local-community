-- Exercise 17: Multi-Session Speakers
-- Module: Module 2 - SQL
-- Question: List speakers who handle more than one session.
SELECT speaker_name, COUNT(*) AS session_count
FROM Sessions
GROUP BY speaker_name
HAVING COUNT(*) > 1
ORDER BY session_count DESC, speaker_name;