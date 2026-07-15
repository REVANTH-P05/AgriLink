-- AgriLink Database Schema (PostgreSQL for Supabase)
-- This SQL file sets up tables, types, triggers, and basic schema rules.

-- 1. Profiles Table (Linked to Supabase Auth.users)
CREATE TABLE IF NOT EXISTS public.profiles (
    id UUID PRIMARY KEY, -- Mapped to auth.users.id
    full_name VARCHAR(150) NOT NULL,
    role VARCHAR(20) NOT NULL CHECK (role IN ('FARMER', 'BUYER', 'ADMIN')),
    region VARCHAR(100) NOT NULL,
    district VARCHAR(100) NOT NULL,
    municipality VARCHAR(100) NOT NULL,
    address_details TEXT NOT NULL,
    phone VARCHAR(20) NOT NULL,
    password VARCHAR(100) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL
);

-- Enable RLS for Profiles
ALTER TABLE public.profiles ENABLE ROW LEVEL SECURITY;

CREATE POLICY "Allow public select access to profiles" ON public.profiles
    FOR SELECT USING (true);

CREATE POLICY "Allow individual update to own profile" ON public.profiles
    FOR UPDATE USING (auth.uid() = id);


-- 2. Product Categories Table
CREATE TABLE IF NOT EXISTS public.product_categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT
);

-- Seed Categories
INSERT INTO public.product_categories (name, description) VALUES
('Vegetables', 'Fresh green leafy vegetables, tubers, and roots'),
('Fruits', 'Seasonal and local fresh fruits'),
('Grains & Cereals', 'Wheat, rice, barley, and maize'),
('Dairy & Poultry', 'Farm fresh milk, cheese, eggs, and organic poultry')
ON CONFLICT (name) DO NOTHING;


-- 3. Products Table (Marketplace Listings)
CREATE TABLE IF NOT EXISTS public.products (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    farmer_id UUID NOT NULL REFERENCES public.profiles(id) ON DELETE CASCADE,
    category_id INT NOT NULL REFERENCES public.product_categories(id) ON DELETE RESTRICT,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    price_per_unit NUMERIC(12,2) NOT NULL CHECK (price_per_unit >= 0),
    unit VARCHAR(20) NOT NULL CHECK (unit IN ('KG', 'TON', 'BAG', 'BOX', 'PIECE')),
    quantity_available NUMERIC(12,2) NOT NULL CHECK (quantity_available >= 0),
    image_url TEXT, -- Changed to TEXT for Base64 storage
    status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE' CHECK (status IN ('AVAILABLE', 'SOLD_OUT', 'ARCHIVED')),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL
);


-- 4. Equipment Categories Table
CREATE TABLE IF NOT EXISTS public.equipment_categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT
);

-- Seed Equipment Categories
INSERT INTO public.equipment_categories (name, description) VALUES
('Tractors', 'Heavy tractors and motor implements'),
('Harvesting', 'Harvesters, threshers, and combiners'),
('Irrigation Tools', 'Pumps, pipes, and sprinkler accessories'),
('Hand Tools', 'Spades, shovels, rakes, and manual plows')
ON CONFLICT (name) DO NOTHING;


-- 5. Equipment Table (For Rental Listings)
CREATE TABLE IF NOT EXISTS public.equipment (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    farmer_id UUID NOT NULL REFERENCES public.profiles(id) ON DELETE CASCADE,
    category_id INT NOT NULL REFERENCES public.equipment_categories(id) ON DELETE RESTRICT,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    rental_price_per_day NUMERIC(12,2) NOT NULL CHECK (rental_price_per_day >= 0),
    image_url TEXT, -- Changed to TEXT for Base64 storage
    is_available BOOLEAN NOT NULL DEFAULT true,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL
);


-- 6. Equipment Bookings Table
CREATE TABLE IF NOT EXISTS public.equipment_bookings (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    equipment_id UUID NOT NULL REFERENCES public.equipment(id) ON DELETE CASCADE,
    buyer_id UUID NOT NULL REFERENCES public.profiles(id) ON DELETE RESTRICT,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL CHECK (end_date >= start_date),
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'ACCEPTED', 'REJECTED', 'COMPLETED')),
    total_amount NUMERIC(12,2) NOT NULL CHECK (total_amount >= 0),
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL
);


-- 7. Resource Categories Table (For exchange/donation)
CREATE TABLE IF NOT EXISTS public.resource_categories (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT
);

-- Seed Resource Categories
INSERT INTO public.resource_categories (name, description) VALUES
('Seeds', 'Excess crop seeds for sowing'),
('Fertilizers', 'Organic compost or manure excess stock'),
('Animal Feed', 'Hay, grains, and dry feeds'),
('Farming Advice', 'Books, manuals, or training guidelines')
ON CONFLICT (name) DO NOTHING;


-- 8. Resources Table
CREATE TABLE IF NOT EXISTS public.resources (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES public.profiles(id) ON DELETE CASCADE,
    category_id INT NOT NULL REFERENCES public.resource_categories(id) ON DELETE RESTRICT,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    quantity VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL CHECK (type IN ('EXCHANGE', 'DONATION')),
    needed_in_return VARCHAR(200), -- Nullable, only relevant if type is EXCHANGE
    image_url TEXT, -- Changed to TEXT for Base64 storage
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING', 'ACCEPTED', 'REJECTED', 'COMPLETED')),
    requester_id UUID REFERENCES public.profiles(id) ON DELETE SET NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL
);


-- 9. Community Posts Table
CREATE TABLE IF NOT EXISTS public.posts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL REFERENCES public.profiles(id) ON DELETE CASCADE,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    category VARCHAR(50) NOT NULL CHECK (category IN ('Crop Advice', 'Equipment', 'Marketplace', 'Irrigation', 'Livestock', 'General Discussion')),
    image_url TEXT, -- Changed to TEXT for Base64 storage
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL
);


-- 10. Comments Table
CREATE TABLE IF NOT EXISTS public.comments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    post_id UUID NOT NULL REFERENCES public.posts(id) ON DELETE CASCADE,
    user_id UUID NOT NULL REFERENCES public.profiles(id) ON DELETE CASCADE,
    content TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL
);


-- 11. Likes Table
CREATE TABLE IF NOT EXISTS public.likes (
    post_id UUID REFERENCES public.posts(id) ON DELETE CASCADE,
    user_id UUID REFERENCES public.profiles(id) ON DELETE CASCADE,
    PRIMARY KEY (post_id, user_id)
);


-- 12. Orders Table
CREATE TABLE IF NOT EXISTS public.orders (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    buyer_id UUID NOT NULL REFERENCES public.profiles(id) ON DELETE RESTRICT,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    total_amount NUMERIC(12,2) NOT NULL CHECK (total_amount >= 0),
    delivery_region VARCHAR(100) NOT NULL,
    delivery_district VARCHAR(100) NOT NULL,
    delivery_municipality VARCHAR(100) NOT NULL,
    delivery_address TEXT NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE DEFAULT NOW() NOT NULL
);


-- 13. Order Items Table
CREATE TABLE IF NOT EXISTS public.order_items (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    order_id UUID NOT NULL REFERENCES public.orders(id) ON DELETE CASCADE,
    product_id UUID NOT NULL REFERENCES public.products(id) ON DELETE RESTRICT,
    quantity NUMERIC(12,2) NOT NULL CHECK (quantity > 0),
    price_at_purchase NUMERIC(12,2) NOT NULL CHECK (price_at_purchase >= 0)
);
