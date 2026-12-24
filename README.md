# Tarif Defteri

Kotlin ile yazılmış Android tarif defteri. Tarifler telefonda SQLite ile saklanır, internet gerekmez.

## Özellikler

- Tarif ekleme (süre, kişi sayısı, malzemeler, yapılışı)
- Tarifleri listeleme, detayını görme, düzenleme ve silme
- Boş deftere tek dokunuşla örnek tarif ekleme
- **Evde ne var?** Evdeki malzemeleri yaz; eksiği en az olan tarif en üstte çıkar, eksik malzemeler altında yazar

## Arama nasıl çalışıyor?

`MalzemeArama.kt` malzeme adlarını sadeleştirip (küçük harf, Türkçe karakter, çoğul eki) kelimeleri sondan karşılaştırır. Böylece "peynir" yazınca "beyaz peynir" bulunur, "domates" yazınca "domates salçası" bulunmaz.

Testleri çalıştırmak için: `./gradlew test`

## Çalıştırma

Projeyi Android Studio ile aç, telefonu USB ile bağla ve **Run** düğmesine bas. Android 8.0 ve üstü gerekir.
