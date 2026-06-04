-- Exercise 0: Schema and Sample Data for Local Community Event Portal
-- Module: Module 2 - SQL
-- Description: Creates the Users, Events, Sessions, Registrations, Feedback, and Resources tables with sample data.

DROP TABLE IF EXISTS Resources;
DROP TABLE IF EXISTS Feedback;
DROP TABLE IF EXISTS Registrations;
DROP TABLE IF EXISTS Sessions;
DROP TABLE IF EXISTS Events;
DROP TABLE IF EXISTS Users;

CREATE TABLE Users (
  user_id INT PRIMARY KEY,
  full_name VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  city VARCHAR(60) NOT NULL,
  created_at DATE NOT NULL,
  is_active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE Events (
  event_id INT PRIMARY KEY,
  event_name VARCHAR(120) NOT NULL,
  organizer_id INT NOT NULL,
  city VARCHAR(60) NOT NULL,
  event_date DATE NOT NULL,
  status VARCHAR(20) NOT NULL,
  FOREIGN KEY (organizer_id) REFERENCES Users(user_id)
);

CREATE TABLE Sessions (
  session_id INT PRIMARY KEY,
  event_id INT NOT NULL,
  speaker_name VARCHAR(100) NOT NULL,
  session_title VARCHAR(150) NOT NULL,
  start_time TIME NOT NULL,
  end_time TIME NOT NULL,
  FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

CREATE TABLE Registrations (
  registration_id INT PRIMARY KEY,
  user_id INT NOT NULL,
  event_id INT NOT NULL,
  registered_at DATE NOT NULL,
  FOREIGN KEY (user_id) REFERENCES Users(user_id),
  FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

CREATE TABLE Feedback (
  feedback_id INT PRIMARY KEY,
  user_id INT NOT NULL,
  event_id INT NOT NULL,
  rating INT NOT NULL,
  comments VARCHAR(255),
  feedback_date DATE NOT NULL,
  FOREIGN KEY (user_id) REFERENCES Users(user_id),
  FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

CREATE TABLE Resources (
  resource_id INT PRIMARY KEY,
  event_id INT NOT NULL,
  resource_type VARCHAR(20) NOT NULL,
  resource_url VARCHAR(255) NOT NULL,
  uploaded_at DATE NOT NULL,
  FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

INSERT INTO Users (user_id, full_name, email, city, created_at, is_active) VALUES
(1, 'Asha Kumar', 'asha@example.com', 'Chennai', '2026-05-28', TRUE),
(2, 'Ravi Menon', 'ravi@example.com', 'Chennai', '2026-05-20', TRUE),
(3, 'Priya Nair', 'priya@example.com', 'Bengaluru', '2026-05-15', TRUE),
(4, 'Arjun Das', 'arjun@example.com', 'Mumbai', '2026-04-20', TRUE),
(5, 'Meera Shah', 'meera@example.com', 'Pune', '2026-05-31', TRUE),
(6, 'Karan Rao', 'karan@example.com', 'Hyderabad', '2026-05-30', TRUE),
(7, 'Sneha Roy', 'sneha@example.com', 'Kolkata', '2026-06-01', TRUE),
(8, 'Vikram Iyer', 'vikram@example.com', 'Chennai', '2026-06-02', TRUE);

INSERT INTO Events (event_id, event_name, organizer_id, city, event_date, status) VALUES
(1001, 'Neighborhood Clean-Up Drive', 1, 'Chennai', '2026-06-10', 'upcoming'),
(1002, 'Local Music Night', 2, 'Bengaluru', '2026-05-25', 'completed'),
(1003, 'Community Skill Workshop', 3, 'Chennai', '2026-06-15', 'upcoming'),
(1004, 'Farmers Market Meetup', 4, 'Mumbai', '2026-05-18', 'completed'),
(1005, 'Volunteer Appreciation Day', 5, 'Pune', '2026-06-20', 'upcoming'),
(1006, 'City Health Camp', 6, 'Hyderabad', '2026-05-30', 'completed');

INSERT INTO Sessions (session_id, event_id, speaker_name, session_title, start_time, end_time) VALUES
(1, 1001, 'Anita', 'Cleanup Safety Briefing', '10:00:00', '10:45:00'),
(2, 1001, 'Anita', 'Waste Segregation Basics', '11:00:00', '11:45:00'),
(3, 1003, 'Rohit', 'Resume Writing Workshop', '10:15:00', '11:00:00'),
(4, 1003, 'Rohit', 'Interview Practice', '11:15:00', '12:00:00'),
(5, 1002, 'Leena', 'Opening Performance', '19:00:00', '20:00:00'),
(6, 1002, 'Sam', 'Acoustic Set', '20:15:00', '21:00:00'),
(7, 1002, 'Leena', 'Encore Session', '20:30:00', '21:15:00'),
(8, 1004, 'Farah', 'Market Vendor Talk', '09:00:00', '09:45:00'),
(9, 1006, 'Dr. Patel', 'Health Screening Tips', '10:30:00', '11:30:00');

INSERT INTO Registrations (registration_id, user_id, event_id, registered_at) VALUES
(1, 1, 1001, '2026-06-01'),
(2, 1, 1003, '2026-06-02'),
(3, 2, 1002, '2026-05-01'),
(4, 2, 1002, '2026-05-03'),
(5, 3, 1001, '2026-06-01'),
(6, 4, 1004, '2026-05-10'),
(7, 5, 1005, '2026-06-01'),
(8, 6, 1006, '2026-05-12'),
(9, 7, 1001, '2026-06-02'),
(10, 8, 1003, '2026-06-02'),
(11, 3, 1003, '2026-06-03');

INSERT INTO Feedback (feedback_id, user_id, event_id, rating, comments, feedback_date) VALUES
(1, 1, 1002, 5, 'Great musical performances.', '2026-05-25'),
(2, 2, 1002, 4, 'Well organized evening.', '2026-05-25'),
(3, 3, 1002, 5, 'Loved the atmosphere.', '2026-05-25'),
(4, 4, 1002, 4, 'Excellent crowd engagement.', '2026-05-25'),
(5, 5, 1002, 5, 'Amazing venue selection.', '2026-05-25'),
(6, 6, 1002, 4, 'Good sound system.', '2026-05-25'),
(7, 7, 1002, 5, 'Very enjoyable.', '2026-05-25'),
(8, 8, 1002, 4, 'Smooth registration.', '2026-05-25'),
(9, 1, 1002, 5, 'Would attend again.', '2026-05-25'),
(10, 2, 1002, 4, 'Friendly volunteers.', '2026-05-25'),
(11, 3, 1004, 2, 'Crowded and noisy.', '2026-05-18'),
(12, 4, 1004, 3, 'Average experience.', '2026-05-18'),
(13, 6, 1006, 5, 'Very helpful health camp.', '2026-05-30');

INSERT INTO Resources (resource_id, event_id, resource_type, resource_url, uploaded_at) VALUES
(1, 1001, 'PDF', 'https://example.com/clean-up-guide.pdf', '2026-06-01'),
(2, 1001, 'IMAGE', 'https://example.com/clean-up-banner.jpg', '2026-06-01'),
(3, 1001, 'LINK', 'https://example.com/cleanup-volunteer', '2026-06-01'),
(4, 1002, 'PDF', 'https://example.com/music-program.pdf', '2026-05-20'),
(5, 1002, 'LINK', 'https://example.com/music-night-info', '2026-05-20'),
(6, 1004, 'IMAGE', 'https://example.com/market-flyer.jpg', '2026-05-10');