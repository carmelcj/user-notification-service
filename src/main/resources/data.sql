-- ============================================================
--  data.sql  –  Sample seed data for user_notification_db
--  Uses INSERT IGNORE so re-running on restart is safe.
-- ============================================================

-- ──────────────────────────────────────────────────────────────
-- 1. USERS
-- ──────────────────────────────────────────────────────────────
INSERT IGNORE INTO users (id, name, email, phone, created_at, updated_at) VALUES
(1, 'John Doe',     'john.doe@example.com',     '+919876543210', NOW(), NOW()),
(2, 'Jane Smith',   'jane.smith@example.com',   '+919812345678', NOW(), NOW()),
(3, 'Ravi Kumar',   'ravi.kumar@example.com',   '+917896541230', NOW(), NOW()),
(4, 'Priya Sharma', 'priya.sharma@example.com', '+916789012345', NOW(), NOW()),
(5, 'Alex Brown',   'alex.brown@example.com',   '+918901234567', NOW(), NOW());


-- ──────────────────────────────────────────────────────────────
-- 2. NOTIFICATION PREFERENCES
--    Every user gets all 3 channels; mix of enabled / disabled
--    to exercise the business rules.
-- ──────────────────────────────────────────────────────────────

-- User 1 – John: EMAIL ✅  SMS ❌  PUSH ❌
INSERT IGNORE INTO notification_preferences (id, user_id, notification_type, enabled, created_at, updated_at) VALUES
(1,  1, 'EMAIL', true,  NOW(), NOW()),
(2,  1, 'SMS',   false, NOW(), NOW()),
(3,  1, 'PUSH',  false, NOW(), NOW()),

-- User 2 – Jane: EMAIL ✅  SMS ✅  PUSH ❌
(4,  2, 'EMAIL', true,  NOW(), NOW()),
(5,  2, 'SMS',   true,  NOW(), NOW()),
(6,  2, 'PUSH',  false, NOW(), NOW()),

-- User 3 – Ravi: all channels ENABLED
(7,  3, 'EMAIL', true,  NOW(), NOW()),
(8,  3, 'SMS',   true,  NOW(), NOW()),
(9,  3, 'PUSH',  true,  NOW(), NOW()),

-- User 4 – Priya: all channels DISABLED (default state)
(10, 4, 'EMAIL', false, NOW(), NOW()),
(11, 4, 'SMS',   false, NOW(), NOW()),
(12, 4, 'PUSH',  false, NOW(), NOW()),

-- User 5 – Alex: PUSH only ✅
(13, 5, 'EMAIL', false, NOW(), NOW()),
(14, 5, 'SMS',   false, NOW(), NOW()),
(15, 5, 'PUSH',  true,  NOW(), NOW());


-- ──────────────────────────────────────────────────────────────
-- 3. NOTIFICATION HISTORY
--    Covers SENT & FAILED across all three channel types
-- ──────────────────────────────────────────────────────────────

-- ── User 1 (John) ────────────────────────────────────────────
INSERT IGNORE INTO notification_history (id, user_id, notification_type, message, status, failure_reason, sent_at) VALUES
(1,  1, 'EMAIL', 'Welcome to Stackly! Your account is ready.',                        'SENT',   NULL,                                             NOW()),
(2,  1, 'SMS',   'Your OTP is 482910. Valid for 5 minutes.',                          'FAILED', 'Notification channel is disabled for this user', NOW()),
(3,  1, 'EMAIL', 'Your order #10021 has been confirmed.',                             'SENT',   NULL,                                             NOW()),
(4,  1, 'PUSH',  'Flash sale! 30% off on all items until midnight.',                 'FAILED', 'Notification channel is disabled for this user', NOW());

-- ── User 2 (Jane) ────────────────────────────────────────────
INSERT IGNORE INTO notification_history (id, user_id, notification_type, message, status, failure_reason, sent_at) VALUES
(5,  2, 'EMAIL', 'Your subscription has been renewed successfully.',                 'SENT',   NULL,                                             NOW()),
(6,  2, 'SMS',   'Your delivery is out for delivery. ETA: 3 PM.',                    'SENT',   NULL,                                             NOW()),
(7,  2, 'PUSH',  'New message from support team.',                                   'FAILED', 'Notification channel is disabled for this user', NOW()),
(8,  2, 'SMS',   'Your OTP is 739201. Do not share with anyone.',                    'SENT',   NULL,                                             NOW());

-- ── User 3 (Ravi – all channels on) ──────────────────────────
INSERT IGNORE INTO notification_history (id, user_id, notification_type, message, status, failure_reason, sent_at) VALUES
(9,  3, 'EMAIL', 'Invoice #INV-2025-0045 is available for download.',                'SENT',   NULL,                                             NOW()),
(10, 3, 'SMS',   'Your account password was changed successfully.',                  'SENT',   NULL,                                             NOW()),
(11, 3, 'PUSH',  'Ravi, your reward points expire in 3 days!',                       'SENT',   NULL,                                             NOW()),
(12, 3, 'EMAIL', 'Your profile was updated. If this was not you, contact support.',  'SENT',   NULL,                                             NOW());

-- ── User 4 (Priya – all channels off) ────────────────────────
INSERT IGNORE INTO notification_history (id, user_id, notification_type, message, status, failure_reason, sent_at) VALUES
(13, 4, 'EMAIL', 'Please verify your email address.',                                'FAILED', 'Notification channel is disabled for this user', NOW()),
(14, 4, 'SMS',   'Your OTP is 112358.',                                              'FAILED', 'Notification channel is disabled for this user', NOW()),
(15, 4, 'PUSH',  'You have a new friend request.',                                   'FAILED', 'Notification channel is disabled for this user', NOW());

-- ── User 5 (Alex – PUSH only) ────────────────────────────────
INSERT IGNORE INTO notification_history (id, user_id, notification_type, message, status, failure_reason, sent_at) VALUES
(16, 5, 'PUSH',  'Alex, your report is ready to view.',                              'SENT',   NULL,                                             NOW()),
(17, 5, 'EMAIL', 'Your weekly digest is here.',                                      'FAILED', 'Notification channel is disabled for this user', NOW()),
(18, 5, 'SMS',   'Reminder: Your appointment is tomorrow at 10 AM.',                'FAILED', 'Notification channel is disabled for this user', NOW()),
(19, 5, 'PUSH',  'Limited offer: Upgrade to Pro for free this weekend.',             'SENT',   NULL,                                             NOW());