# Лаборатори 15 — Git workflow, PR review ба CI

**Л. Мөнхжин · B242270094**

F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест

Хамтрагч Лувсанжал ([jal0115](https://github.com/jal0115)). [Хамтрагчийн PR #1](https://github.com/jal0115/lab15-sqat/pull/1)

Локал орчны хувилбарууд ([эх гаралт](results/versions.txt)).

```text
openjdk version "17.0.18" 2026-01-20
OpenJDK Runtime Environment Homebrew (build 17.0.18+0)
OpenJDK 64-Bit Server VM Homebrew (build 17.0.18+0, mixed mode, sharing)
Apache Maven 3.9.12 (848fbb4bf2d427b72bdb2471c22fced7ebd9a7a1)
Maven home: /opt/homebrew/Cellar/maven/3.9.12/libexec
Java version: 17.0.18, vendor: Homebrew, runtime: /opt/homebrew/Cellar/openjdk@17/17.0.18/libexec/openjdk.jdk/Contents/Home
Default locale: en_MN, platform encoding: UTF-8
OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
```

Төслийн үндсэн хавтсанд JDK 17 болон Maven ашиглан `mvn -B verify` ажиллуулна. Эцсийн хувилбарт 15 тест тэнцэж, `Calculator` классын гүйцэтгэгдэх 10 мөр, 4 салаа бүгд хамрагдсан.

## 1. Git ажлын урсгалын төлөв

Starter-ийн дөрвөн тест GitHub Actions дээр тэнцсэний дараа `main` салбарыг хамгаалав. Шууд push хийхэд GitHub `GH013: Repository rule violations found for refs/heads/main.` гэж татгалзсан. [Эхний build](https://github.com/Munkhjin12/lab15-sqat/actions/runs/50348167179) · [Серверийн бүрэн хариу](results/direct-push-rejected.txt) · [Main салбарын дүрэм](https://github.com/Munkhjin12/lab15-sqat/rules?ref=refs%2Fheads%2Fmain)

| Тохиргоо | Идэвхтэй утга |
| --- | --- |
| Хамрах салбар ба төлөв | `main`, Active |
| Merge хийх нөхцөл | Pull request заавал нээх |
| Шаардлагатай approval | Хамтрагчийн 1 approval |
| Шаардлагатай status check | `build` тэнцсэн байх |
| Салбарын шинэчлэл | PR-ын салбар merge хийхээс өмнө `main`-тай шинэчлэгдсэн байх |
| Force push ба bypass | Force push хориглох, bypass жагсаалт хоосон |

## 2–3. Үржүүлэх, хуваах үйлдэл ба кодын review

[PR #1 — multiply, divide](https://github.com/Munkhjin12/lab15-sqat/pull/1)

[Анхны 10 тест](https://github.com/Munkhjin12/lab15-sqat/actions/runs/50349150582) · [AI review-ийн дараах 11 тест](https://github.com/Munkhjin12/lab15-sqat/actions/runs/50350258563) · [Хамтрагчийн review-ийн дараах 12 тест](https://github.com/Munkhjin12/lab15-sqat/actions/runs/50352183613)

**Юу өөрчилсөн бэ?** `Calculator` класст `multiply` болон `divide` нэмсэн. Хуваагч тэг үед `divide` нь `IllegalArgumentException` шидэж, “0-д хуваах боломжгүй” гэсэн мэдэгдэл өгнө.

**Яагаад?** Бүхэл хуваалт бутархай хэсгийг тэг рүү тасалдаг учраас `divide(-7, 2)` нь `-3` гарах ёстой. Тэгээр хуваахад алдааны төрөл, мэдэгдэл хоёулаа заавартай таарах ёстой.

**Хэрхэн шалгасан бэ?** Эхлээд хоёр эерэг тоо, эсрэг тэмдэгтэй тоонууд болон тэгээр үржүүлэх тохиолдлыг шалгав. Хуваахад үлдэгдэлгүй хуваалт, сөрөг тооны таслалт болон тэг хуваагчийг шалгав. Эхний 10 тест тэнцсэний дараа локал AI review-ийн дагуу нэг тестийг өргөтгөж, сөрөг хуваагчийн нэг тест нэмэхэд нийт 11 тест тэнцсэн. Хамтрагчийн саналын дараа 12 дахь тестийг нэмсэн. [Review-ийн өмнөх лог](results/pr1-before-review.txt) · [AI review-ийн дараах лог](results/pr1-after-ai.txt) · [Хосын review-ийн дараах лог](results/mvn-verify-pr1.txt)

### AI review

| Олдвор | Checklist-ийн чиглэл | Хариу ба засвар |
| --- | --- | --- |
| Эерэг хуваагчийг шалгасан ч `b = -1` орхигджээ. Нөхцөлийг `b <= 0` болговол хуучин тестүүд тэнцэх байв. | Зөв байдал, хязгаарын утга | Хүлээн авч `divideByNegativeOne` тест нэмсэн. `divide(7, -1)` нь `-7` буцаах ёстой. |
| `divideByZeroThrows` зөвхөн exception-ийн төрлийг шалгаж байсан тул шаардсан мэдэгдэл өөрчлөгдвөл илрэхгүй байв. | Тестүүд, алдааны зам | Хүлээн авч `assertThrows`-ийн буцаасан алдааны `getMessage()` утгыг хүлээсэн тексттэй тулгасан. |

Анхны diff-ийн мөрүүд болон зургаан чиглэлийн үнэлгээг [локал AI review](review-ai.md)-д хадгалсан.

### Лувсанжалын review

| Санал | Checklist-ийн чиглэл | Хариу ба засвар |
| --- | --- | --- |
| [Хоёр сөрөг үржигдэхүүний үр дүнг шалгах](https://github.com/Munkhjin12/lab15-sqat/pull/1#discussion_r4980982468) | Зөв байдал, тестүүд | [Хүлээн авч](https://github.com/Munkhjin12/lab15-sqat/pull/1#discussion_r4981086642) `multiplyTwoNegativeNumbers` нэмсэн. `multiply(-3, -4)` нь `12` гарахыг шалгав. |
| [Тэг хуваагчийн мессежийг яг тааруулах](https://github.com/Munkhjin12/lab15-sqat/pull/1#discussion_r4980991123) | Тестүүд, алдааны зам | Хүлээн авсан. AI review-ийн дараа нэмсэн `getMessage()` шалгалт энэ саналыг мөн хангаж байгааг [хариултад тайлбарлав](https://github.com/Munkhjin12/lab15-sqat/pull/1#discussion_r4981004111). |

Лувсанжал болон AI тус бүр хоёр санал өгсөн. Алдааны мэдэгдлийг шалгах саналыг хоёулаа гаргасан. Лувсанжал хоёр сөрөг тоог үржүүлэхийг, AI сөрөг тоонд хуваахыг нэмж шалгах санал гаргасан. AI-ийн хоёр санал хоёулаа тестэд орхигдсон нөхцөлийг илрүүлсэн тул худал дохио 0/2 буюу 0% байв. Энэ дүн лекцэд дурдсан 25%-иас бага ч хоёр саналаас нийтлэг дүгнэлт хийхэд эрт байна.

## 4. Хувь бодох үйлдэл ба гурван хаалга

[PR #2 — percentOf](https://github.com/Munkhjin12/lab15-sqat/pull/2) · [Checkstyle унасан build](https://github.com/Munkhjin12/lab15-sqat/actions/runs/50353173582) · [JaCoCo унасан build](https://github.com/Munkhjin12/lab15-sqat/actions/runs/50354074635) · [Сүүлийн шалгалтууд](https://github.com/Munkhjin12/lab15-sqat/pull/2/checks)

PR #1-ийн 12 тесттэй хувилбараас `feature/percent` салбарыг гаргав. Хэв маяг болон хамралтын аль алинд зөрчилтэй эхний хувилбарт GitHub merge хийхийг хориглосон.

`percentOf(a, b)` нь `a` тоог `b`-ийн хувиар илэрхийлнэ. Даалгаврын жишээний дагуу суурь тэг бол `0.0` буцаана.

| Локал хувилбар | Checkstyle | Surefire | JaCoCo | Maven лог |
| --- | --- | --- | --- | --- |
| Эх төсөл | 0 зөрчил | 4 тэнцсэн | Тэнцсэн | [Starter](results/mvn-verify-start.txt) |
| Үржүүлэх ба хуваах, review-ийн дараа | 0 зөрчил | 12 тэнцсэн | Тэнцсэн | [Үйлдлүүд ба тест](results/mvn-verify-pr1.txt) |
| 1. Зааврын `Percent_Of` | 6 зөрчил | Ажиллаагүй | Ажиллаагүй | [Checkstyle улаан](results/pr2-1-checkstyle.txt) |
| 2. Хэв маягийг зассан, шинэ тестгүй | 0 зөрчил | 12 тэнцсэн | 70%, босго 80% | [Хамралт улаан](results/pr2-2-coverage.txt) |
| 3. Хувь бодох 3 тест нэмсэн | 0 зөрчил | 15 тэнцсэн | 100% (10/10 мөр) | [Бүх хаалга ногоон](results/pr2-3-green.txt) · [JaCoCo CSV](results/jacoco-final.csv) |

Эхний логт `You have 6 Checkstyle violations.` гэж бүртгэгдсэн. `Percent_Of` нэрэнд нэг, хаалтгүй `if`-д нэг, `*` болон `/` операторын хоёр талын зайд дөрвөн зөрчил ногдсон. Checkstyle нь Maven-ийн `validate` шатанд build-ийг зогсоосон. Иймээс JaCoCo-ийн агент эхлэх `initialize`, Surefire ажиллах `test`, хамралтын босгыг шалгах `verify` шатанд хүрээгүй бөгөөд эхний логт JaCoCo-ийн мөр алга.

Хоёр дахь хувилбарт хэв маяг зөв болсон ч шинэ методын гурван мөрийг дуудаагүй тул JaCoCo дараах үр дүнг өгсөн.

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
```

Гурав дахь хувилбарт `percentOf(1, 8) == 12.5`, тэг суурийн үр дүн `0.0`, хоёр оролт хоёулаа `Integer.MAX_VALUE` үед `100.0` гарахыг шалгав.

**Surefire-ийн тусдаа туршилт.** Тусдаа локал хуулбарт `100.0`-г `100` болгож бүхэл тоон арифметик ашиглахад хэв маягийн шалгалт тэнцсэн ч хоёр тест унав. Эхний тохиолдолд `12.5`-ын оронд `12.0`, их тоон дээр завсрын үржвэр хальснаар `100.0`-ын оронд `0.0` гарсан. [Surefire-ийн лог](results/surefire-red.txt)

## Дүгнэлт

Эхний 10 тест бүгд тэнцсэн ч сөрөг хуваагчийг зөвшөөрөх шаардлагыг нэг ч тест баталгаажуулаагүй байв. AI review-ээр энэ орхигдлыг илрүүлж, тэгтэй залгаа утга болох −1-ийг шалгасан. Лувсанжал хоёр сөрөг тооны үржвэр эерэг гарах тохиолдлыг нэмж шалгах санал өгсөн. Алдааны мэдэгдлийн текстийг мөн шалгадаг болгосноор exception-ийн төрөл зөв байсан ч хэрэглэгчид буруу мэдээлэл өгөх өөрчлөлтийг илрүүлнэ. Checkstyle нэг ажиллалтаар нэр, хаалт, операторын зайтай холбоотой зургаан зөрчлийг яг мөрөөр нь заав. Тэдгээрийг зассаны дараа JaCoCo шинэ методын гурван мөр ажиллаагүйг 70%-ийн хамралтаар харуулсан. Лекц 15-д дурдсан жижиг PR-ийн зарчмаар хэв маяг, тестийн засварыг тус тусад нь оруулахад аль нь ямар хаалгад нөлөөлснийг нэг build-ийн дотор харах боломжтой байв. Курсын төслүүддээ өөрчлөлт бүрийг тесттэй нь оруулж, review хийхдээ ямар оролт дутуу байгааг давхар шалгана.
