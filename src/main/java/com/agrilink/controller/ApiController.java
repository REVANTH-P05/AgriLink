package com.agrilink.controller;

import com.agrilink.model.*;
import com.agrilink.repository.*;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allow frontend requests from any origin
public class ApiController {

    @Autowired
    private ProfileRepository profileRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductCategoryRepository productCategoryRepository;
    @Autowired
    private EquipmentRepository equipmentRepository;
    @Autowired
    private EquipmentCategoryRepository equipmentCategoryRepository;
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private ResourceRepository resourceRepository;
    @Autowired
    private ResourceCategoryRepository resourceCategoryRepository;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;

    // Seed default categories and sample listings on application startup
    @PostConstruct
    @SuppressWarnings("null")
    public void seedDatabase() {
        if (productCategoryRepository.count() == 0) {
            productCategoryRepository
                    .save(new ProductCategory("Vegetables", "Fresh green leafy vegetables, tubers, and roots"));
            productCategoryRepository.save(new ProductCategory("Fruits", "Seasonal and local fresh fruits"));
            productCategoryRepository.save(new ProductCategory("Grains & Cereals", "Wheat, rice, barley, and maize"));
            productCategoryRepository
                    .save(new ProductCategory("Dairy & Poultry", "Farm fresh milk, cheese, eggs, and poultry"));
        }

        if (equipmentCategoryRepository.count() == 0) {
            equipmentCategoryRepository.save(new EquipmentCategory("Tractors", "Heavy tractors and motor implements"));
            equipmentCategoryRepository
                    .save(new EquipmentCategory("Harvesting", "Harvesters, threshers, and combiners"));
            equipmentCategoryRepository
                    .save(new EquipmentCategory("Irrigation Tools", "Pumps, pipes, and sprinkler accessories"));
            equipmentCategoryRepository
                    .save(new EquipmentCategory("Hand Tools", "Spades, shovels, rakes, and manual plows"));
        }

        if (resourceCategoryRepository.count() == 0) {
            resourceCategoryRepository.save(new ResourceCategory("Seeds", "Excess crop seeds for sowing"));
            resourceCategoryRepository
                    .save(new ResourceCategory("Fertilizers", "Organic compost or manure excess stock"));
            resourceCategoryRepository.save(new ResourceCategory("Animal Feed", "Hay, grains, and dry feeds"));
            resourceCategoryRepository
                    .save(new ResourceCategory("Farming Advice", "Books, manuals, or training guidelines"));
        }

        // Create a default admin user if none exists
        UUID adminId = UUID.fromString("00000000-0000-0000-0000-000000000000");
        if (!profileRepository.existsById(adminId)) {
            Profile admin = new Profile(adminId, "AgriLink Admin", "ADMIN", "Central", "District 1", "City Center",
                    "Admin Office", "6381717884", "revanth123");
            profileRepository.save(admin);
        }

        // Create a default farmer user for initial demo
        UUID farmerId = UUID.fromString("11111111-1111-1111-1111-111111111111");
        if (!profileRepository.existsById(farmerId)) {
            Profile farmer = new Profile(farmerId, "Rajesh Kumar", "FARMER", "North Region", "Lalitpur", "Godawari",
                    "Saraswati Farm, Ward 4", "9841234567", "rajesh123");
            profileRepository.save(farmer);

            // Seed sample products with realistic Rupee prices
            Product p1 = new Product();
            p1.setFarmerId(farmerId);
            p1.setCategoryId(1); // Vegetables
            p1.setTitle("Organic Red Potatoes");
            p1.setDescription("Freshly dug sweet red potatoes. Clean and sorted. Minimum order 50kg.");
            p1.setPricePerUnit(BigDecimal.valueOf(35.00));
            p1.setUnit("KG");
            p1.setQuantityAvailable(BigDecimal.valueOf(1500));
            p1.setImageUrl("https://images.unsplash.com/photo-1518977676601-b53f82aba655?w=500&q=80");
            productRepository.save(p1);

            Product p2 = new Product();
            p2.setFarmerId(farmerId);
            p2.setCategoryId(3); // Grains & Cereals
            p2.setTitle("Premium Basmati Rice");
            p2.setDescription("Long grain aromatic basmati rice, aged 1 year. Packaging in 25kg bags.");
            p2.setPricePerUnit(BigDecimal.valueOf(95.00));
            p2.setUnit("KG");
            p2.setQuantityAvailable(BigDecimal.valueOf(5000));
            p2.setImageUrl("https://images.unsplash.com/photo-1586201375761-83865001e31c?w=500&q=80");
            productRepository.save(p2);

            // Seed sample equipment with realistic Rupee rental rate
            Equipment eq1 = new Equipment();
            eq1.setFarmerId(farmerId);
            eq1.setCategoryId(1); // Tractors
            eq1.setName("John Deere Tractor 5050D");
            eq1.setDescription("50 HP tractor in excellent condition. Available with driver option for local farms.");
            eq1.setRentalPricePerDay(BigDecimal.valueOf(1800.00));
            eq1.setImageUrl("https://images.unsplash.com/photo-1592919505780-303950717480?w=500&q=80");
            eq1.setIsAvailable(true);
            equipmentRepository.save(eq1);

            // Seed sample community post
            Post post = new Post();
            post.setUserId(farmerId);
            post.setTitle("Best organic fertilizer for tomato farming?");
            post.setContent(
                    "Hello fellow farmers, I am expanding my tomato crop this season and looking to go 100% organic. Which composting techniques or animal manure blends have given you the best yields? Appreciate any tips!");
            post.setCategory("Crop Advice");
            post.setLikesCount(3);
            post = postRepository.save(post);

            Comment comment = new Comment();
            comment.setPostId(post.getId());
            comment.setUserId(adminId);
            comment.setContent(
                    "Welcome Rajesh! Vermicomposting combined with well-rotted chicken manure works wonders for tomatoes. They need high nitrogen in early growth, followed by potassium during fruit set.");
            commentRepository.save(comment);
        }

        // Create a second farmer user for initial demo
        UUID farmer2Id = UUID.fromString("33333333-3333-3333-3333-333333333333");
        if (!profileRepository.existsById(farmer2Id)) {
            Profile farmer2 = new Profile(farmer2Id, "Ramesh Singh", "FARMER", "East Region", "Jhapa", "Birtamod",
                    "Singh Farms, Ward 1", "9841112222", "ramesh123");
            profileRepository.save(farmer2);

            // Seed sample products under Ramesh
            Product p3 = new Product();
            p3.setFarmerId(farmer2Id);
            p3.setCategoryId(2); // Fruits
            p3.setTitle("Fresh Kashmiri Apples");
            p3.setDescription("Crisp and sweet apples, straight from Kashmiri orchards. Packed in boxes of 10kg.");
            p3.setPricePerUnit(BigDecimal.valueOf(140.00));
            p3.setUnit("KG");
            p3.setQuantityAvailable(BigDecimal.valueOf(800));
            p3.setImageUrl("https://images.unsplash.com/photo-1619546813926-a78fa6372cd2?w=500&q=80");
            productRepository.save(p3);
        }
    }

    // -----------------
    // AUTH & PROFILES MODULE
    // -----------------

    @PostMapping("/auth/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> payload) {
        try {
            String fullName = payload.get("fullName");
            String role = payload.get("role");
            if (role == null || (!role.equalsIgnoreCase("ADMIN") && !role.equalsIgnoreCase("FARMER"))) {
                role = "FARMER";
            }
            String region = payload.get("region");
            String district = payload.get("district");
            String municipality = payload.get("municipality");
            String addressDetails = payload.get("addressDetails");
            String phone = payload.get("phone");
            String password = payload.get("password");

            UUID userId = UUID.randomUUID(); // Mock user ID (in Supabase this maps to auth.uid())
            Profile profile = new Profile(userId, fullName, role, region, district, municipality, addressDetails, phone,
                    password);
            Profile saved = profileRepository.save(profile);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Registration failed: " + e.getMessage());
        }
    }

    @PostMapping("/auth/login")
    @SuppressWarnings("null")
    public ResponseEntity<?> login(@RequestBody Map<String, String> payload) {
        String phone = payload.get("phone");
        String password = payload.get("password");

        List<Profile> profiles = profileRepository.findAll();
        for (Profile p : profiles) {
            if (p.getPhone().equals(phone)) {
                if (p.getPassword().equals(password)) {
                    return ResponseEntity.ok(p);
                } else {
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect password. Please try again.");
                }
            }
        }

        // Fallback for Rajesh
        if (phone != null && phone.contains("98412")) {
            Optional<Profile> rajeshOpt = profileRepository
                    .findById(UUID.fromString("11111111-1111-1111-1111-111111111111"));
            if (rajeshOpt.isPresent()) {
                Profile rajesh = rajeshOpt.get();
                if (rajesh.getPassword().equals(password)) {
                    return ResponseEntity.ok(rajesh);
                } else {
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect password. Please try again.");
                }
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not registered. Please sign up.");
    }

    @GetMapping("/profiles/{id}")
    @SuppressWarnings("null")
    public ResponseEntity<Profile> getProfile(@PathVariable UUID id) {
        return profileRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/profiles")
    @SuppressWarnings("null")
    public ResponseEntity<Profile> updateProfile(@RequestBody Profile profile) {
        if (!profileRepository.existsById(profile.getId())) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(profileRepository.save(profile));
    }

    // -----------------
    // MARKETPLACE (PRODUCTS) MODULE
    // -----------------

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts() {
        return ResponseEntity.ok(productRepository.findAll());
    }

    @GetMapping("/products/categories")
    public ResponseEntity<List<ProductCategory>> getProductCategories() {
        return ResponseEntity.ok(productCategoryRepository.findAll());
    }

    @PostMapping("/products")
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        product.setId(UUID.randomUUID());
        return ResponseEntity.status(HttpStatus.CREATED).body(productRepository.save(product));
    }

    @PutMapping("/products/{id}")
    @SuppressWarnings("null")
    public ResponseEntity<Product> updateProduct(@PathVariable UUID id, @RequestBody Product productDetails) {
        return productRepository.findById(id).map(p -> {
            p.setTitle(productDetails.getTitle());
            p.setDescription(productDetails.getDescription());
            p.setPricePerUnit(productDetails.getPricePerUnit());
            p.setQuantityAvailable(productDetails.getQuantityAvailable());
            p.setUnit(productDetails.getUnit());
            p.setCategoryId(productDetails.getCategoryId());
            p.setStatus(productDetails.getStatus());
            p.setImageUrl(productDetails.getImageUrl());
            return ResponseEntity.ok(productRepository.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/products/{id}/toggle-stock")
    @SuppressWarnings("null")
    public ResponseEntity<Product> toggleProductStock(@PathVariable UUID id) {
        return productRepository.findById(id).map(p -> {
            if ("AVAILABLE".equalsIgnoreCase(p.getStatus())) {
                p.setStatus("SOLD_OUT");
            } else {
                p.setStatus("AVAILABLE");
                // Reset quantity to 100 if it was 0 when marking back in stock
                if (p.getQuantityAvailable().compareTo(BigDecimal.ZERO) == 0) {
                    p.setQuantityAvailable(BigDecimal.valueOf(100));
                }
            }
            return ResponseEntity.ok(productRepository.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/products/{id}")
    @SuppressWarnings("null")
    public ResponseEntity<?> deleteProduct(@PathVariable UUID id) {
        return productRepository.findById(id).map(p -> {
            productRepository.delete(p);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // -----------------
    // EQUIPMENT SHARING MODULE
    // -----------------

    @GetMapping("/equipment")
    public ResponseEntity<List<Equipment>> getEquipment() {
        return ResponseEntity.ok(equipmentRepository.findAll());
    }

    @GetMapping("/equipment/categories")
    public ResponseEntity<List<EquipmentCategory>> getEquipmentCategories() {
        return ResponseEntity.ok(equipmentCategoryRepository.findAll());
    }

    @PostMapping("/equipment")
    public ResponseEntity<Equipment> addEquipment(@RequestBody Equipment equipment) {
        equipment.setId(UUID.randomUUID());
        return ResponseEntity.status(HttpStatus.CREATED).body(equipmentRepository.save(equipment));
    }

    @PostMapping("/equipment/book")
    @SuppressWarnings("null")
    public ResponseEntity<Booking> bookEquipment(@RequestBody Booking booking) {
        booking.setId(UUID.randomUUID());
        booking.setStatus("PENDING");

        // Calculate total amount
        Optional<Equipment> eqOpt = equipmentRepository.findById(booking.getEquipmentId());
        if (eqOpt.isPresent()) {
            Equipment eq = eqOpt.get();
            long days = java.time.temporal.ChronoUnit.DAYS.between(booking.getStartDate(), booking.getEndDate());
            if (days <= 0)
                days = 1;
            booking.setTotalAmount(eq.getRentalPricePerDay().multiply(BigDecimal.valueOf(days)));
        } else {
            booking.setTotalAmount(BigDecimal.ZERO);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(bookingRepository.save(booking));
    }

    @GetMapping("/equipment/bookings/buyer/{buyerId}")
    public ResponseEntity<List<Booking>> getBuyerBookings(@PathVariable UUID buyerId) {
        return ResponseEntity.ok(bookingRepository.findByBuyerId(buyerId));
    }

    @GetMapping("/equipment/bookings/farmer/{farmerId}")
    @SuppressWarnings("null")
    public ResponseEntity<List<Booking>> getFarmerBookings(@PathVariable UUID farmerId) {
        List<Booking> allBookings = bookingRepository.findAll();
        List<Booking> farmerBookings = new ArrayList<>();
        for (Booking b : allBookings) {
            Optional<Equipment> eq = equipmentRepository.findById(b.getEquipmentId());
            if (eq.isPresent() && eq.get().getFarmerId().equals(farmerId)) {
                farmerBookings.add(b);
            }
        }
        return ResponseEntity.ok(farmerBookings);
    }

    @PostMapping("/equipment/bookings/{bookingId}/status")
    @SuppressWarnings("null")
    public ResponseEntity<Booking> updateBookingStatus(@PathVariable UUID bookingId,
            @RequestBody Map<String, String> payload) {
        String status = payload.get("status");
        return bookingRepository.findById(bookingId).map(b -> {
            b.setStatus(status);
            bookingRepository.save(b);

            // If booking is accepted, update equipment availability
            if ("ACCEPTED".equalsIgnoreCase(status)) {
                equipmentRepository.findById(b.getEquipmentId()).ifPresent(eq -> {
                    eq.setIsAvailable(false);
                    equipmentRepository.save(eq);
                });
            } else if ("COMPLETED".equalsIgnoreCase(status) || "REJECTED".equalsIgnoreCase(status)) {
                equipmentRepository.findById(b.getEquipmentId()).ifPresent(eq -> {
                    eq.setIsAvailable(true);
                    equipmentRepository.save(eq);
                });
            }
            return ResponseEntity.ok(b);
        }).orElse(ResponseEntity.notFound().build());
    }

    // -----------------
    // RESOURCE EXCHANGE MODULE
    // -----------------

    @GetMapping("/resources")
    public ResponseEntity<List<Resource>> getResources() {
        return ResponseEntity.ok(resourceRepository.findAll());
    }

    @GetMapping("/resources/categories")
    public ResponseEntity<List<ResourceCategory>> getResourceCategories() {
        return ResponseEntity.ok(resourceCategoryRepository.findAll());
    }

    @PostMapping("/resources")
    public ResponseEntity<Resource> addResource(@RequestBody Resource resource) {
        resource.setId(UUID.randomUUID());
        resource.setStatus("PENDING");
        return ResponseEntity.status(HttpStatus.CREATED).body(resourceRepository.save(resource));
    }

    @PostMapping("/resources/{resourceId}/request")
    @SuppressWarnings("null")
    public ResponseEntity<Resource> requestResource(@PathVariable UUID resourceId,
            @RequestBody Map<String, String> payload) {
        UUID requesterId = UUID.fromString(payload.get("requesterId"));
        return resourceRepository.findById(resourceId).map(r -> {
            r.setStatus("PENDING");
            r.setRequesterId(requesterId);
            return ResponseEntity.ok(resourceRepository.save(r));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/resources/{resourceId}/status")
    @SuppressWarnings("null")
    public ResponseEntity<Resource> updateResourceStatus(@PathVariable UUID resourceId,
            @RequestBody Map<String, String> payload) {
        String status = payload.get("status");
        return resourceRepository.findById(resourceId).map(r -> {
            r.setStatus(status);
            if ("REJECTED".equalsIgnoreCase(status)) {
                r.setRequesterId(null);
            }
            return ResponseEntity.ok(resourceRepository.save(r));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/resources/incoming/{userId}")
    public ResponseEntity<List<Resource>> getIncomingResourceRequests(@PathVariable UUID userId) {
        List<Resource> all = resourceRepository.findAll();
        List<Resource> requests = new ArrayList<>();
        for (Resource r : all) {
            if (r.getUserId().equals(userId) && r.getRequesterId() != null) {
                requests.add(r);
            }
        }
        return ResponseEntity.ok(requests);
    }

    // -----------------
    // MARKETPLACE (ORDERS) MODULE
    // -----------------

    @PostMapping("/orders")
    @SuppressWarnings({ "null", "unchecked" })
    public ResponseEntity<?> placeOrder(@RequestBody Map<String, Object> payload) {
        try {
            UUID buyerId = UUID.fromString((String) payload.get("buyerId"));
            String region = (String) payload.get("deliveryRegion");
            String district = (String) payload.get("deliveryDistrict");
            String municipality = (String) payload.get("deliveryMunicipality");
            String address = (String) payload.get("deliveryAddress");

            List<Map<String, Object>> items = (List<Map<String, Object>>) payload.get("items");
            if (items == null || items.isEmpty()) {
                return ResponseEntity.badRequest().body("No items in order");
            }

            BigDecimal totalAmount = BigDecimal.ZERO;
            List<OrderItem> orderItemsToSave = new ArrayList<>();

            // Verify crop quantities and calculate price
            for (Map<String, Object> itemMap : items) {
                UUID productId = UUID.fromString((String) itemMap.get("productId"));
                BigDecimal quantity = BigDecimal.valueOf(Double.parseDouble(itemMap.get("quantity").toString()));

                Optional<Product> prodOpt = productRepository.findById(productId);
                if (prodOpt.isEmpty()) {
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found: " + productId);
                }

                Product prod = prodOpt.get();
                if (prod.getQuantityAvailable().compareTo(quantity) < 0) {
                    return ResponseEntity.badRequest().body("Insufficient quantity for product: " + prod.getTitle());
                }

                // Decrement quantity in database
                prod.setQuantityAvailable(prod.getQuantityAvailable().subtract(quantity));
                if (prod.getQuantityAvailable().compareTo(BigDecimal.ZERO) == 0) {
                    prod.setStatus("SOLD_OUT");
                }
                productRepository.save(prod);

                BigDecimal itemCost = prod.getPricePerUnit().multiply(quantity);
                totalAmount = totalAmount.add(itemCost);

                OrderItem oi = new OrderItem();
                oi.setId(UUID.randomUUID());
                oi.setProductId(productId);
                oi.setQuantity(quantity);
                oi.setPriceAtPurchase(prod.getPricePerUnit());
                orderItemsToSave.add(oi);
            }

            // Create Order
            Order order = new Order();
            order.setId(UUID.randomUUID());
            order.setBuyerId(buyerId);
            order.setStatus("PENDING");
            order.setTotalAmount(totalAmount);
            order.setDeliveryRegion(region);
            order.setDeliveryDistrict(district);
            order.setDeliveryMunicipality(municipality);
            order.setDeliveryAddress(address);

            Order savedOrder = orderRepository.save(order);

            // Set Order ID for all order items and save
            for (OrderItem oi : orderItemsToSave) {
                oi.setOrderId(savedOrder.getId());
                orderItemRepository.save(oi);
            }

            return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Order placement failed: " + e.getMessage());
        }
    }

    @GetMapping("/orders/buyer/{buyerId}")
    public ResponseEntity<List<Order>> getBuyerOrders(@PathVariable UUID buyerId) {
        return ResponseEntity.ok(orderRepository.findByBuyerId(buyerId));
    }

    @GetMapping("/orders/farmer/{farmerId}")
    @SuppressWarnings("null")
    public ResponseEntity<List<Map<String, Object>>> getFarmerOrders(@PathVariable UUID farmerId) {
        List<Order> allOrders = orderRepository.findAll();
        List<Map<String, Object>> farmerOrders = new ArrayList<>();

        for (Order o : allOrders) {
            List<OrderItem> items = orderItemRepository.findByOrderId(o.getId());
            List<Map<String, Object>> farmerItems = new ArrayList<>();
            BigDecimal farmerSubtotal = BigDecimal.ZERO;

            for (OrderItem oi : items) {
                Optional<Product> prodOpt = productRepository.findById(oi.getProductId());
                if (prodOpt.isPresent() && prodOpt.get().getFarmerId().equals(farmerId)) {
                    Map<String, Object> itemDetails = new HashMap<>();
                    itemDetails.put("productId", oi.getProductId());
                    itemDetails.put("title", prodOpt.get().getTitle());
                    itemDetails.put("quantity", oi.getQuantity());
                    itemDetails.put("price", oi.getPriceAtPurchase());
                    farmerItems.add(itemDetails);

                    farmerSubtotal = farmerSubtotal.add(oi.getPriceAtPurchase().multiply(oi.getQuantity()));
                }
            }

            if (!farmerItems.isEmpty()) {
                Map<String, Object> orderMap = new HashMap<>();
                orderMap.put("orderId", o.getId());
                orderMap.put("status", o.getStatus());
                orderMap.put("deliveryRegion", o.getDeliveryRegion());
                orderMap.put("deliveryDistrict", o.getDeliveryDistrict());
                orderMap.put("deliveryMunicipality", o.getDeliveryMunicipality());
                orderMap.put("deliveryAddress", o.getDeliveryAddress());
                orderMap.put("createdAt", o.getCreatedAt());
                orderMap.put("items", farmerItems);
                orderMap.put("farmerSubtotal", farmerSubtotal);
                farmerOrders.add(orderMap);
            }
        }

        return ResponseEntity.ok(farmerOrders);
    }

    @PostMapping("/orders/{orderId}/status")
    @SuppressWarnings("null")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable UUID orderId,
            @RequestBody Map<String, String> payload) {
        String status = payload.get("status");
        return orderRepository.findById(orderId).map(o -> {
            o.setStatus(status);
            return ResponseEntity.ok(orderRepository.save(o));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/orders/{orderId}/address")
    @SuppressWarnings("null")
    public ResponseEntity<?> updateOrderAddress(@PathVariable UUID orderId, @RequestBody Map<String, String> payload) {
        String newAddress = payload.get("deliveryAddress");
        String newRegion = payload.get("deliveryRegion");
        String newDistrict = payload.get("deliveryDistrict");
        String newMunicipality = payload.get("deliveryMunicipality");

        return orderRepository.findById(orderId).map(o -> {
            if (!"PENDING".equalsIgnoreCase(o.getStatus())) {
                return ResponseEntity.badRequest().body("Cannot update address of non-pending orders.");
            }
            if (newAddress != null)
                o.setDeliveryAddress(newAddress);
            if (newRegion != null)
                o.setDeliveryRegion(newRegion);
            if (newDistrict != null)
                o.setDeliveryDistrict(newDistrict);
            if (newMunicipality != null)
                o.setDeliveryMunicipality(newMunicipality);
            return ResponseEntity.ok(orderRepository.save(o));
        }).orElse(ResponseEntity.notFound().build());
    }

    // -----------------
    // ADMIN PANEL MODERATION MODULE
    // -----------------

    @GetMapping("/admin/users")
    public ResponseEntity<List<Profile>> getAdminUsers() {
        return ResponseEntity.ok(profileRepository.findAll());
    }

    @DeleteMapping("/admin/users/{userId}")
    @SuppressWarnings("null")
    public ResponseEntity<?> deleteUser(@PathVariable UUID userId) {
        return profileRepository.findById(userId).map(u -> {
            profileRepository.delete(u);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/admin/products/{productId}")
    @SuppressWarnings("null")
    public ResponseEntity<?> deleteProductAdmin(@PathVariable UUID productId) {
        return productRepository.findById(productId).map(p -> {
            productRepository.delete(p);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/admin/equipment/{eqId}")
    @SuppressWarnings("null")
    public ResponseEntity<?> deleteEquipmentAdmin(@PathVariable UUID eqId) {
        return equipmentRepository.findById(eqId).map(e -> {
            equipmentRepository.delete(e);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/admin/resources/{resId}")
    @SuppressWarnings("null")
    public ResponseEntity<?> deleteResourceAdmin(@PathVariable UUID resId) {
        return resourceRepository.findById(resId).map(r -> {
            resourceRepository.delete(r);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/admin/posts/{postId}")
    @SuppressWarnings("null")
    public ResponseEntity<?> deletePostAdmin(@PathVariable UUID postId) {
        return postRepository.findById(postId).map(p -> {
            postRepository.delete(p);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/admin/orders")
    public ResponseEntity<List<Order>> getAdminOrders() {
        return ResponseEntity.ok(orderRepository.findAll());
    }

    @GetMapping("/admin/bookings")
    public ResponseEntity<List<Booking>> getAdminBookings() {
        return ResponseEntity.ok(bookingRepository.findAll());
    }

    @DeleteMapping("/admin/orders/{orderId}")
    @SuppressWarnings("null")
    public ResponseEntity<?> deleteOrderAdmin(@PathVariable UUID orderId) {
        return orderRepository.findById(orderId).map(o -> {
            orderRepository.delete(o);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/admin/bookings/{bookingId}")
    @SuppressWarnings("null")
    public ResponseEntity<?> deleteBookingAdmin(@PathVariable UUID bookingId) {
        return bookingRepository.findById(bookingId).map(b -> {
            bookingRepository.delete(b);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    // -----------------
    // COMMUNITY MODULE
    // -----------------

    @GetMapping("/posts")
    public ResponseEntity<List<Post>> getPosts() {
        List<Post> posts = postRepository.findAll();
        posts.sort((p1, p2) -> p2.getCreatedAt().compareTo(p1.getCreatedAt())); // Descending order
        return ResponseEntity.ok(posts);
    }

    @PostMapping("/posts")
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        post.setId(UUID.randomUUID());
        post.setLikesCount(0);
        return ResponseEntity.status(HttpStatus.CREATED).body(postRepository.save(post));
    }

    @GetMapping("/posts/{postId}/comments")
    public ResponseEntity<List<Comment>> getComments(@PathVariable UUID postId) {
        return ResponseEntity.ok(commentRepository.findByPostId(postId));
    }

    @PostMapping("/posts/{postId}/comments")
    public ResponseEntity<Comment> addComment(@PathVariable UUID postId, @RequestBody Comment comment) {
        comment.setId(UUID.randomUUID());
        comment.setPostId(postId);
        return ResponseEntity.status(HttpStatus.CREATED).body(commentRepository.save(comment));
    }

    @PostMapping("/posts/{postId}/like")
    @SuppressWarnings("null")
    public ResponseEntity<Post> likePost(@PathVariable UUID postId) {
        return postRepository.findById(postId).map(p -> {
            p.setLikesCount(p.getLikesCount() + 1);
            return ResponseEntity.ok(postRepository.save(p));
        }).orElse(ResponseEntity.notFound().build());
    }

    // -----------------
    // DASHBOARD SERVICES
    // -----------------

    @GetMapping("/dashboard/farmer/{farmerId}")
    @SuppressWarnings("null")
    public ResponseEntity<?> getFarmerDashboard(@PathVariable UUID farmerId) {
        Map<String, Object> stats = new HashMap<>();
        long products = productRepository.findByFarmerId(farmerId).size();
        long equipment = equipmentRepository.findByFarmerId(farmerId).size();

        List<Booking> farmerBookings = new ArrayList<>();
        long pendingBookings = 0;
        for (Booking b : bookingRepository.findAll()) {
            Optional<Equipment> eq = equipmentRepository.findById(b.getEquipmentId());
            if (eq.isPresent() && eq.get().getFarmerId().equals(farmerId)) {
                farmerBookings.add(b);
                if ("PENDING".equalsIgnoreCase(b.getStatus())) {
                    pendingBookings++;
                }
            }
        }

        stats.put("totalProducts", products);
        stats.put("totalEquipment", equipment);
        stats.put("totalBookings", farmerBookings.size());
        stats.put("pendingBookings", pendingBookings);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/dashboard/buyer/{buyerId}")
    public ResponseEntity<?> getBuyerDashboard(@PathVariable UUID buyerId) {
        Map<String, Object> stats = new HashMap<>();
        long bookings = bookingRepository.findByBuyerId(buyerId).size();
        long resources = resourceRepository.findByUserId(buyerId).size();

        stats.put("totalBookings", bookings);
        stats.put("totalResourcesListed", resources);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/dashboard/admin")
    public ResponseEntity<?> getAdminDashboard() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", profileRepository.count());
        stats.put("totalProducts", productRepository.count());
        stats.put("totalEquipment", equipmentRepository.count());
        stats.put("totalResources", resourceRepository.count());
        stats.put("totalPosts", postRepository.count());
        return ResponseEntity.ok(stats);
    }
}
