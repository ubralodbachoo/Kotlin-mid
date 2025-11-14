# პროექტის სრული სტრუქტურა

```
kotlin mid/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/shoppingcart/
│   │       │   ├── EmptyCartActivity.kt           # ეკრანი 1: ცარიელი კალათა
│   │       │   ├── ProductDetailsActivity.kt      # ეკრანი 2: პროდუქტის დეტალები (putExtra)
│   │       │   ├── MyCartActivity.kt              # ეკრანი 3: კალათა (getExtra, +/-, Total)
│   │       │   └── PaymentSuccessActivity.kt      # ეკრანი 4: გადახდის დასტური
│   │       │
│   │       ├── res/
│   │       │   ├── drawable/
│   │       │   │   ├── badge_blue_bg.xml          # "free delivery" badge
│   │       │   │   ├── badge_orange_bg.xml        # "official store" badge
│   │       │   │   ├── btn_orange_bg.xml          # ღილაკების ფონი
│   │       │   │   ├── cart_icon_bg.xml           # კალათის icon ფონი
│   │       │   │   ├── circle_bg_gray.xml         # +/- ღილაკების ფონი
│   │       │   │   ├── icon_button_bg.xml         # icon ღილაკების border
│   │       │   │   ├── ic_back.xml                # უკან ღილაკი
│   │       │   │   ├── ic_cart.xml                # კალათის icon
│   │       │   │   ├── ic_cart_button.xml         # კალათის ღილაკი
│   │       │   │   ├── ic_delete.xml              # წაშლის icon
│   │       │   │   ├── ic_favorite.xml            # favorite icon
│   │       │   │   ├── ic_minus.xml               # "-" icon
│   │       │   │   ├── ic_plus.xml                # "+" icon
│   │       │   │   ├── ic_search.xml              # search icon
│   │       │   │   ├── ic_share.xml               # გაზიარების icon
│   │       │   │   ├── offers_bg.xml              # Offers სექციის ფონი
│   │       │   │   ├── oil_product.xml            # პროდუქტის placeholder
│   │       │   │   ├── payment_success.xml        # success checkmark
│   │       │   │   ├── rounded_bg.xml             # მომრგვალებული ფონი
│   │       │   │   └── search_bg.xml              # search bar-ის ფონი
│   │       │   │
│   │       │   ├── layout/
│   │       │   │   ├── activity_empty_cart.xml    # ცარიელი კალათის UI
│   │       │   │   ├── activity_product_details.xml # პროდუქტის დეტალების UI
│   │       │   │   ├── activity_my_cart.xml       # კალათის UI (+/-, Total)
│   │       │   │   └── activity_payment_success.xml # წარმატების UI
│   │       │   │
│   │       │   ├── mipmap-anydpi-v26/
│   │       │   │   └── ic_launcher.xml            # App icon
│   │       │   │
│   │       │   └── values/
│   │       │       ├── colors.xml                 # ფერები
│   │       │       ├── strings.xml                # strings რესურსები
│   │       │       └── themes.xml                 # App theme
│   │       │
│   │       └── AndroidManifest.xml                # App manifest (4 activity)
│   │
│   ├── build.gradle                               # App-level gradle
│   └── proguard-rules.pro                         # ProGuard rules
│
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties              # Gradle wrapper config
│
├── build.gradle                                    # Project-level gradle
├── settings.gradle                                 # Project settings
├── gradle.properties                               # Gradle properties
├── .gitignore                                      # Git ignore file
│
├── README.md                                       # პროექტის დოკუმენტაცია
├── INSTRUCTIONS.md                                 # გაშვების ინსტრუქცია
├── SUMMARY.md                                      # დავალების შეჯამება
└── PROJECT_STRUCTURE.md                            # ეს ფაილი

```

## ფაილების დანიშნულება

### Kotlin Activities (4 ეკრანი)

1. **EmptyCartActivity.kt**
   - ცარიელი კალათის ეკრანი
   - "Start Shopping" → ProductDetailsActivity

2. **ProductDetailsActivity.kt**
   - პროდუქტის დეტალები
   - `intent.putExtra("PRODUCT_PRICE", 120)` ✓
   - "Add To Cart" → MyCartActivity

3. **MyCartActivity.kt**
   - `intent.getIntExtra("PRODUCT_PRICE", 0)` ✓
   - "+" ღილაკი → quantity++ ✓
   - "-" ღილაკი → quantity-- (if > 1) ✓
   - `updateTotal()` → Total = price × quantity ✓
   - "Place Order" → PaymentSuccessActivity

4. **PaymentSuccessActivity.kt**
   - წარმატების შეტყობინება
   - "DONE" → EmptyCartActivity

### XML Layouts

- **activity_empty_cart.xml**: ცარიელი კალათის UI
- **activity_product_details.xml**: პროდუქტის გვერდი
- **activity_my_cart.xml**: კალათა (ყველაზე მნიშვნელოვანი - +/- ღილაკები)
- **activity_payment_success.xml**: დასტური

### Drawable Resources

18 drawable ფაილი:
- Icons: back, cart, delete, favorite, minus, plus, search, share
- Backgrounds: buttons, badges, circles, rounded corners
- Images: product placeholder, success checkmark

### Configuration Files

- **AndroidManifest.xml**: 4 activity-ის რეგისტრაცია
- **build.gradle**: dependencies
- **themes.xml**: Material Design theme
- **colors.xml**: ფერთა პალიტრა

### Documentation

- **README.md**: სრული პროექტის აღწერა
- **INSTRUCTIONS.md**: step-by-step გაშვების გზამკვლევი
- **SUMMARY.md**: დავალების შესრულების დეტალური ანგარიში

## მთავარი ფუნქციონალი კოდში

### MyCartActivity.kt - ყველაზე მნიშვნელოვანი ნაწილი

```kotlin
class MyCartActivity : AppCompatActivity() {
    private var productPrice: Int = 0
    private var quantity: Int = 1
    
    override fun onCreate(savedInstanceState: Bundle?) {
        // 1. მონაცემების მიღება
        productPrice = intent.getIntExtra("PRODUCT_PRICE", 0)
        
        // 2. რაოდენობის გაზრდა
        btnIncrease.setOnClickListener {
            quantity++
            updateTotal()
        }
        
        // 3. რაოდენობის შემცირება (min: 1)
        btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateTotal()
            }
        }
    }
    
    // 4. Total-ის დათვლა
    private fun updateTotal() {
        val total = productPrice * quantity
        tvTotal.text = "$${total}"
    }
}
```

## ტესტირება

1. Empty Cart → "Start Shopping"
2. Product → "Add To Cart" (120$ გადაეცემა)
3. My Cart:
   - ✓ ჩანს ფასი: 120$
   - ✓ Initial Total: 120$
   - ✓ [+] → quantity: 2, Total: 240$
   - ✓ [+] → quantity: 3, Total: 360$
   - ✓ [-] → quantity: 2, Total: 240$
   - ✓ [-] → quantity: 1, Total: 120$
   - ✓ [-] → არ შემცირდება (დარჩება 1)
4. "Place Order" → Payment Success
5. "DONE" → Empty Cart

---

**სრული პროექტი მზადაა გასაშვებად Android Studio-ში!**

