-- ============================================
-- FLOWERS ONLINE - SAMPLE DATA
-- Run this in MySQL Workbench or command line
-- USE flowershop;
-- ============================================

-- ── PRODUCTS ──
INSERT INTO product (name, description, category, price_small, price_medium, price_large, image_url) VALUES
('Red Rose Bouquet', 'Classic red roses perfect for expressing love and romance', 'Love', 299, 499, 799, 'https://images.unsplash.com/photo-1548460173-9e4b4e4e4e4e?w=400'),
('Sunflower Delight', 'Bright and cheerful sunflowers to light up any room', 'Birthday', 249, 399, 649, 'https://images.unsplash.com/photo-1597848212624-a19eb35e2651?w=400'),
('Pink Lily Bunch', 'Elegant pink lilies for special celebrations', 'Marriage', 349, 549, 899, 'https://images.unsplash.com/photo-1490750967868-88df5691cc5e?w=400'),
('White Orchid Basket', 'Pure white orchids symbolizing new beginnings', 'Grand-Opening', 499, 799, 1199, 'https://images.unsplash.com/photo-1566907225472-514215c9e6e4?w=400'),
('Mixed Wildflowers', 'Colorful mix of seasonal wildflowers', 'Birthday', 199, 349, 549, 'https://images.unsplash.com/photo-1487530811015-780780169993?w=400'),
('Purple Lavender Bunch', 'Soothing lavender bouquet for get well wishes', 'Get-Well-Soon', 279, 449, 699, 'https://images.unsplash.com/photo-1499002238440-d264edd596ec?w=400'),
('White Chrysanthemum', 'Peaceful white chrysanthemums for solemn occasions', 'Sympathy', 299, 499, 749, 'https://images.unsplash.com/photo-1508610048659-a06b669e3321?w=400'),
('Tulip Rainbow Mix', 'Vibrant mix of colorful tulips for joyful moments', 'Birthday', 329, 529, 829, 'https://images.unsplash.com/photo-1520763185298-1b434c919102?w=400'),
('Peach Rose Arrangement', 'Soft peach roses for anniversaries and romance', 'Love', 399, 649, 999, 'https://images.unsplash.com/photo-1455659817273-f96807779a8a?w=400'),
('Grand Opening Arch', 'Stunning floral arrangement for grand openings', 'Grand-Opening', 999, 1499, 2499, 'https://images.unsplash.com/photo-1561181286-d3fee7d55364?w=400');

-- ── LOCATIONS ──
INSERT INTO location (shop_name, address, city, country, phone) VALUES
('Flowers Online - MG Road', '12, MG Road, Brigade Junction', 'Bangalore', 'India', '080-41234567'),
('Flowers Online - Connaught Place', '45, Connaught Place, Block A', 'New Delhi', 'India', '011-23456789'),
('Flowers Online - Bandra West', '78, Linking Road, Bandra West', 'Mumbai', 'India', '022-34567890'),
('Flowers Online - Anna Nagar', '23, 2nd Avenue, Anna Nagar', 'Chennai', 'India', '044-45678901'),
('Flowers Online - Salt Lake', '56, Sector V, Salt Lake City', 'Kolkata', 'India', '033-56789012'),
('Flowers Online - Jubilee Hills', '89, Road No. 36, Jubilee Hills', 'Hyderabad', 'India', '040-67890123'),
('Flowers Online - CG Road', '34, CG Road, Navrangpura', 'Ahmedabad', 'India', '079-78901234'),
('Flowers Online - FC Road', '67, FC Road, Shivajinagar', 'Pune', 'India', '020-89012345'),
('Flowers Online - Park Street', '11, Park Street, Esplanade', 'Kolkata', 'India', '033-90123456'),
('Flowers Online - Indiranagar', '100 Feet Road, Indiranagar', 'Bangalore', 'India', '080-01234567');
