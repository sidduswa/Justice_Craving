#!/bin/bash

BASE_URL="http://localhost:8080/api"

echo "Registering new user (random)..."
RAND_USER="test_$(date +%s)"
REGISTER_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/register" \
  -H "Content-Type: application/json" \
  -d "{\"username\": \"$RAND_USER\", \"password\": \"password123\", \"email\": \"$RAND_USER@test.com\", \"fullName\": \"Test User\"}")

# Extract token
TOKEN=$(echo "$REGISTER_RESPONSE" | grep -o '"token":"[^"]*' | cut -d'"' -f4)

if [ -z "$TOKEN" ]; then
    echo "Failed to get token. Exiting."
    exit 1
fi
echo "Login/Register Success. Token obtained."

# Add to cart
echo "Adding Item ID 1 to Cart..."
ADD_RESPONSE=$(curl -s -X POST "$BASE_URL/cart/add" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{\"foodItemId\": 1, \"quantity\": 1}")

# echo "Add Response: $ADD_RESPONSE"

# Place Order
echo "Placing Order..."
PLACE_ORDER_RESPONSE=$(curl -s -X POST "$BASE_URL/orders" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "deliveryAddress": "123 Backend Test St",
    "phoneNumber": "9876543210",
    "paymentMethod": "CASH_ON_DELIVERY",
    "notes": "Test Order"
  }')

echo "Place Order Response: $PLACE_ORDER_RESPONSE"

if [[ "$PLACE_ORDER_RESPONSE" == *"success\":true"* ]] || [[ "$PLACE_ORDER_RESPONSE" == *"orderNumber"* ]]; then
    echo "SUCCESS: Order placed successfully via API."
else
    echo "FAILURE: Failed to place order via API."
    exit 1
fi
