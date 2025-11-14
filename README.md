# Shopping Cart - Kotlin Android პროექტი

## პროექტის აღწერა

ეს არის Android Shopping Cart აპლიკაცია, რომელიც შექმნილია Kotlin-ში. აპლიკაცია აჩვენებს 4 ეკრანს და ახორციელებს მონაცემების გადაცემას ეკრანებს შორის Intent-ების გამოყენებით.

## ფუნქციონალი

### 1. Empty Cart (ცარიელი კალათა)
- აჩვენებს ცარიელი კალათის ეკრანს
- "Start Shopping" ღილაკი გადაჰყავს მომხმარებელს პროდუქტის გვერდზე

### 2. Product Details (პროდუქტის დეტალები)
- აჩვენებს პროდუქტის ინფორმაციას (სურათი, ფასი, აღწერა)
- "Add To Cart" ღილაკზე დაჭერისას:
  - **Intent.putExtra()** გამოყენებით გადაეცემა პროდუქტის ფასი (120$)
  - ხდება გადასვლა "My Cart" ეკრანზე

### 3. My Cart (ჩემი კალათა)
- **Intent.getIntExtra()** გამოყენებით იღებს პროდუქტის ფასს
- აჩვენებს პროდუქტის ფასს და საწყის Total-ს (120$)
- **"+" ღილაკი**: 
  - ზრდის რაოდენობას
  - ავტომატურად ითვლის და აახლებს Total-ს (მაგ: 2×120$ = 240$, 3×120$ = 360$)
- **"-" ღილაკი**: 
  - ამცირებს რაოდენობას
  - ავტომატურად ითვლის და აახლებს Total-ს
  - რაოდენობა არ ჩამოდის 1-ზე ნაკლებზე ✓
- **Delete ღილაკი**: შლის პროდუქტს კალათიდან
- **Place Order ღილაკი**: გადის გადახდის დასტურის გვერდზე

### 4. Payment Success (გადახდა წარმატებული)
- აჩვენებს წარმატების შეტყობინებას
- "DONE" ღილაკი ბრუნდება საწყის ეკრანზე

## მონაცემების მართვა (Data Passing)

### Intent-ით მონაცემების გადაცემა

```kotlin
// ProductDetailsActivity.kt - მონაცემების გაგზავნა
val intent = Intent(this, MyCartActivity::class.java)
intent.putExtra("PRODUCT_PRICE", productPrice)  // ფასის გადაცემა
intent.putExtra("PRODUCT_NAME", "Oil")
startActivity(intent)
```

```kotlin
// MyCartActivity.kt - მონაცემების მიღება
productPrice = intent.getIntExtra("PRODUCT_PRICE", 0)
val productName = intent.getStringExtra("PRODUCT_NAME")
```

### რაოდენობის მართვა და ფასის დათვლა

```kotlin
// "+" ღილაკზე დაჭერა
btnIncrease.setOnClickListener {
    quantity++
    tvQuantity.text = quantity.toString()
    updateTotal() // Total-ის განახლება
}

// "-" ღილაკზე დაჭერა
btnDecrease.setOnClickListener {
    if (quantity > 1) { // არ ჩამოვა 1-ზე ნაკლებზე
        quantity--
        tvQuantity.text = quantity.toString()
        updateTotal()
    }
}

// Total-ის გამოთვლა
private fun updateTotal() {
    val total = productPrice * quantity
    tvTotal.text = "$${total}"
}
```

## პროექტის სტრუქტურა

```
ShoppingCart/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/shoppingcart/
│   │       │   ├── EmptyCartActivity.kt
│   │       │   ├── ProductDetailsActivity.kt
│   │       │   ├── MyCartActivity.kt
│   │       │   └── PaymentSuccessActivity.kt
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_empty_cart.xml
│   │       │   │   ├── activity_product_details.xml
│   │       │   │   ├── activity_my_cart.xml
│   │       │   │   └── activity_payment_success.xml
│   │       │   ├── drawable/
│   │       │   │   ├── (ყველა icon და background)
│   │       │   └── values/
│   │       │       ├── themes.xml
│   │       │       └── strings.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## გაშვება

1. გახსენით პროექტი Android Studio-ში
2. დაელოდეთ Gradle Sync-ს
3. გაუშვით აპლიკაცია Emulator-ზე ან რეალურ მოწყობილობაზე

## მოთხოვნები

- Android Studio (Arctic Fox ან უფრო ახალი)
- Kotlin 1.9.0+
- Android SDK 24+ (Android 7.0 Nougat)
- Target SDK 34 (Android 14)

## ძირითადი ბიბლიოთეკები

- AndroidX Core KTX
- AppCompat
- Material Components
- ConstraintLayout

## მთავარი ფუნქციები დავალების მიხედვით

✅ **4 ეკრანი (UI/UX დიზაინით)**
- Empty Cart
- Product Details
- My Cart
- Payment Success

✅ **Intent-ებით მონაცემების გადაცემა**
- `putExtra()` - პროდუქტის ფასის გაგზავნა
- `getIntExtra()` - ფასის მიღება

✅ **რაოდენობის მართვა**
- "+" ღილაკით გაზრდა
- "-" ღილაკით შემცირება (მინიმუმ 1)

✅ **დინამიური ფასის დათვლა**
- Total = productPrice × quantity
- რეალურ დროში განახლება

## დამატებითი ფუნქციები

- Back navigation
- Delete item from cart
- Modern Material Design UI
- Orange/Blue color scheme
- Smooth transitions between screens

---

**შენიშვნა:** პროექტი სრულად ასრულებს შუალედური გამოცდის მოთხოვნებს მონაცემების მართვისა და UI დიზაინის კუთხით.

