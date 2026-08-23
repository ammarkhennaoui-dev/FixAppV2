# FIXAPP V2 — EXECUTION ROADMAP

## الهدف النهائي

بناء نسخة Android Prototype نظيفة من FixApp، ثم الوصول إلى:

STEP 12 — Re-measurement
→ STEP 13 — Verification
→ APK Build
→ Real Device Test

مع الحفاظ على منهج BARH كما هو.

---

## PHASE 1 — CLEAN ANDROID PROJECT

**Objective**: إنشاء مشروع Android جديد ونظيف.

**Required**:
* Android project.
* Gradle configuration.
* MainActivity.
* Test structure.
* Manifest.

**Verification**: المشروع يبني بنجاح.

**Stop condition**: لا ننتقل للمرحلة التالية قبل نجاح Build.

---

## PHASE 2 — SENSOR LAYER

**Objective**: إضافة قراءة المستشعر الحقيقي.

**Architecture**: Sensor → IFL

**Required data**:
* timestamp
* x
* y
* z
* magnitude

**Rule**: استخدام بيانات المستشعر الحقيقي فقط. No simulation.

**Verification**: التطبيق يستطيع استقبال وعرض/تسجيل قياسات حقيقية.

---

## PHASE 3 — IFL

**Objective**: ربط بيانات Sensor بطبقة IFL.

**Architecture**: Sensor → IFL → LBS

**Rule**: لا تغيير في منهج IFL المعتمد.

**Verification**: البيانات تمر إلى LBS بشكل صحيح.

---

## PHASE 4 — LBS

**Objective**: إدخال البيانات في LBS.

**Architecture**: IFL → LBS → UAD

**Rule**: لا تغيير أو اختراع لوظائف LBS.

**Verification**: البيانات المطلوبة تصل إلى UAD.

---

## PHASE 5 — UAD

**Objective**: تمرير القياسات إلى DME.

**Architecture**: LBS → UAD → DME

**Verification**: القياسات صالحة للمعالجة التالية.

---

## PHASE 6 — DME

**Objective**: حساب الانحراف وفق القاعدة المعتمدة.

**في سياق FixApp الحالي**:
* R1 Center = 0.017372303031434187
* Δ = |Median Magnitude − R1 Center|

**Reference Bounds**:
* Lower Bound = 0.0053126654518653475
* Upper Bound = 0.2763831881245106

**Rule**: لا تغيير في R1. لا اختراع معادلة جديدة.

**Verification**: DME ينتج Δ الصحيح.

---

## PHASE 7 — BARH ENGINE

**Objective**: ربط DME بـ BARH Engine.

**Architecture**: DME → BARH Engine

**Rule**: لا تعديل BARH Core.

**Verification**: BARH Engine ينتج القرار وفق المنهج المعتمد.

---

## PHASE 8 — CONTROL LAYER

**Objective**: ربط القرار بطبقة التحكم.

**Architecture**: BARH Engine → Control Layer

**Required states**:
* READY
* CORRECTION REQUIRED
* INCONCLUSIVE

**Rule**: لا إضافة حالات جديدة دون اعتماد.

---

## PHASE 9 — INTERVENTION CONTROLLER

**Objective**: تنفيذ التدخل الفيزيائي.

**Architecture**: Control Layer → Intervention Controller

**Physical intervention**:
* Vibrator = 150 ms
* Amplitude = 64/255

**Rule**: Automatic trigger = NO في هذه المرحلة إلا إذا كانت القاعدة المعتمدة تسمح بذلك.

**Verification**: اختبار: VIBRATOR_ON ثم: VIBRATOR_OFF

**Stop condition**: لا ننتقل إلى Re-measurement قبل التأكد من أن التدخل الفيزيائي يعمل.

---

## PHASE 10 — STEP 12: RE-MEASUREMENT

**Objective**: إثبات إمكانية القياس قبل وبعد التدخل.

**التسلسل**:
* BASELINE
* DISTURBANCE
* INTERVENTION
* POST-INTERVENTION

**Required recorded fields**:
* timestamp
* x, y, z
* magnitude
* R1
* delta
* phase
* vibrator_state

**Required phases**: BASELINE, DISTURBANCE, POST-INTERVENTION

**Rule**: لا تغيير في R1. لا تغيير في BARH Core. لا تغيير في LBS.

**Verification**: يجب أن نستطيع فصل القياسات حسب المرحلة.

---

## PHASE 11 — STEP 13: VERIFICATION

**Verification rule**: يجب تحقق الشرطين:
* Δpost < Δdisturbance
* Post-Intervention Median Magnitude داخل Reference Bounds

**Reference Bounds**:
* Lower Bound = 0.0053126654518653475
* Upper Bound = 0.2763831881245106

**النتائج المسموحة**:
* VERIFIED / READY (إذا تحققت شروط Verification)
* NOT READY (إذا لم تتحقق الشروط)
* INCONCLUSIVE (إذا لم تكن البيانات كافية)

**Rule**: لا اختراع شروط إضافية.

---

## PHASE 12 — DATA / EVIDENCE

**Objective**: حفظ نتائج الاختبار بشكل واضح.

**يجب أن نستطيع معرفة**:
* Baseline
* Disturbance
* Intervention
* Post-Intervention
* Δdisturbance
* Δpost
* Verification result

**Rule**: لا نسمي النتيجة Validated خارج نطاق الاختبار.

---

## PHASE 13 — FINAL BUILD

**Objective**: بعد نجاح STEP 12 و STEP 13 فقط:

* Build APK

**Verification**:
* Build successful
* APK generated
* No build errors

---

## PHASE 14 — REAL DEVICE TEST

**Objective**: تثبيت APK على جهاز Android حقيقي.

**Test**: Sensor → BARH processing → Decision → Intervention → Re-measurement → Verification

**Rule**: لا Simulation.

---

## PHASE 15 — FINAL STATUS

**النتيجة النهائية يجب أن تكون واحدة من**:
* VERIFIED / READY
* NOT READY
* INCONCLUSIVE

مع الاحتفاظ بالبيانات التي أدت إلى القرار.

---

## NON-NEGOTIABLE RULES

1. ✋ لا تعديل BARH Core
2. ✋ لا تعديل LBS
3. ✋ لا تغيير R1
4. ✋ لا تغيير Bounds
5. ✋ لا اختراع معادلات
6. ✋ لا Simulation
7. ✋ لا إعادة Vibration PoC السابق
8. ✋ لا إعلان Closed Loop قبل STEP 12 + STEP 13
9. ✋ لا Build نهائي قبل نجاح Verification
10. ✋ لا إضافة وظائف غير معتمدة
11. ✋ لا القفز بين المراحل
12. ✋ بعد كل Phase: Build/Test/Verification ثم التوقف وانتظار المرحلة التالية

---

**CURRENT POSITION**: PHASE 1 — CLEAN ANDROID PROJECT ✅
