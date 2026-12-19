INSERT INTO bookings (id, accommodation_id, check_in_date, check_out_date, status, user_id)
VALUES (1, 1, CURRENT_DATE + INTERVAL '3' DAY, CURRENT_DATE + INTERVAL '7' DAY, 'PENDING', 1);

INSERT INTO bookings (id, accommodation_id, check_in_date, check_out_date, status, user_id)
VALUES (2, 1, CURRENT_DATE + INTERVAL '5' DAY, CURRENT_DATE + INTERVAL '10' DAY, 'PENDING', 1);

INSERT INTO bookings (id, accommodation_id, check_in_date, check_out_date, status, user_id)
VALUES (3, 1, CURRENT_DATE + INTERVAL '1' DAY, CURRENT_DATE + INTERVAL '4' DAY, 'PENDING', 1);
