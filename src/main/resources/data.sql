INSERT INTO addresses (address_id, apartment_number, street, city, state, zip_code)
VALUES
    (1, 'W1100', '40 W Burlington Avenue', 'Chicago', 'IL', '66543'),
    (2, 'J1109', '9 John Wayne Street', 'Akron', 'OH', '44132'),
    (3, 'Y819', '7501 MLK Boulevard', 'Chicago', 'IL', '66031');

INSERT INTO apartments (apartment_id, apartment_number, property_name, floor_no, size_sqft, number_of_rooms, address_id)
VALUES
    (1, 'W1100', 'Bells Court', 14, 1050, 2, 1),
    (2, 'J1109', 'The Galleria', 1, 960, 1, 2),
    (3, 'Y819', 'Bells Court', 18, 2100, 2, 3);

INSERT INTO tenants (tenant_id, first_name, last_name, phone_number, email)
VALUES
    (1, 'Ben', 'Klein', '(480) 123-1355', NULL),
    (2, 'Jackie', 'Oatley', '(414) 998-0112', 'joatley@mail.com');

INSERT INTO leases (lease_id, lease_number, start_date, end_date, monthly_rental_rate, apartment_id, tenant_id)
VALUES
    (1, 'D0187-18775', '2021-10-01', '2022-09-30', 2750.00, 1, 1),
    (2, 'W1736-16542', '2022-08-15', '2024-02-14', 1700.00, 2, 2),
    (3, 'DD001-14420', '2022-10-01', '2023-09-30', 2975.00, 1, 1),
    (4, 'PZ162-00179', '2023-10-01', '2024-09-30', 2575.00, 1, 1);

SELECT setval(pg_get_serial_sequence('tenants', 'tenant_id'), (SELECT COALESCE(MAX(tenant_id), 1) FROM tenants));
SELECT setval(pg_get_serial_sequence('leases', 'lease_id'), (SELECT COALESCE(MAX(lease_id), 1) FROM leases));
