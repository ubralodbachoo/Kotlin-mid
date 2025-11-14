# პროექტის გაშვების ინსტრუქცია

## 1. პროექტის შექმნა Android Studio-ში

### ვარიანტი A: ახალი პროექტის შექმნა და ფაილების კოპირება

1. გახსენით Android Studio
2. შექმენით ახალი პროექტი:
   - **Empty Activity** template
   - **Name:** ShoppingCart
   - **Package name:** com.example.shoppingcart
   - **Language:** Kotlin
   - **Minimum SDK:** API 24

3. დააკოპირეთ ყველა ფაილი შესაბამის დირექტორიაში:
   - `app/src/main/java/com/example/shoppingcart/*.kt` → Activity ფაილები
   - `app/src/main/res/layout/*.xml` → Layout ფაილები
   - `app/src/main/res/drawable/*.xml` → Drawable რესურსები
   - `app/src/main/AndroidManifest.xml` → Manifest
   - `app/build.gradle` → App-level gradle
   - `build.gradle` → Project-level gradle

### ვარიანტი B: არსებული პროექტის გახსნა

1. გახსენით Android Studio
2. **File → Open**
3. აირჩიეთ პროექტის root ფოლდერი (`kotlin mid`)
4. დააჭირეთ **OK**

## 2. Gradle Sync

1. Android Studio ავტომატურად გაუშვებს Gradle Sync-ს
2. თუ არ გაეშვა, დააჭირეთ: **File → Sync Project with Gradle Files**
3. დაელოდეთ build-ის დასრულებას

## 3. პროდუქტის სურათის დამატება (Optional)

შექმენით placeholder სურათი პროდუქტისთვის:

1. **res → drawable → Right Click → New → Vector Asset**
2. აირჩიეთ რამე icon (მაგ: shopping_basket)
3. დაარქვით სახელი: `oil_product`
4. ან დააკოპირეთ თქვენი სურათი `res/drawable/` ფოლდერში

ან დატოვეთ ისე - layout ფაილები დაარენდერებს placeholder-ს.

## 4. აპლიკაციის გაშვება

### Emulator-ზე:

1. **Tools → Device Manager**
2. შექმენით ახალი Virtual Device (თუ არ გაქვთ)
   - **Phone:** Pixel 6
   - **System Image:** API 34 (Android 14)
3. დააჭირეთ **Run** ღილაკს (▶)

### რეალურ მოწყობილობაზე:

1. ჩართეთ **Developer Options** და **USB Debugging**
2. დააკავშირეთ ტელეფონი USB-ით
3. აირჩიეთ თქვენი მოწყობილობა
4. დააჭირეთ **Run** (▶)

## 5. ტესტირება

### Empty Cart Screen:
- ✓ დააჭირეთ "Start Shopping"
- ✓ უნდა გახსნას Product Details

### Product Details Screen:
- ✓ ჩანს ფასი: 120$
- ✓ დააჭირეთ "Add To Cart"
- ✓ უნდა გახსნას My Cart

### My Cart Screen:
- ✓ ჩანს პროდუქტის ფასი: 120$
- ✓ ჩანს Total: 120$
- ✓ დააჭირეთ "+" → რაოდენობა: 2, Total: 240$
- ✓ დააჭირეთ "+" → რაოდენობა: 3, Total: 360$
- ✓ დააჭირეთ "-" → რაოდენობა: 2, Total: 240$
- ✓ დააჭირეთ "-" → რაოდენობა: 1, Total: 120$
- ✓ კიდევ დააჭირეთ "-" → რაოდენობა არ უნდა შემცირდეს (დარჩეს 1)
- ✓ დააჭირეთ "Place Order"

### Payment Success Screen:
- ✓ ჩანს "Payment Successful!"
- ✓ დააჭირეთ "DONE"
- ✓ უნდა დაბრუნდეს Empty Cart ეკრანზე

## 6. პრობლემების მოგვარება

### Gradle Build Failed:
```bash
# Terminal-ში გაუშვით:
./gradlew clean build
```

### Missing Images:
თუ გამოსახულებები არ ჩანს, შეგიძლიათ:
1. გამოიყენოთ placeholder ფერები
2. დააკოპიროთ სურათები `res/drawable/` ში
3. დატოვოთ ასეთი - ძირითადი ფუნქციონალი მუშაობს

### Import Issues:
- **File → Invalidate Caches → Restart**

## 7. კოდის მნიშვნელოვანი ნაწილები

### Intent-ით მონაცემების გადაცემა:
```kotlin
// ProductDetailsActivity.kt
val intent = Intent(this, MyCartActivity::class.java)
intent.putExtra("PRODUCT_PRICE", productPrice)
startActivity(intent)
```

### მონაცემების მიღება:
```kotlin
// MyCartActivity.kt
productPrice = intent.getIntExtra("PRODUCT_PRICE", 0)
```

### რაოდენობის კონტროლი:
```kotlin
// MyCartActivity.kt
btnIncrease.setOnClickListener {
    quantity++
    updateTotal()
}

btnDecrease.setOnClickListener {
    if (quantity > 1) { // მინიმუმ 1
        quantity--
        updateTotal()
    }
}
```

### Total-ის გამოთვლა:
```kotlin
private fun updateTotal() {
    val total = productPrice * quantity
    tvTotal.text = "$${total}"
}
```

---

✅ **პროექტი მზადაა გასაშვებად!**

