# VexoraAC 1.0.0

Paper 1.21.11 / Java 21 için başlangıç projesi.

## Bu sürümde
- Survival/Adventure oyuncularının uçuş açma denemesi engellenir.
- Yetkililere uyarı gider ve konsola log yazılır.
- Creative/Spectator uçuşu engellenmez.
- `/vexoraac reload` config'i yeniler.

## Gerçekçi güvenlik sınırları
Hiçbir anti-cheat her hileyi veya XMacro gibi belirli bir client'ı yüzde 100 tespit edemez.
Sunucu tarafı eklenti oyuncunun bilgisayarındaki client adını güvenilir biçimde okuyamaz.
Force-op ise normal bir hile kontrolü değildir; çoğunlukla sunucu/eklenti açığı veya
panel/console erişimi problemidir. Anti-cheat tek başına buna karşı garanti vermez.

Koruma için:
- Paper ve tüm eklentileri güncel tut.
- Bilinmeyen veya kaynağı belirsiz JAR yükleme.
- OP ve panel erişimini yalnızca güvendiğin hesaplara ver.
- Güçlü, benzersiz panel/FTP parolası ve mümkünse iki aşamalı doğrulama kullan.
- LuckPerms ile en az yetki ilkesini uygula.
- Yedek al ve eklenti güncellemelerini test sunucusunda dene.

Bu başlangıç sürümü kapsamlı anti-cheat değildir; uçuş engelleme ve bildirim içerir.
Diğer kontroller ayrıca geliştirilip test edilmelidir.

## Derleme
Java 21 ve Gradle 8.10+: `gradle clean build`
Çıktı: `build/libs/VexoraAC-1.0.0.jar`
