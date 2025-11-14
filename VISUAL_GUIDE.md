# ვიზუალური გზამკვლევი - Shopping Cart App

## 📱 ეკრანების Flow

```
┌─────────────────────────────────────────────┐
│         SCREEN 1: Empty Cart                │
│  ┌───────────────────────────────────────┐  │
│  │        🛒 Cart Icon (Big)             │  │
│  │                                       │  │
│  │  "Cart"                              │  │
│  │                                       │  │
│  │  Discusses The Factors That Make...  │  │
│  │                                       │  │
│  │  ┌────────────────────────────────┐  │  │
│  │  │    🟠 Start Shopping           │  │  │
│  │  └────────────────────────────────┘  │  │
│  └───────────────────────────────────────┘  │
└─────────────────────────────────────────────┘
                     │
                     │ Click "Start Shopping"
                     ▼
┌─────────────────────────────────────────────┐
│      SCREEN 2: Product Details              │
│  ┌───────────────────────────────────────┐  │
│  │  🔍 search          │  🟠 🛒          │  │
│  │  ┌────────────────────────────────┐  │  │
│  │  │  🖼️ Oil Product Image         │  │  │
│  │  │     (Yellow oil bottle)        │  │  │
│  │  └────────────────────────────────┘  │  │
│  │  🟠 official  🔵 free delivery      │  │
│  │                                       │  │
│  │  Discusses The Factors...            │  │
│  │                                       │  │
│  │  120$  149$                          │  │ ← Price: 120$
│  │                                       │  │
│  │  🟡 Offers                           │  │
│  │     ❮ Various Installment Options    │  │
│  │     ❮ Monthly Installment            │  │
│  │     ❮ Jumia Birthday                 │  │
│  │                                       │  │
│  │  ┌────────────────┐ ♡  📤          │  │
│  │  │🟠 Add To Cart  │                 │  │
│  │  └────────────────┘                  │  │
│  └───────────────────────────────────────┘  │
└─────────────────────────────────────────────┘
                     │
                     │ Click "Add To Cart"
                     │ Intent.putExtra("PRODUCT_PRICE", 120)
                     ▼
┌─────────────────────────────────────────────┐
│         SCREEN 3: My Cart                   │
│  ┌───────────────────────────────────────┐  │
│  │  ❮  My Cart                          │  │
│  │                                       │  │
│  │  ┌─┬──────────────────────────────┐  │  │
│  │  │🖼│  Oil                        │  │  │
│  │  │ │  This Product Is Very       │  │  │
│  │  │ │  Important And Most Seller  │  │  │
│  │  │ │  🟠 120$                     │  │ ← getIntExtra("PRODUCT_PRICE")
│  │  │ │                              │  │
│  │  │ │  ⊖  2  ⊕  🗑️              │  │ ← +/- Controls
│  │  └─┴──────────────────────────────┘  │  │
│  │                                       │  │
│  │  Subtotal (2 items)                  │  │
│  │                                       │  │
│  │  Total         🟠 240$               │  │ ← Total = 120 × 2
│  │                                       │  │
│  │  ┌────────────────────────────────┐  │  │
│  │  │  🟠 Place Order                │  │  │
│  │  └────────────────────────────────┘  │  │
│  └───────────────────────────────────────┘  │
└─────────────────────────────────────────────┘
                     │
                     │ Click "Place Order"
                     ▼
┌─────────────────────────────────────────────┐
│      SCREEN 4: Payment Success              │
│  ┌───────────────────────────────────────┐  │
│  │                                       │  │
│  │         ✅ Success Animation         │  │
│  │         (Green checkmark)            │  │
│  │                                       │  │
│  │    🟠 Payment Successful!            │  │
│  │                                       │  │
│  │  Your order has been placed...       │  │
│  │                                       │  │
│  │      ┌──────────────────┐            │  │
│  │      │  🟠 DONE         │            │  │
│  │      └──────────────────┘            │  │
│  └───────────────────────────────────────┘  │
└─────────────────────────────────────────────┘
                     │
                     │ Click "DONE"
                     ▼
              Back to Empty Cart
```

---

## 🔄 მონაცემების ნაკადი (Data Flow)

```
ProductDetailsActivity
       │
       │ 1. User clicks "Add To Cart"
       │
       ▼
   val intent = Intent(this, MyCartActivity::class.java)
   intent.putExtra("PRODUCT_PRICE", 120)  ← დავაატაჩეთ ფასი
   intent.putExtra("PRODUCT_NAME", "Oil")
   startActivity(intent)
       │
       │ Intent travels with data →
       │
       ▼
MyCartActivity.onCreate()
       │
       │ 2. Receive the data
       │
       ▼
   productPrice = intent.getIntExtra("PRODUCT_PRICE", 0)  ← მივიღეთ: 120
   val productName = intent.getStringExtra("PRODUCT_NAME") ← მივიღეთ: "Oil"
       │
       │ 3. Display initial values
       │
       ▼
   tvItemPrice.text = "$120"    ← ფასის ჩვენება
   tvQuantity.text = "1"        ← რაოდენობა: 1
   tvTotal.text = "$120"        ← Initial Total: 120
```

---

## ➕ "+" ღილაკის მუშაობა

```
User clicks [+] button
       │
       ▼
btnIncrease.setOnClickListener {
    quantity++              // 1 → 2 → 3 → 4 ...
    tvQuantity.text = quantity.toString()
    updateTotal()
}
       │
       ▼
updateTotal() {
    val total = productPrice × quantity
    tvTotal.text = "$${total}"
}

Examples:
• quantity = 1 → Total = 120 × 1 = $120
• quantity = 2 → Total = 120 × 2 = $240 ✅
• quantity = 3 → Total = 120 × 3 = $360 ✅
• quantity = 4 → Total = 120 × 4 = $480 ✅
```

---

## ➖ "-" ღილაკის მუშაობა

```
User clicks [-] button
       │
       ▼
btnDecrease.setOnClickListener {
    if (quantity > 1) {      ← ✅ არ ჩამოვა 1-ზე ნაკლებზე!
        quantity--           // 4 → 3 → 2 → 1 (STOP!)
        tvQuantity.text = quantity.toString()
        updateTotal()
    }
}

Examples:
• quantity = 4 → [-] → 3 ✅
• quantity = 3 → [-] → 2 ✅
• quantity = 2 → [-] → 1 ✅
• quantity = 1 → [-] → 1 (არ შემცირდება!) ✅
```

---

## 🧮 Total-ის გამოთვლის ცხრილი

| რაოდენობა | ფასი  | გამოთვლა    | Total |
|-----------|-------|-------------|-------|
| 1         | $120  | 120 × 1     | $120  |
| 2         | $120  | 120 × 2     | $240  |
| 3         | $120  | 120 × 3     | $360  |
| 4         | $120  | 120 × 4     | $480  |
| 5         | $120  | 120 × 5     | $600  |
| 10        | $120  | 120 × 10    | $1200 |

---

## 🎨 UI ელემენტების ID-ები

### Empty Cart (activity_empty_cart.xml)
```
btnStartShopping  → Start Shopping ღილაკი
```

### Product Details (activity_product_details.xml)
```
tvPrice           → ფასის TextView (120$)
btnAddToCart      → Add To Cart ღილაკი
```

### My Cart (activity_my_cart.xml)
```
tvItemPrice       → პროდუქტის ფასი (120$)
tvQuantity        → რაოდენობის ნომერი (1, 2, 3...)
tvTotal           → საერთო ფასი (120$, 240$, 360$...)

btnIncrease       → [+] ღილაკი
btnDecrease       → [-] ღილაკი
btnDelete         → 🗑️ წაშლის ღილაკი
btnPlaceOrder     → Place Order ღილაკი
btnBack           → ❮ უკან ღილაკი
```

### Payment Success (activity_payment_success.xml)
```
btnDone           → DONE ღილაკი
```

---

## 🔧 გასაშვები ბრძანებები

```bash
# 1. გახსენით Android Studio
# 2. File → Open → აირჩიეთ "kotlin mid" ფოლდერი

# 3. Terminal-ში (Android Studio-ს Terminal):
./gradlew clean build

# 4. გაუშვით აპლიკაცია:
# Run → Run 'app' (Shift+F10)
```

---

## ✅ ტესტირების Checklist

### ეკრანი 1: Empty Cart
- [ ] ჩანს Cart icon-ი
- [ ] ჩანს "Start Shopping" ღილაკი
- [ ] Click → გადის Product Details-ზე

### ეკრანი 2: Product Details
- [ ] ჩანს პროდუქტის სურათი
- [ ] ჩანს ფასი: 120$ ✅
- [ ] ჩანს Offers სექცია
- [ ] Click "Add To Cart" → გადის My Cart-ზე

### ეკრანი 3: My Cart (მთავარი ტესტი!)
- [ ] ჩანს პროდუქტის ფასი: 120$ ✅
- [ ] ჩანს რაოდენობა: 1 ✅
- [ ] ჩანს Initial Total: 120$ ✅
- [ ] Click [+] → რაოდენობა: 2, Total: 240$ ✅
- [ ] Click [+] → რაოდენობა: 3, Total: 360$ ✅
- [ ] Click [+] → რაოდენობა: 4, Total: 480$ ✅
- [ ] Click [-] → რაოდენობა: 3, Total: 360$ ✅
- [ ] Click [-] → რაოდენობა: 2, Total: 240$ ✅
- [ ] Click [-] → რაოდენობა: 1, Total: 120$ ✅
- [ ] Click [-] → რაოდენობა დარჩება 1 (არ ჩამოვა 0-ზე!) ✅
- [ ] Click "Place Order" → გადის Payment Success-ზე

### ეკრანი 4: Payment Success
- [ ] ჩანს Success checkmark
- [ ] ჩანს "Payment Successful!"
- [ ] Click "DONE" → ბრუნდება Empty Cart-ზე

---

## 📊 დავალების შესრულება

| მოთხოვნა | სტატუსი | კოდი |
|----------|---------|------|
| 4 ეკრანის UI | ✅ | activity_*.xml (4 ფაილი) |
| Intent.putExtra() | ✅ | ProductDetailsActivity.kt:25 |
| Intent.getIntExtra() | ✅ | MyCartActivity.kt:29 |
| "+" ღილაკი | ✅ | MyCartActivity.kt:40-44 |
| "-" ღილაკი | ✅ | MyCartActivity.kt:47-53 |
| min quantity = 1 | ✅ | MyCartActivity.kt:48 (if > 1) |
| Total დათვლა | ✅ | MyCartActivity.kt:72-75 |
| ფასი × რაოდენობა | ✅ | MyCartActivity.kt:73 |

---

**🎉 პროექტი 100% მზადაა!**

