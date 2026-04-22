#!/bin/bash

BASE_URL="http://localhost:8080/api"

echo "Registering new user (random)..."
RAND_USER="test_$(date +%s)"
REGISTER_RESPONSE=$(curl -s -X POST "$BASE_URL/auth/register" \
  -H "Content-Type: application/json" \
  -d "{\"username\": \"$RAND_USER\", \"password\": \"password123\", \"email\": \"$RAND_USER@test.com\", \"fullName\": \"Test User\"}")

echo "Register Response: $REGISTER_RESPONSE"

# Extract token from Register Response
TOKEN=$(echo "$REGISTER_RESPONSE" | grep -o '"token":"[^"]*' | cut -d'"' -f4)

if [ -z "$TOKEN" ]; then
    echo "Failed to get token from registration. Exiting."
    exit 1
fi
echo "Extracted Token: $TOKEN"

# Try adding to cart
FOOD_ITEM_ID=1
echo "Adding Item ID $FOOD_ITEM_ID to Cart..."
ADD_RESPONSE=$(curl -s -X POST "$BASE_URL/cart/add" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d "{\"foodItemId\": $FOOD_ITEM_ID, \"quantity\": 1}")

echo "Add Response: $ADD_RESPONSE"

# Get Cart
echo "Fetching Cart..."
CART_RESPONSE=$(curl -s -X GET "$BASE_URL/cart" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json")

echo "Cart Response: $CART_RESPONSE"

if [[ "$CART_RESPONSE" == *"items\":[]"* ]] || [[ "$CART_RESPONSE" == *"totalItems\":0"* ]]; then
    # Double check if items array is empty.
    # If the response has items block like "items":[{"id":1...}] then it's success.
    # If "items":[] then fail.
    echo "FAILURE: Cart is empty!"
else
    echo "SUCCESS: Cart contains items (or unexpected response format)."
fi
