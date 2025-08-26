-- Insert Membership Tiers
INSERT INTO membership_tiers (name, benefits)
VALUES
  ('Silver', 'Basic access, monthly newsletter'),
  ('Gold', 'Priority support, exclusive discounts'),
  ('Platinum', 'All benefits, premium support, free merchandise');

-- Insert Membership Plans (linking to tiers by their IDs)
-- NOTE: IDs will auto-increment (1 = Silver, 2 = Gold, 3 = Platinum)
INSERT INTO membership_plans (name, price, tier_id)
VALUES
  ('Silver Monthly', 9.99, 1),
  ('Gold Monthly', 19.99, 2),
  ('Platinum Monthly', 29.99, 3);

-- Insert Users
INSERT INTO users (name, email)
VALUES
  ('John Doe', 'john@example.com'),
  ('Jane Smith', 'jane@example.com');

-- Insert Orders (referencing user IDs from above)
-- Only sample order, do NOT set order ID
INSERT INTO orders (order_date, total_value, user_id)
VALUES
  (CURRENT_DATE, 19.99, 1);

-- Insert Memberships (linking user to plan)
-- Only initial membership
INSERT INTO memberships (user_id, plan_id, start_date, end_date)
VALUES
  (1, 2, CURRENT_DATE, CURRENT_DATE + INTERVAL '30 days');
