package com.tarifdefteri

/** Defter boşken tek dokunuşla eklenebilen başlangıç tarifleri. */
val ORNEK_TARIFLER = listOf(
    Tarif(
        ad = "Menemen",
        sureDk = 20,
        kisi = 2,
        yapilis = "Biberleri doğrayıp yağda kavur.\n" +
            "Rendelenmiş domatesi ekle, suyunu çekene kadar pişir.\n" +
            "Yumurtaları kır, hafifçe karıştır ve tuzunu ayarla.",
        malzemeler = listOf(
            Malzeme("yumurta", "3 adet"),
            Malzeme("domates", "3 adet"),
            Malzeme("yeşil biber", "2 adet"),
            Malzeme("sıvı yağ", "2 yemek kaşığı"),
            Malzeme("tuz", "1 çay kaşığı")
        )
    ),
    Tarif(
        ad = "Mercimek Çorbası",
        sureDk = 35,
        kisi = 4,
        yapilis = "Soğan ve havucu yağda kavur.\n" +
            "Yıkanmış mercimeği ve suyu ekle, yumuşayana kadar pişir.\n" +
            "Blenderdan geçir, tuzunu ekleyip bir taşım daha kaynat.",
        malzemeler = listOf(
            Malzeme("kırmızı mercimek", "1 su bardağı"),
            Malzeme("soğan", "1 adet"),
            Malzeme("havuç", "1 adet"),
            Malzeme("sıvı yağ", "2 yemek kaşığı"),
            Malzeme("su", "6 su bardağı"),
            Malzeme("tuz", "1 tatlı kaşığı")
        )
    ),
    Tarif(
        ad = "Krep",
        sureDk = 25,
        kisi = 3,
        yapilis = "Yumurta, süt, un ve tuzu pürüzsüz olana kadar çırp.\n" +
            "Yağlanmış tavaya birer kepçe dök, iki yüzünü de pişir.",
        malzemeler = listOf(
            Malzeme("yumurta", "2 adet"),
            Malzeme("süt", "2 su bardağı"),
            Malzeme("un", "1,5 su bardağı"),
            Malzeme("sıvı yağ", "1 yemek kaşığı"),
            Malzeme("tuz", "1 çay kaşığı")
        )
    ),
    Tarif(
        ad = "Domatesli Makarna",
        sureDk = 25,
        kisi = 3,
        yapilis = "Makarnayı tuzlu suda haşla.\n" +
            "Sarımsağı yağda çevir, rendelenmiş domatesi ekleyip 10 dakika pişir.\n" +
            "Makarnayla karıştır.",
        malzemeler = listOf(
            Malzeme("makarna", "1 paket"),
            Malzeme("domates", "3 adet"),
            Malzeme("sarımsak", "2 diş"),
            Malzeme("sıvı yağ", "2 yemek kaşığı"),
            Malzeme("tuz", "1 tatlı kaşığı"),
            Malzeme("su", "2 litre")
        )
    ),
    Tarif(
        ad = "Pirinç Pilavı",
        sureDk = 30,
        kisi = 4,
        yapilis = "Pirinci yıkayıp süz.\n" +
            "Tereyağında 3-4 dakika kavur.\n" +
            "Sıcak suyu ve tuzu ekle, kısık ateşte suyunu çekene kadar pişir.\n" +
            "10 dakika demlendir.",
        malzemeler = listOf(
            Malzeme("pirinç", "2 su bardağı"),
            Malzeme("tereyağı", "2 yemek kaşığı"),
            Malzeme("su", "3 su bardağı"),
            Malzeme("tuz", "1 tatlı kaşığı")
        )
    ),
    Tarif(
        ad = "Patates Kavurması",
        sureDk = 30,
        kisi = 2,
        yapilis = "Patatesleri küp doğra, yağda kapağı kapalı yumuşayana kadar pişir.\n" +
            "Soğanı ekle, birlikte kızart.\n" +
            "Tuz ve karabiberle bitir.",
        malzemeler = listOf(
            Malzeme("patates", "4 adet"),
            Malzeme("soğan", "1 adet"),
            Malzeme("sıvı yağ", "4 yemek kaşığı"),
            Malzeme("tuz", "1 çay kaşığı"),
            Malzeme("karabiber", "1 çay kaşığı")
        )
    ),
    Tarif(
        ad = "Yayla Çorbası",
        sureDk = 35,
        kisi = 4,
        yapilis = "Pirinci suda yumuşayana kadar haşla.\n" +
            "Ayrı bir kapta yoğurt, yumurta ve unu pürüzsüz olana kadar çırp.\n" +
            "Tencereden aldığın sıcak suyu azar azar yoğurda ekleyip ılıştır, sonra karışımı yavaşça tencereye dök.\n" +
            "Sürekli karıştırarak kaynat, kısık ateşte 10 dakika pişir ve tuzunu en son ekle.\n" +
            "Tereyağını eritip naneyi içinde birkaç saniye çevir, çorbanın üzerine gezdir.",
        malzemeler = listOf(
            Malzeme("pirinç", "yarım su bardağı"),
            Malzeme("yoğurt", "2 su bardağı"),
            Malzeme("yumurta", "1 adet"),
            Malzeme("un", "1 yemek kaşığı"),
            Malzeme("tereyağı", "2 yemek kaşığı"),
            Malzeme("kuru nane", "1 tatlı kaşığı"),
            Malzeme("su", "6 su bardağı"),
            Malzeme("tuz", "1 tatlı kaşığı")
        )
    ),
    Tarif(
        ad = "Çoban Salata",
        sureDk = 10,
        kisi = 4,
        yapilis = "Domates, salatalık ve biberleri küçük küp doğra.\n" +
            "Soğanı ince doğra, maydanozu kıy.\n" +
            "Hepsini karıştır; zeytinyağı, yarım limonun suyu ve tuzla tatlandır.",
        malzemeler = listOf(
            Malzeme("domates", "3 adet"),
            Malzeme("salatalık", "2 adet"),
            Malzeme("yeşil biber", "2 adet"),
            Malzeme("soğan", "1 adet"),
            Malzeme("maydanoz", "yarım demet"),
            Malzeme("limon", "yarım"),
            Malzeme("zeytinyağı", "3 yemek kaşığı"),
            Malzeme("tuz", "1 çay kaşığı")
        )
    ),
    Tarif(
        ad = "Tavuk Sote",
        sureDk = 35,
        kisi = 4,
        yapilis = "Yağı geniş bir tavada kızdır, tavukları suyunu çekip hafif kızarana kadar kavur.\n" +
            "Doğranmış soğan ve biberleri ekle, 5 dakika çevir.\n" +
            "Sarımsağı ve küp doğranmış domatesleri ekle.\n" +
            "Kapağını kapat, tavukların içi tamamen pişene kadar kısık ateşte 15 dakika pişir.\n" +
            "Tuz, karabiber ve kekikle tatlandır.",
        malzemeler = listOf(
            Malzeme("tavuk", "500 g kuşbaşı"),
            Malzeme("soğan", "1 adet"),
            Malzeme("yeşil biber", "3 adet"),
            Malzeme("domates", "2 adet"),
            Malzeme("sarımsak", "2 diş"),
            Malzeme("sıvı yağ", "3 yemek kaşığı"),
            Malzeme("kekik", "1 çay kaşığı"),
            Malzeme("tuz", "1 tatlı kaşığı"),
            Malzeme("karabiber", "yarım çay kaşığı")
        )
    ),
    Tarif(
        ad = "Kuru Köfte",
        sureDk = 40,
        kisi = 4,
        yapilis = "Soğanı rendeleyip suyunu sık, maydanozu ince kıy.\n" +
            "Ekmeği ufala; kıyma, yumurta, soğan, maydanoz ve baharatlarla 5 dakika yoğur.\n" +
            "Karışımı buzdolabında 15 dakika dinlendir, parmak şeklinde köfteler yap.\n" +
            "Kızgın yağda orta ateşte, içinde pembelik kalmayana kadar her yanını kızart.",
        malzemeler = listOf(
            Malzeme("kıyma", "500 g"),
            Malzeme("soğan", "1 adet"),
            Malzeme("bayat ekmek", "2 dilim"),
            Malzeme("yumurta", "1 adet"),
            Malzeme("maydanoz", "yarım demet"),
            Malzeme("kimyon", "1 çay kaşığı"),
            Malzeme("sıvı yağ", "yarım su bardağı"),
            Malzeme("tuz", "1 tatlı kaşığı"),
            Malzeme("karabiber", "1 çay kaşığı")
        )
    ),
    Tarif(
        ad = "Karnıyarık",
        sureDk = 70,
        kisi = 4,
        yapilis = "Patlıcanları alaca soy, tuzlu suda 15 dakika beklet ve kurula.\n" +
            "Yağda her yanını kızartıp fırın kabına diz, ortalarını yar.\n" +
            "Soğan ve kıymayı kavur; biber, sarımsak, bir domates ve salçanın yarısını ekleyip 10 dakika pişir, tuz ve karabiberini ayarla.\n" +
            "Harcı patlıcanlara doldur, üzerlerine kalan domatesin dilimlerini koy.\n" +
            "Kalan salçayı sıcak suyla açıp kaba dök, 190 derece fırında 30 dakika pişir.",
        malzemeler = listOf(
            Malzeme("patlıcan", "4 adet"),
            Malzeme("kıyma", "250 g"),
            Malzeme("soğan", "1 adet"),
            Malzeme("yeşil biber", "2 adet"),
            Malzeme("domates", "2 adet"),
            Malzeme("sarımsak", "2 diş"),
            Malzeme("domates salçası", "1 yemek kaşığı"),
            Malzeme("sıvı yağ", "1 su bardağı"),
            Malzeme("su", "1 su bardağı"),
            Malzeme("tuz", "1 tatlı kaşığı"),
            Malzeme("karabiber", "1 çay kaşığı")
        )
    ),
    Tarif(
        ad = "Kuru Fasulye",
        sureDk = 90,
        kisi = 6,
        yapilis = "Fasulyeyi bir gece önceden bol suda beklet (süreye dahil değil), suyunu döküp yıka.\n" +
            "Temiz suda kaynat, tamamen yumuşayana kadar yaklaşık 50 dakika haşlayıp süz.\n" +
            "Soğanı yağda kavur, salçayı ekleyip 2 dakika çevir.\n" +
            "Fasulyeyi ve sıcak suyu ekle, kısık ateşte 25 dakika pişir.\n" +
            "Tuzunu ekleyip 5 dakika daha pişir.",
        malzemeler = listOf(
            Malzeme("kuru fasulye", "2 su bardağı"),
            Malzeme("soğan", "1 adet"),
            Malzeme("domates salçası", "2 yemek kaşığı"),
            Malzeme("sıvı yağ", "4 yemek kaşığı"),
            Malzeme("su", "4 su bardağı"),
            Malzeme("tuz", "1 tatlı kaşığı")
        )
    ),
    Tarif(
        ad = "Mücver",
        sureDk = 35,
        kisi = 4,
        yapilis = "Kabakları rendele, tuzlayıp 10 dakika beklet ve suyunu iyice sık.\n" +
            "Yumurta, un, ufalanmış peynir, kıyılmış dereotu ve karabiberi ekleyip karıştır.\n" +
            "Kızgın yağa kaşıkla dök, iki yüzünü de altın rengi olana kadar kızart.\n" +
            "Kâğıt havluya al, yoğurtla servis edebilirsin.",
        malzemeler = listOf(
            Malzeme("kabak", "3 adet"),
            Malzeme("yumurta", "2 adet"),
            Malzeme("un", "1 su bardağı"),
            Malzeme("beyaz peynir", "100 g"),
            Malzeme("dereotu", "yarım demet"),
            Malzeme("sıvı yağ", "yarım su bardağı"),
            Malzeme("tuz", "1 çay kaşığı"),
            Malzeme("karabiber", "yarım çay kaşığı")
        )
    ),
    Tarif(
        ad = "Peynirli Poğaça",
        sureDk = 50,
        kisi = 8,
        yapilis = "Yumurtanın sarısını üzeri için ayır.\n" +
            "Yumuşak tereyağı, yoğurt, sıvı yağ, yumurta akı ve tuzu karıştır.\n" +
            "Un ve kabartma tozunu azar azar ekleyip ele yapışmayan yumuşak bir hamur yoğur.\n" +
            "Peyniri kıyılmış maydanozla karıştır, hamurdan aldığın parçalara doldurup kapat.\n" +
            "Üzerlerine yumurta sarısı sür, 180 derece fırında 25-30 dakika kızarana kadar pişir.",
        malzemeler = listOf(
            Malzeme("un", "4 su bardağı"),
            Malzeme("tereyağı", "125 g"),
            Malzeme("yoğurt", "1 su bardağı"),
            Malzeme("sıvı yağ", "yarım su bardağı"),
            Malzeme("yumurta", "1 adet"),
            Malzeme("kabartma tozu", "1 paket"),
            Malzeme("beyaz peynir", "200 g"),
            Malzeme("maydanoz", "yarım demet"),
            Malzeme("tuz", "1 çay kaşığı")
        )
    ),
    Tarif(
        ad = "Fırınsız Sütlaç",
        sureDk = 50,
        kisi = 6,
        yapilis = "Pirinci suyla yumuşayıp suyunu çekene kadar haşla.\n" +
            "Sütün yarım bardağını nişastayı açmak için ayır, kalanını pirince ekleyip kaynat.\n" +
            "Şekeri ekle, kısık ateşte 15 dakika karıştırarak pişir.\n" +
            "Nişastayı ayırdığın soğuk sütle açıp yavaşça ekle, koyulaşana kadar 5 dakika karıştır.\n" +
            "Vanilini ekle, kâselere paylaştır, soğuyunca buzdolabına koy.",
        malzemeler = listOf(
            Malzeme("süt", "1 litre"),
            Malzeme("pirinç", "yarım su bardağı"),
            Malzeme("su", "1,5 su bardağı"),
            Malzeme("toz şeker", "1 su bardağı"),
            Malzeme("nişasta", "2 yemek kaşığı"),
            Malzeme("vanilin", "1 paket")
        )
    ),
    Tarif(
        ad = "Islak Kek",
        sureDk = 55,
        kisi = 10,
        yapilis = "Fırını 180 dereceye ısıt.\n" +
            "Yumurtaları 1,5 su bardağı şekerle köpürene kadar çırp.\n" +
            "1 su bardağı süt, sıvı yağ ve 3 yemek kaşığı kakaoyu ekleyip karıştır.\n" +
            "Un, kabartma tozu ve vanilini eleyerek ekle, yağlanmış kalıba dök ve 35 dakika pişir.\n" +
            "Sos için kalan süt, 2 yemek kaşığı şeker ve 1 yemek kaşığı kakaoyu karıştırarak kaynat.\n" +
            "Kek ılıyınca dilimle, sıcak sosu üzerine gezdirip çekmesini bekle.",
        malzemeler = listOf(
            Malzeme("yumurta", "3 adet"),
            Malzeme("toz şeker", "1,5 su bardağı + 2 yemek kaşığı"),
            Malzeme("süt", "2 su bardağı"),
            Malzeme("sıvı yağ", "1 su bardağı"),
            Malzeme("kakao", "4 yemek kaşığı"),
            Malzeme("un", "2 su bardağı"),
            Malzeme("kabartma tozu", "1 paket"),
            Malzeme("vanilin", "1 paket")
        )
    ),
    Tarif(
        ad = "Damla Çikolatalı Kurabiye",
        sureDk = 35,
        kisi = 6,
        yapilis = "Fırını 180 dereceye ısıt.\n" +
            "Yumuşak tereyağını şekerle krema gibi olana kadar çırp, yumurta ve vanilini ekle.\n" +
            "Un, kabartma tozu ve tuzu ekleyip kısaca karıştır, damla çikolatayı kat.\n" +
            "Ceviz büyüklüğünde yuvarlayıp aralıklı diz, hafifçe bastır (yaklaşık 20 adet çıkar).\n" +
            "Kenarları renk alana kadar 12-14 dakika pişir; sıcakken yumuşaktır, soğuyunca sertleşir.",
        malzemeler = listOf(
            Malzeme("un", "2 su bardağı"),
            Malzeme("tereyağı", "125 g"),
            Malzeme("toz şeker", "3/4 su bardağı"),
            Malzeme("yumurta", "1 adet"),
            Malzeme("damla çikolata", "1 su bardağı"),
            Malzeme("kabartma tozu", "1 çay kaşığı"),
            Malzeme("vanilin", "1 paket"),
            Malzeme("tuz", "1 tutam")
        )
    ),
    Tarif(
        ad = "Un Kurabiyesi",
        sureDk = 40,
        kisi = 8,
        yapilis = "Fırını 160 dereceye ısıt.\n" +
            "Oda sıcaklığındaki tereyağını pudra şekeriyle beyazlaşana kadar çırp.\n" +
            "Nişasta ve vanilini ekle, unu azar azar katıp yumuşak bir hamur yoğur.\n" +
            "Rulo yapıp verev dilimle, yağlı kâğıt serili tepsiye diz.\n" +
            "Rengi beyaz kalacak şekilde 20 dakika pişir, soğumadan yerinden oynatma.\n" +
            "Üzerine pudra şekeri ele.",
        malzemeler = listOf(
            Malzeme("tereyağı", "250 g"),
            Malzeme("pudra şekeri", "1 su bardağı"),
            Malzeme("nişasta", "1 su bardağı"),
            Malzeme("un", "2,5 su bardağı"),
            Malzeme("vanilin", "1 paket")
        )
    ),
    Tarif(
        ad = "Elmalı Kurabiye",
        sureDk = 70,
        kisi = 8,
        yapilis = "Elmaları rendele, toz şekerle suyunu çekene kadar pişir; ceviz ve tarçını ekleyip soğut.\n" +
            "Yumuşak tereyağı, yoğurt, sıvı yağ ve pudra şekerini karıştır.\n" +
            "Un ve kabartma tozunu ekleyip yumuşak bir hamur yoğur.\n" +
            "Hamurdan parçalar açıp içine harç koy, rulo şeklinde sar.\n" +
            "180 derece fırında 25 dakika pişir, soğuyunca pudra şekeri serp.",
        malzemeler = listOf(
            Malzeme("elma", "3 adet"),
            Malzeme("toz şeker", "3 yemek kaşığı"),
            Malzeme("ceviz", "yarım su bardağı dövülmüş"),
            Malzeme("tarçın", "1 tatlı kaşığı"),
            Malzeme("tereyağı", "125 g"),
            Malzeme("yoğurt", "yarım su bardağı"),
            Malzeme("sıvı yağ", "çeyrek su bardağı"),
            Malzeme("pudra şekeri", "yarım su bardağı"),
            Malzeme("un", "3 su bardağı"),
            Malzeme("kabartma tozu", "1 paket")
        )
    ),
    Tarif(
        ad = "Mozaik Pasta",
        sureDk = 30,
        kisi = 8,
        yapilis = "Bisküvileri iri parçalar halinde kır.\n" +
            "Süt, şeker, kakao ve tereyağını karıştırarak kaynat, ateşten alıp ılıt.\n" +
            "Sosu bisküvilere döküp ezmeden karıştır.\n" +
            "Streç filme koyup rulo yap, sıkıca sar.\n" +
            "Buzlukta en az 4 saat beklet (süreye dahil değil), dilimleyip servis et.",
        malzemeler = listOf(
            Malzeme("petibör bisküvi", "350 g"),
            Malzeme("tereyağı", "125 g"),
            Malzeme("süt", "1 su bardağı"),
            Malzeme("toz şeker", "3/4 su bardağı"),
            Malzeme("kakao", "3 yemek kaşığı")
        )
    ),
    Tarif(
        ad = "Revani",
        sureDk = 65,
        kisi = 10,
        yapilis = "Şerbet için su ve 2,5 su bardağı şekeri kaynat, birkaç damla limon suyu ekleyip 10 dakika pişir ve soğut.\n" +
            "Yumurtaları 1 su bardağı şekerle köpürene kadar çırp, yoğurt ve sıvı yağı ekle.\n" +
            "İrmik, un, kabartma tozu ve vanilini ekleyip karıştır, yağlanmış tepsiye dök.\n" +
            "180 derece fırında üzeri kızarana kadar 35 dakika pişir.\n" +
            "Fırından çıkınca 5 dakika beklet, soğuk şerbeti sıcak tatlının üzerine dök ve çekmesini bekle.",
        malzemeler = listOf(
            Malzeme("yumurta", "3 adet"),
            Malzeme("toz şeker", "3,5 su bardağı"),
            Malzeme("yoğurt", "1 su bardağı"),
            Malzeme("sıvı yağ", "1 su bardağı"),
            Malzeme("irmik", "1 su bardağı"),
            Malzeme("un", "1,5 su bardağı"),
            Malzeme("kabartma tozu", "1 paket"),
            Malzeme("vanilin", "1 paket"),
            Malzeme("su", "3 su bardağı"),
            Malzeme("limon", "çeyrek")
        )
    )
)
