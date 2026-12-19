-- Insert an expired payment for testing
INSERT INTO payments (
    status,
    booking_id,
    session_url,
    session_id,
    amount_to_pay,
    is_deleted,
    created_at,
    updated_at
) VALUES (
             'EXPIRED',
             1,
             'https://dummy.url',
             'session_12345',
             100.00,
             FALSE,
             NOW() - INTERVAL '10' DAY,
             NOW() - INTERVAL '1' DAY
         );
