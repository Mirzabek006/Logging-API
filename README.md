Logging API
Logging nima?
Logging — bu dasturda muhim ma’lumotlarni (masalan, xabarlar, xatolar, holatlar) maxsus faylga yoki
konsolga yozish jarayoni. U quyidagi maqsadlarda ishlatiladi:
• Xatolarni aniqlash: Dasturda xato yuzaga kelganda uning sababini aniqlash. 
• Monitoring: Dastur real vaqtda qanday ishlayotganini kuzatish. 
• Audit: Foydalanuvchi harakatlarini yoki tizim o‘zgarishlarini yozib borish. 
• Debugging: Kodni tahlil qilish va muammolarni topish.
Logging API
Java 1.4 versiyasida logging uchun rasmiy API sifatida java.util.logging paketi qo‘shilgan. Bu Java Util 
Logging (JUL) deb ataladi va JDKning standart qismi sifatida keladi. Java 1.4 da kiritilgan
java.util.logging paketi dasturchilarga logging imkoniyatlarini taqdim etadi, bu esa tashqi kutubxonalarga
ehtiyoj sezmasdan loggingni amalga oshirishga yordam beradi. JUL oddiy, lekin moslashuvchan
tuzilishga ega bo‘lib, loglarni konsolga, faylga yoki boshqa joylarga yozishni qo‘llab-quvvatlaydi.
Asosiy xususiyatlari:
• Log darajalari (levels) mavjud.
• Log xabarlarini turli joylarga yo‘naltirish uchun handler’lar.
• Konfiguratsiya fayllari orqali sozlash imkoniyati.
• Oddiy va kichik loyihalar uchun yetarli funksionallik.
Logging APIning asosiy class’lari
1. Logger class’i - Log xabarlarini yaratish va yuborish uchun asosiy class. Har bir class yoki modul
uchun alohida Logger obyekti ishlatiladi.
•Qanday yaratiladi: Logger.getLogger(String name) statik metodi orqali.
•Asosiy metodlar: 
• log(Level level, String msg): Belgilangan darajadagi log xabarini yozadi.
• info(String msg): INFO darajasidagi xabar.
• warning(String msg): WARNING darajasidagi xabar.
• severe(String msg): SEVERE darajasidagi xabar.
• fine(String msg), finer(String msg), finest(String msg): Debugging uchun batafsil xabarlar.
2. Level class’i - Log xabarlarining muhimlik darajasini
belgilaydi.
• Standart darajalar (yuqoridan pastgacha): 
• SEVERE (1000): Jiddiy xatolar.
• WARNING (900): Ogohlantirishlar.
• INFO (800): Umumiy ma’lumot.
• CONFIG (700): Konfiguratsiya ma’lumotlari.
• FINE (500): Oddiy debug ma’lumotlari.
• FINER (400): Batafsilroq debug.
• FINEST (300): Eng batafsil debug.
• ALL: Barcha xabarlarni yoqish.
• OFF: Loggingni o‘chirish.
3. Handler class’i - Log xabarlarini qayerga yuborishni boshqaradi (masalan, konsol, fayl yoki tarmoq).
• Asosiy turlari: 
• ConsoleHandler: Loglarni konsolga chiqaradi.
• StreamHandler: Log xabarlarini OutputStream obyektiga yozadi.
• FileHandler: Loglarni faylga yozadi.
• SocketHandler: Loglarni tarmoq orqali yuboradi.
• MemoryHandler: Xabarlar vaqtincha xotirada saqlanadi.
4. Formatter class’i - Log xabarlarining ko‘rinishini (formatini) sozlaydi.
• Standart turlari: 
• SimpleFormatter: Oddiy matnli format.
• XMLFormatter: Loglarni XML formatida saqlaydi.
5. LogRecord class’i - har bir log xabarini ifodalovchi obyekt. Logger tomonidan handler’ga uzatiladi.
• Asosiy xususiyatlari: 
• getLevel(): Xabar darajasini qaytaradi.
• getMessage(): Xabar matnini qaytaradi.
• getMillis(): Xabar yozilgan vaqtni qaytaradi.
6. Filter class - log xabarlarini qabul qilish yoki rad etishni belgilash uchun ishlatiladi. U log xabarlarining
Logger yoki Handler tomonidan qayta ishlanishidan oldin ularga qo‘shimcha shartlar qo‘yish imkonini
beradi. Filter interfeysi Java 1.4 versiyasidan boshlab java.util.logging paketida mavjud bo‘lib, logging 
jarayonini nozik sozlash uchun foydalaniladi.
• Asosiy metod: boolean isLoggable(LogRecord record) — bu metod log xabarining yozilishi mumkin yoki
mumkin emasligini aniqlaydi.
Filterning vazifasi
• Log xabarlarini filtrlab, faqat muayyan shartlarga mos keladigan xabarlarni qoldirish.
• Masalan: 
• Faqat ma’lum darajadagi loglarni (masalan, SEVERE) yozish.
• Xabar matnida muayyan kalit so‘z bo‘lsa, log qilish.
• Muayyan sinf yoki vaqt oralig‘idagi loglarni filtrlab olish.
Filter Logger yoki Handler obyektlariga biriktirilishi mumkin:
• Agar Loggerga qo‘yilsa, u shu logger orqali kelgan barcha xabarlarni filtrlaydi.
• Agar Handlerga qo‘yilsa, faqat shu handler tomonidan qayta ishlanadigan xabarlarga ta’sir qiladi.
Filter interfeysi
Filter interfeysi faqat bitta metodni talab qiladi:
• Parametr: LogRecord — log xabarining barcha ma’lumotlarini (daraja, matn, vaqt, sinf nomi va boshqalar) 
o‘z ichiga oladi. 
• Qaytarish qiymati: 
• true — xabar log qilinadi. 
• false — xabar log qilinmaydi.
SimpleFormatter 
SimpleFormatter - Log xabarlarini oddiy, o‘qilishi oson matnli formatda chiqaradi. SimpleFormatterning
o‘ziga xos standart shakli bor, lekin uni konfiguratsiya orqali qisman o‘zgartirish mumkin (Java 1.4 va
undan keyingi versiyalarda).
Standart chiqish namunasi:
Apr 25, 2025 3:45:12 PM com.example.MyClass main
SEVERE: Bu jiddiy xato xabari
Bu format quyidagi elementlarni o‘z ichiga oladi:
• Sana va vaqt (masalan, Apr 25, 2025 3:45:12 PM).
• Logger nomi yoki sinf nomi (masalan, com.example.MyClass).
• Metod nomi (masalan, main).
• Log darajasi (masalan, SEVERE).
• Xabar matni (masalan, Bu jiddiy xato xabari).
Java 7+ da pattern sozlash:
Java 7 dan boshlab logging.properties faylida java.util.logging.SimpleFormatter.format xususiyati
yordamida formatni o‘zgartirish mumkin. Bu yerda pattern’lar String.format uslubidagi belgilardan
foydalanadi:
• %1$s: Sana va vaqt.
• %2$s: Logger nomi (source class yoki logger nomi).
• %3$s: Metod nomi.
• %4$s: Log darajasi.
• %5$s: Xabar matni.
• %6$s: Thrown exception (agar mavjud bo‘lsa).
SimpleFormatter pattern’larini sozlash
1. SimpleFormatterning formatini o‘zgartirish uchun logging.properties faylida quyidagi tarzda
sozlamalar kiritiladi:
• %4$s: Log darajasi. 
• %5$s: Xabar matni. 
• %n: Yangi qator.
Natija:
INFO: Dastur boshlandi
SEVERE: Xato yuz berdi
2. Vaqt va logger nomini qo‘shish
java.util.logging.SimpleFormatter.format = %1$tb %1$td, %1$tY %1$tl:%1$tM:%1$tS %1$Tp %2$s %4$s: %5$s%n
• %1$tb: Oy (qisqa nomi, masalan, "Apr"). 
• %1$td: Kun. 
• %1$tY: Yil. 
• %1$tl:%1$tM:%1$tS: Soat, daqiqa, soniya. 
• %1$Tp: AM/PM. 
• %2$s: Logger nomi. 
• %4$s: Daraja. 
• %5$s: Xabar.
Natija:
Mar 25, 2025 3:45:12 PM com.example.MyClass INFO: Dastur boshlandi
Mar 25, 2025 3:45:12 PM com.example.MyClass SEVERE: Xato yuz berdi
FileHandler pattern’lari nima?
FileHandlerda “pattern” deganda log fayllarining nomlari va tuzilishini belgilash uchun ishlatiladigan
maxsus satr tushuniladi. Bu pattern’lar fayl nomini dinamik tarzda shakllantirishga imkon beradi
(masalan, vaqt, fayl raqami yoki foydalanuvchi ma’lumotlari asosida).
Pattern belgilari:
FileHandler quyidagi maxsus belgilarni qo‘llab-quvvatlaydi:
• %t: Tizimning vaqtinchalik (temporary) direktoriyasi (masalan, /tmp yoki C:\Temp).
• %h: Foydalanuvchining uy (home) direktoriyasi (masalan, System.getProperty("user.home")).
• %g: Fayl rotatsiyasi uchun avlod (generation) raqami (0, 1, 2, ...).
• %u: Takrorlanmas identifikator (unique number), agar bir nechta JVM bir faylga yozsa, nomlar
to‘qnashuvini oldini oladi.
• %%: Oddiy foiz belgisi sifatida ishlatiladi.
Qoida:
• Pattern’da yuqoridagi belgilarni qo‘llash orqali fayl nomlari dinamik tarzda yaratiladi.
• Agar rotatsiya ishlatilsa (limit va count berilgan bo‘lsa), %g avtomatik qo‘shilib, fayllar almashadi.
Misol:
FileHandler handler = new FileHandler("%h/mylog.log");
Natija: Foydalanuvchi uy direktoriyasida (masalan, C:\Users\Username\mylog.log yoki
/home/username/mylog.log) fayl yaratiladi.
LogManager
LogManager Java Util Logging (JUL) tizimida barcha Logger obyektlarini markazlashgan tarzda
boshqarish uchun ishlatiladi. U logger’larning konfiguratsiyasini saqlaydi, ularni yaratadi va global 
logging sozlamalarini nazorat qiladi. LogManager odatda bitta global obyekt sifatida ishlaydi va
getLogManager() statik metodi orqali olinadi. LogManager Java 1.4 versiyasidan boshlab
java.util.logging paketida mavjud bo‘lib, logging jarayonining “markazi” hisoblanadi.
LogManagerning vazifalari
• Logger’lar ro‘yxatini boshqarish: Har bir logger nomiga ko‘ra saqlanadi va kerak bo‘lganda
qaytariladi.
• Konfiguratsiyani o‘qish: logging.properties fayli yoki boshqa manbalar orqali logging sozlamalarini
yuklaydi.
• Global logging holatini nazorat qilish: Masalan, umumiy log darajasini yoki handler’larni sozlash.
• Logger’lar o‘rtasidagi ierarxiyani ta’minlash: Logger nomlari nuqta (.) bilan ajratilgan ierarxik
tuzilishga ega (masalan, com.example va com.example.sub).
