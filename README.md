# NammaVastra

NammaVastra is an Android shopping app built with Jetpack Compose, Firebase Authentication, and Cloud Firestore. The app showcases a handloom saree marketplace UI with product browsing, wishlist, cart, and order screens.

## Key Features

- Jetpack Compose UI with Material 3 design
- Firebase Authentication (email/password)
- Firestore product feed and search
- Product details, add to cart, wishlist
- Payment selection UI and order confirmation
- Profile screen and order history
- Bottom navigation and navigation drawer

## Project Structure

- `app/build.gradle.kts` - Android application module configuration
- `app/src/main/AndroidManifest.xml` - app manifest and permissions
- `app/src/main/java/com/yatheesha/nammavastra/` - Compose screens and navigation
- `app/src/main/res/` - application resources and drawable assets
- `gradle/libs.versions.toml` - version catalog for dependencies

## Screens

- `SplashScreen` - animated launch screen
- `FirestoreScreen` - main product feed and Firestore integration
- `HomeScreen` - static product showcase sample screen
- `LoginScreen` / `SignupScreen` - Firebase Auth screens
- `ProductDetailsScreen` - saree details, add to cart/wishlist
- `CartScreen` - cart list with total and checkout action
- `WishlistScreen` - saved favorites list
- `PaymentScreen` - payment method selection
- `OrderScreen` - order confirmation
- `OrderHistoryScreen` - sample order history
- `ProfileScreen` - user profile and logout
- `NotificationScreen` - app notification list

## Dependencies

- Android Gradle Plugin 9.0.1
- Kotlin 2.0.21
- Jetpack Compose (BOM `2024.09.00`)
- AndroidX Core KTX
- AndroidX Lifecycle Runtime KTX
- AndroidX Activity Compose
- AndroidX Navigation Compose
- Firebase Auth KTX
- Firebase Firestore KTX

## Build Requirements

- Android Studio Flamingo or newer
- JDK 17+ compatible with Gradle toolchain
- Min SDK 24, Target SDK 36

## Run Instructions

1. Open the project in Android Studio.
2. Ensure `local.properties` points to your Android SDK.
3. Sync Gradle.
4. Build and run on an emulator or connected device.

From the command line:

```powershell
cd c:\Users\Yatheesh\AndroidStudioProjects\NammaVastra2
.\gradlew.bat clean assembleDebug
.\gradlew.bat installDebug
```

## Firebase Setup

This app uses Firebase services and includes a `google-services.json` file in `app/`.

- Enable Firebase Authentication for Email/Password
- Enable Cloud Firestore and create a `products` collection
- Product documents should match the `Product` data class fields:
	- `name` (String)
	- `price` (String)
	- `description` (String)
	- `imageRes` is mapped in code to local drawable resources
	- `quantity` (Int)
	- `rating` (Float)

## Notes

- Cart and wishlist are stored in-memory using singleton managers and are not persisted.
- `FirestoreScreen` loads products from Firestore on startup and maps certain items to local drawable assets.
- The app currently begins on the splash screen and navigates to the Firestore catalog.
- Login and signup screens exist, but the initial flow goes directly to the feed; navigation can be updated if authentication gating is required.

## Suggestions

- Add a proper auth guard to require login before browsing or checkout.
- Persist cart and wishlist state using Firestore or local storage.
- Add product detail descriptions and dynamic image handling from Firestore.
- Improve route parameter handling for product details and add `NavArgs` safely.

## License

This repository does not include a license file. Add one if you plan to publish or share the project.
