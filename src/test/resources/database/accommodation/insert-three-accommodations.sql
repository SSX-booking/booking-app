INSERT INTO addresses (id, street, city, state, country, postal_code, latitude, longitude)
VALUES
    (1, 'Serednefontanskaya 12', 'Odesa', 'Odesa', 'Ukraine', '65039', 46.4775, 30.7326),
    (2, 'Shevchenko Ave 45', 'Lviv', 'Lviv', 'Ukraine', '79000', 49.8397, 24.0297),
    (3, 'Khreshchatyk 22', 'Kyiv', 'Kyiv', 'Ukraine', '01001', 50.4501, 30.5234);

INSERT INTO accommodations (id, name, type, size, daily_rate, availability, address_id)
VALUES
    (1, 'Odesa Beach House', 'HOUSE', '250', 150.00, 3, 1),
    (2, 'Lviv Cozy Apartment', 'APARTMENT', '80', 90.00, 5, 2),
    (3, 'Kyiv Downtown Hotel', 'CONDO', '500', 300.00, 10, 3);

INSERT INTO accommodation_amenities (accommodation_id, amenities)
VALUES
    (1, 'WiFi'),
    (1, 'Breakfast'),
    (1, 'Pool'),

    (2, 'WiFi'),
    (2, 'Kitchen'),

    (3, 'WiFi'),
    (3, 'Gym'),
    (3, 'Spa'),
    (3, 'Restaurant');
