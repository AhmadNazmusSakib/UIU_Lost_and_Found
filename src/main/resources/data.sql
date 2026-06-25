-- ============================================
-- Seed Data for UIU Lost and Found
-- ============================================

-- Seed Users
INSERT INTO app_user (username, password, name, role) VALUES
    ('rashed', 'password123', 'Rashed Ahmed', 'USER'),
    ('hasan', 'password123', 'Hasan Mahmud', 'USER'),
    ('admin', 'admin123', 'Admin User', 'ADMIN');

-- Seed Items (associated with reporters)
INSERT INTO item (title, description, status, location, created_at, approved, collected, reported_by) VALUES
    ('Blue Backpack',        'Dark blue Adidas backpack with a red keychain. Has textbooks inside.', 'LOST',  'Library - 2nd Floor',       '2024-01-15 09:30:00', TRUE, FALSE, 'rashed'),
    ('iPhone 14 (Black)',    'Black iPhone 14 with a cracked screen protector. No case.',           'LOST',  'Cafeteria',                  '2024-01-16 12:00:00', TRUE, FALSE, 'rashed'),
    ('Student ID Card',      'ID card found near the main gate. Name: Rashed Ahmed, Dept: CSE.',   'FOUND', 'Main Gate',                  '2024-01-17 08:15:00', TRUE, FALSE, 'hasan'),
    ('Water Bottle',         'Blue Stanley water bottle with stickers on it.',                      'FOUND', 'Gym / Sports Complex',       '2024-01-18 14:45:00', TRUE, FALSE, 'hasan'),
    ('Glasses (Reading)',    'Black-framed reading glasses in a brown case.',                        'LOST',  'Lecture Hall B - Room 204',  '2024-01-19 11:20:00', TRUE, FALSE, 'rashed'),
    ('Umbrella (Red)',       'A red umbrella with a wooden handle. Left in classroom.',              'FOUND', 'Classroom Block A',          '2024-01-20 16:00:00', TRUE, FALSE, 'hasan'),
    ('Laptop Charger',       'Dell laptop charger (65W). White cable, slightly worn at the end.',   'LOST',  'Computer Lab 3',             '2024-01-21 10:00:00', TRUE, FALSE, 'rashed'),
    ('AirPods Pro (White)',  'Apple AirPods Pro in white case. Found on a bench outside.',          'FOUND', 'Garden / Outdoor Seating',   '2024-01-22 13:30:00', TRUE, FALSE, 'hasan'),
    ('Lab Report (Pending)', 'A lab report notebook found in Chemistry lab. PENDING approval.',     'FOUND', 'Chemistry Lab',              '2024-01-23 10:00:00', FALSE, FALSE, 'rashed');
