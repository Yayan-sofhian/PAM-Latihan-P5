# P5 - Navigasi Antar Layar (Latihan Mandiri)

Project latihan untuk Pertemuan 5 (Modul 05 - Navigasi Antar Layar).
Isinya hasil mengerjakan Hands-on 1-3 beserta perbaikannya, plus tantangan
mengubah rute string menjadi rute bertipe.

## Isi latihan

| File | Isi |
|---|---|
| `shared/.../latihan/Handson1NavHostDasar.kt` | **Hands-on 1**: `NavHost` + `NavController` dengan dua layar ("home" dan "detail"). Dari Home pindah lewat `navigate()`, dari Detail kembali lewat `popBackStack()`. |
| `shared/.../latihan/Handson2PassingData.kt` | **Hands-on 2**: passing data lewat argumen rute string — `"detail/{itemId}"` dengan `navArgument("itemId") { type = NavType.IntType }`, dibaca dengan `backStackEntry.arguments?.getInt("itemId")`. |
| `shared/.../latihan/Handson2RuteBertipe.kt` | **Tantangan**: versi rute bertipe (`@Serializable` + `entry.toRoute<RuteDetailBarang>()`) sehingga salah tipe/ketik ditolak compiler. |
| `shared/.../latihan/Handson3BottomNavigation.kt` | **Hands-on 3**: bottom navigation 3 tab (Home/Search/Profil) dengan perbaikan bug back stack (`popUpTo(startDestination) + saveState + launchSingleTop + restoreState`). |

Menu di `shared/.../App.kt` hanya untuk memilih latihan yang dibuka. Di dalam
tiap latihan, navigasi memakai `NavHost` sungguhan.

## Cara menjalankan

```powershell
.\gradlew.bat :androidApp:installDebug
```

atau buka project ini di Android Studio lalu Run.

## Catatan

- Bug back stack pada Hands-on 3: sebelum diperbaiki, `navigate(route)` tanpa
  opsi membuat back stack menumpuk sehingga tombol Kembali harus ditekan
  berkali-kali. Setelah memakai empat opsi di atas, satu kali Kembali sudah
  balik ke tab awal.
- Percobaan `nav.navigate("detail/abc")` pada rute string tetap bisa di-build
  tetapi aplikasi crash saat dijalankan (`IllegalArgumentException: Navigation
  destination that matches route detail/abc cannot be found in the navigation
  graph`). Ini alasan proyek memakai rute bertipe.
