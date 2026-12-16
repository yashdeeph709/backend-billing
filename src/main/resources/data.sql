INSERT INTO speciality (id, name, experience_start, experience_end, fees) VALUES
 (1,'Ortho', 0, 19, 800.0),
 (2,'Ortho', 20, 30, 1000.0),
 (3,'Ortho', 31, 100, 1500.0),
 (4,'Cardio', 0, 19, 1000.0),
 (5,'Cardio', 20, 30, 1500.0),
 (6,'Cardio', 31, 100, 2000.0) ON CONFLICT (id) DO NOTHING;
