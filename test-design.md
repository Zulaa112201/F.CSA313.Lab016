# Лаб 16 — Тест дизайны хүснэгт (Хэсэг 1)

Хүлээгдэх үр дүн бүрийг зөвхөн спецификациас (`TicketPricing.java`-гийн Javadoc) тооцсон.

## 1. Equivalence partitioning — ангиуд

`basePrice(age)`-ийн оролтын огторгуй:

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|------|-----|------------------|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 <= age <= 5 | 0 |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 |
| E4 | Том хүн | 18 <= age <= 64 | 10000 |
| E5 | Ахмад | 65 <= age <= 120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

`finalPrice(age, weekend, groupSize)`-ийн нэмэлт хэмжигдэхүүнүүд:

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|------|----------|-----------------|
| F1 | Энгийн өдөр | weekend = false | Нэмэгдэлгүй |
| F2 | Амралтын өдөр | weekend = true | Суурь үнэ дээр +20% |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Жижиг бүлэг | 1 <= groupSize <= 9 | Хөнгөлөлтгүй |
| F5 | Том бүлэг | groupSize >= 10 | Нэмэгдлийн дараах үнээс -15% |
| F6 | Хүчингүй нас | age < 0 эсвэл age > 120 | basePrice-ийн IllegalArgumentException дамжина |

## 2. Boundary value analysis — зааг утгууд

| Зааг | Тестлэх утгууд | Яагаад |
|------|----------------|--------|
| age -1 / 0 | -1, 0 | Хүчингүй/багачуудын зааг (E1/E2) |
| age 5 / 6 | 5, 6 | Үнэгүй/хүүхдийн үнийн зааг (E2/E3) |
| age 17 / 18 | 17, 18 | Хүүхэд/том хүний зааг (E3/E4) |
| age 64 / 65 | 64, 65 | Том хүн/ахмадын зааг (E4/E5) |
| age 120 / 121 | 120, 121 | Ахмад/хүчингүй дээд зааг (E5/E6) |
| groupSize 0 / 1 | 0, 1 | Хүчингүй/хамгийн бага бүлгийн зааг (F3/F4) |
| groupSize 9 / 10 | 9, 10 | Хөнгөлөлт эхлэх зааг (F4/F5) |
| weekend | false, true | Эрэмбэгүй тул заагтай биш, хоёр утгыг хоёуланг нь шалгана (F1/F2) |

## 3. Тестийн төлөвлөгөө

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|----|----------|------------------|-----------|
| T1 | basePrice(-1) | IllegalArgumentException | E1 зааг |
| T2 | basePrice(0) | 0 | E2 доод зааг |
| T3 | basePrice(5) | 0 | E2 дээд зааг |
| T4 | basePrice(6) | 5000 | E3 доод зааг |
| T5 | basePrice(17) | 5000 | E3 дээд зааг |
| T6 | basePrice(18) | 10000 | E4 доод зааг |
| T7 | basePrice(64) | 10000 | E4 дээд зааг |
| T8 | basePrice(65) | 4000 | E5 доод зааг |
| T9 | basePrice(120) | 4000 | E5 дээд зааг |
| T10 | basePrice(121) | IllegalArgumentException | E6 зааг |
| T11 | finalPrice(30, false, 1) | 10000 | F1, F4 доод зааг |
| T12 | finalPrice(30, false, 9) | 10000 | F1, F4 дээд зааг |
| T13 | finalPrice(30, false, 10) | 8500 | F1, F5 доод зааг: 10000 × 0.85 |
| T14 | finalPrice(30, true, 1) | 12000 | F2, F4: 10000 × 1.20 |
| T15 | finalPrice(30, true, 9) | 12000 | F2, F4 дээд зааг |
| T16 | finalPrice(30, true, 10) | 10200 | F2, F5: 12000 × 0.85 |
| T17 | finalPrice(12, true, 1) | 6000 | E3, F2: 5000 × 1.20 |
| T18 | finalPrice(70, true, 10) | 4080 | E5, F2, F5: 4800 × 0.85 |
| T19 | finalPrice(3, true, 10) | 0 | E2, F2, F5: үнэгүй хэвээр |
| T20 | finalPrice(30, false, 0) | IllegalArgumentException | F3 зааг |
| T21 | finalPrice(-1, false, 1) | IllegalArgumentException | F6 доод зааг |
| T22 | finalPrice(121, false, 1) | IllegalArgumentException | F6 дээд зааг |
