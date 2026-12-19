INSERT INTO payments (id, status, booking_id, session_url, session_id, amount_to_pay)
VALUES (1, 'PENDING', 1, 'http://example.com/session1', 'sess_1', 100.00);

INSERT INTO payments (id, status, booking_id, session_url, session_id, amount_to_pay)
VALUES (2, 'COMPLETED', 2, 'http://example.com/session2', 'sess_2', 150.00);

INSERT INTO payments (id, status, booking_id, session_url, session_id, amount_to_pay)
VALUES (3, 'EXPIRED', 3, 'http://example.com/session3', 'sess_3', 200.00);
