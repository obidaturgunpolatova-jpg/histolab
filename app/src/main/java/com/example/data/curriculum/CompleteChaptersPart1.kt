package com.example.data.curriculum

import com.example.model.ComparisonRow
import com.example.model.ComparisonTable
import com.example.model.CompleteChapterMaterial
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.QuickCheckQuestion
import com.example.model.StudySection

object CompleteChaptersPart1 {
    private val standardRefs = listOf(
        "Mescher AL. Junqueira's Basic Histology: Text and Atlas (16th ed.). McGraw-Hill.",
        "Pawlina W, Ross MH. Histology: A Text and Atlas (8th ed.). Wolters Kluwer.",
        "O'Dowd G, Bell S, Wright S. Wheater's Functional Histology (7th ed.). Elsevier."
    )

    val chapters: Map<HistologyCategory, CompleteChapterMaterial> = mapOf(
        HistologyCategory.GENERAL_HISTOLOGY to CompleteChapterMaterial(
            version = "2.0.0",
            readMinutes = 14,
            embryology = LocalizedText(
                "Histological technique applies physical-chemical preservation to all three germ layers (ectoderm, mesoderm, endoderm) and their adult derivatives so microscopic architecture remains diagnostic.",
                "Gistologik texnikalar uchala embrional varaq (ektoderma, mezoderma, endoderma) hosilalarini tabiiy mikroskopik tuzilishda saqlashga qaratilgan.",
                "Гистологические методы позволяют сохранять и изучать производные всех трёх зародышевых листков (эктодермы, мезодермы, энтодермы)."
            ),
            sections = listOf(
                StudySection(
                    id = "gh_workflow",
                    heading = LocalizedText("Tissue Preparation Pipeline", "Toʻqimani tayyorlash bosqichlari", "Этапы приготовления препарата"),
                    body = LocalizedText(
                        "Standard paraffin processing moves a fresh biopsy through six strictly ordered stages: (1) Fixation in 10% neutral buffered formalin (8–24 h) to halt autolysis and bacterial decay by cross-linking lysine amino groups; (2) Dehydration through graded ethanol (70%→95%→100%) to remove tissue water; (3) Clearing in xylene, which is miscible with both alcohol and paraffin and turns tissues translucent; (4) Infiltration & Embedding in molten paraffin (56–60 °C) to create a solid cutting block; (5) Sectioning at 4–6 µm on a rotary microtome and floating ribbons on a warm water bath; (6) Mounting on charged glass slides, deparaffinizing, rehydrating, staining, and coverslipping.",
                        "Parafin usuli olti qatʼiy bosqichdan iborat: (1) 10% neytral buferlangan formalinda fiksatsiya — autolizni toʻxtatish; (2) 70%–100% etanolda degidratatsiya; (3) ksilolda yoritish (tiniqlashtirish); (4) 56–60 °C parafinda quyish va blok hosil qilish; (5) mikrotomda 4–6 mkm kesish va iliq suvda yoyish; (6) oynaga oʻtkazish, boʻyash va qoplama oyna yopish.",
                        "Стандартная парафиновая проводка включает 6 этапов: (1) фиксация в 10% забуференном формалине против аутолиза; (2) обезвоживание в спиртах возрастающей концентрации (70%→100%); (3) просветление в ксилоле; (4) пропитка и заливка в парафин (56–60 °C); (5) микротомия толщиной 4–6 мкм; (6) перенос на стекло, окрашивание и заключение под покровное стекло."
                    ),
                    bullets = listOf(
                        LocalizedText("Cryostat frozen sections omit dehydration/embedding, preserving lipids for rapid intraoperative pathology (~15 min).", "Muzlatilgan kesmalar lipidlarni saqlaydi va operatsiya ichi diagnostikasida (~15 daqiqa) qoʻllaniladi.", "Криостатные срезы сохраняют липиды и используются для срочной интраоперационной диагностики (~15 мин)."),
                        LocalizedText("TEM requires glutaraldehyde + osmium tetroxide fixation and ultrathin (~70 nm) epoxy sections.", "TEM uchun glutaraldegid + osmiy tetroksid va ~70 nm epoksid kesmalar kerak.", "ТЭМ требует фиксации глутаральдегидом и осмием и ультратонких срезов (~70 нм).")
                    )
                ),
                StudySection(
                    id = "gh_stains",
                    heading = LocalizedText("H&E, Special Stains & Immunohistochemistry", "G&E, maxsus boʻyoqlar va IGX", "Г&Э, специальные окраски и ИГХ"),
                    body = LocalizedText(
                        "Routine H&E pairs hematoxylin (cationic/basic dye binding polyanionic DNA, RNA, and sulfated GAGs → purple/blue basophilia) with eosin (anionic/acidic dye binding cationic cytoplasmic proteins, mitochondria, and collagen → pink/red eosinophilia). Special stains selectively distinguish ECM components: Periodic Acid–Schiff (PAS) stains glycogen, mucins, and basement membranes magenta; Masson's trichrome differentiates collagen (blue/green) from muscle/cytoplasm (red); Verhoeff/Weigert reveals black elastic fibers; silver impregnation maps reticular type III collagen and neurofibrils. Immunohistochemistry (IHC) harnesses monoclonal antibodies coupled to chromogens (e.g., DAB brown) to pinpoint tumor lineage markers such as cytokeratins (epithelial), CD45 (lymphoid), vimentin (mesenchymal), or S-100 (neural/melanocytic).",
                        "G&E usulida gematoksilin kislotali DNK/RNK ni binafshaga (bazofiliya), eozin esa oqsillar va kollagenni pushti-qizilga (eozinofiliya) boʻyaydi. Maxsus boʻyoqlar: PAS (glikogen, mutsin, bazal membrana — qirmizi), Masson trixrom (kollagen koʻk/yashil, muskul qizil), Verhoeff (elastik tolalar qora), kumushlash (retikulyar tolalar). Immunogistoximiya (IGX) sitokeratin, CD45, vimentin, S-100 kabi markerlarni antitanacha bilan aniqlaydi.",
                        "Г&Э сочетает гематоксилин (красит ДНК/рРНК в фиолетовый — базофилия) и эозин (красит белки и коллаген в розовый — эозинофилия). Специальные окраски: ШИК (PAS) выявляет гликоген, муцины и базальные мембраны (малиновый); трихром по Массону разделяет коллаген (синий/зелёный) и мышцы (красный); Верхофф — эластические волокна (чёрный); импрегнация серебром — ретикулярные волокна. ИГХ использует антитела (цитокератин, CD45, виментин, S-100) для точной верификации происхождения клеток."
                    )
                ),
                StudySection(
                    id = "gh_microscopy",
                    heading = LocalizedText("Microscopy Principles & Artifacts", "Mikroskopiya tamoyillari va artefaktlar", "Принципы микроскопии и артефакты"),
                    body = LocalizedText(
                        "Total magnification multiplies ocular (10×) by objective (4×, 10×, 20×, 40×, 100× oil) power, yet true resolving power depends on wavelength (λ) and numerical aperture (NA) via d = 0.61λ / NA. Oil immersion (n ≈ 1.51) eliminates air refraction losses to reach ~0.2 µm resolution. Remember: digital zooming on a stored bitmap never increases optical NA resolution. Common processing artifacts include shrinkage clefts around glands, chatter lines from dull blades, hyper-stained tissue folds, and refractive air bubbles under coverslips.",
                        "Umumiy kattalashtirish okulyar (10×) × obyektivga teng, ammo haqiqiy ajratish kuchi d = 0.61λ / NA formulasiga bogʻliq. Moy immersiyasi ~0.2 mkm ajratish beradi. Raqamli zoom optik ajratishni oshirmaydi! Artefaktlarga qisqarish yoriqlari, pichoq tebranish chiziqlari, toʻqima burmalari va havo pufaklari kiradi.",
                        "Общее увеличение равно окуляр (10×) × объектив, а реальное разрешение определяется формулой d = 0.61λ / NA. Масляная иммерсия даёт ~0.2 мкм. Цифровой зум не повышает оптическое разрешение! Артефакты: усадочные щели, вибрационные полосы ножа, складки и пузырьки воздуха."
                    )
                )
            ),
            comparisonTable = ComparisonTable(
                title = LocalizedText("Light vs Electron Microscopy", "Yorugʻlik va elektron mikroskopiya", "Световая и электронная микроскопия"),
                headers = listOf(LocalizedText("Feature", "Belgi", "Признак"), LocalizedText("Light (LM)", "Yorugʻlik", "Световая"), LocalizedText("TEM / SEM", "TEM / SEM", "ТЭМ / СЭМ")),
                rows = listOf(
                    ComparisonRow(LocalizedText("Radiation source", "Nurlanish", "Источник"), LocalizedText("Visible light", "Koʻrinadigan yorugʻlik", "Видимый свет"), LocalizedText("Electron beam", "Elektron nuri", "Пучок электронов")),
                    ComparisonRow(LocalizedText("Resolution limit", "Ajratish chegarasi", "Разрешение"), LocalizedText("~0.2 µm", "~0.2 mkm", "~0.2 мкм"), LocalizedText("~0.2 nm (TEM)", "~0.2 nm (TEM)", "~0.2 нм (ТЭМ)")),
                    ComparisonRow(LocalizedText("Section thickness", "Kesma qalinligi", "Толщина среза"), LocalizedText("4–6 µm", "4–6 mkm", "4–6 мкм"), LocalizedText("60–80 nm (TEM)", "60–80 nm (TEM)", "60–80 нм (ТЭМ)"))
                )
            ),
            clinicalCorrelations = listOf(
                LocalizedText("Frozen-section margins guide cancer surgeons before closing the wound.", "Muzlatilgan kesmalar jarrohlarga oʻsma chegarasini tekshirishda yordam beradi.", "Срочные срезы позволяют хирургам оценить чистоту краёв резекции."),
                LocalizedText("IHC panels (ER/PR/HER2) directly determine breast-cancer therapy.", "IGX panellari (ER/PR/HER2) koʻkrak bezi saratoni davosini belgilaydi.", "Панели ИГХ (ER/PR/HER2) определяют терапию рака молочной железы.")
            ),
            pathologyNotes = listOf(
                LocalizedText("Delayed formalin fixation produces autolytic nuclear fading (karyolysis) mimicking necrosis.", "Kechiktirilgan fiksatsiya nekrozga oʻxshash karioliz keltirib chiqaradi.", "Задержка фиксации вызывает аутолитический кариолизис, имитирующий некроз.")
            ),
            labObservations = listOf(
                LocalizedText("Scan SL-09 at 4×/10× to contrast crisp parenchyma against air bubble, fold, and shrinkage cleft.", "SL-09 preparatida sifatli parenximani havo pufagi, burma va yoriq bilan solishtiring.", "Сравните на SL-09 нормальную паренхиму с пузырьком воздуха, складкой и щелью.")
            ),
            examQuestions = listOf(
                QuickCheckQuestion(
                    LocalizedText("Which special stain specifically highlights basement membranes and glycogen magenta?", "Qaysi maxsus boʻyoq bazal membrana va glikogenni qirmizi boʻyaydi?", "Какая окраска выявляет базальные мембраны и гликоген малиновым цветом?"),
                    listOf(LocalizedText("PAS", "PAS", "ШИК (PAS)"), LocalizedText("Verhoeff", "Verhoeff", "Верхофф"), LocalizedText("Prussian blue", "Prussiya koʻki", "Берлинская лазурь"), LocalizedText("Sudan IV", "Sudan IV", "Судан IV")),
                    0,
                    LocalizedText("Periodic Acid–Schiff oxidizes vicinal diols in carbohydrates to magenta aldehydes.", "PAS uglevodlarni oksidlab qirmizi rang hosil qiladi.", "ШИК-реакция окисляет углеводы до альдегидов, окрашивая их в малиновый цвет.")
                )
            ),
            references = standardRefs
        ),
        HistologyCategory.EPITHELIAL to CompleteChapterMaterial(
            version = "2.0.0",
            readMinutes = 16,
            embryology = LocalizedText(
                "Epithelia arise from all three germ layers: ectoderm (epidermis, cornea, oral/anal mucosa), endoderm (GI/respiratory lining, liver, pancreas), and mesoderm (endothelium, mesothelium, kidney tubules, gonads).",
                "Epiteliy uchala embrional varaqdan hosil boʻladi: ektoderma (epidermis), endoderma (hazm/nafas shilliq qavati), mezoderma (endoteliy, mezoteliy, buyrak naychalari).",
                "Эпителий развивается из всех трёх листков: эктодермы (эпидермис, роговица), энтодермы (ЖКТ, лёгкие) и мезодермы (эндотелий, мезотелий, канальцы почек)."
            ),
            sections = listOf(
                StudySection(
                    id = "ep_types",
                    heading = LocalizedText("Classification & Locations", "Tasnif va joylashuvi", "Классификация и локализация"),
                    body = LocalizedText(
                        "Simple squamous lines vessels (endothelium), serous cavities (mesothelium), alveoli, and Bowman's capsule for rapid diffusion. Simple cuboidal lines thyroid follicles and renal collecting tubules. Simple columnar lines stomach, intestine, and gallbladder. Pseudostratified ciliated columnar lines trachea and bronchi (all cells touch the basal lamina). Stratified squamous protects against friction (keratinized skin vs non-keratinized esophagus/vagina). Transitional epithelium (urothelium) features dome-shaped umbrella cells with rigid uroplakin plaques shielding urinary mucosa from hypertonic urine.",
                        "Bir qavatli yassi — tomirlar (endoteliy), alveolalar; kubsimon — buyrak naychalari, qalqonsimon bez; ustunsimon — oshqozon, ichak; koʻp qatorli kiprikli — traxeya va bronxlar; koʻp qavatli yassi — teri (muguzlanuvchi), qiziloʻngach (muguzlanmaydigan); oʻtuvchi (uroteliy) — siydik yoʻllari va pufak (soyabonsimon hujayralar).",
                        "Однослойный плоский — сосуды (эндотелий), альвеолы; кубический — канальцы почек, щитовидная железа; цилиндрический — желудок, кишка; псевдомногослойный реснитчатый — трахея и бронхи; многослойный плоский — кожа, пищевод; переходный (уротелий) — мочевыводящие пути с зонтичными клетками."
                    )
                ),
                StudySection(
                    id = "ep_junctions",
                    heading = LocalizedText("Intercellular Junctions & Glands", "Hujayra birikmalari va bezlar", "Межклеточные контакты и железы"),
                    body = LocalizedText(
                        "The junctional complex runs apically to basally: zonula occludens (tight junctions using claudins/occludin), zonula adherens (E-cadherin linked to actin belt), macula adherens (desmosomes linking cytokeratin intermediate filaments), and gap junctions (connexons enabling metabolic coupling). Hemidesmosomes anchor basal cells via integrins to laminin in the basement membrane. Exocrine glands secrete merocrine (exocytosis, sweat/salivary), apocrine (pinched apex, mammary lipid), or holocrine (whole cell lysis, sebaceous).",
                        "Birikma kompleksi: zich (klaudin), tutashtiruvchi (E-kaderin/aktin), desmosoma (keratin), tirqishli (konnekson) va yarimdesmosoma (integrin). Ekzokrin bezlar merokrin (ekzotsitoz), apokrin (sut bezi) va holokrin (yogʻ bezi) usulida ajratadi.",
                        "Комплекс контактов: плотные (клаудины), адгезивные (E-кадгерин), десмосомы (кератиновые филаменты), щелевые (коннексоны) и полудесмосомы (интегрины). Экзокринные железы: мерокриновые, апокриновые и голокриновые."
                    )
                )
            ),
            comparisonTable = ComparisonTable(
                title = LocalizedText("Apical Specializations", "Apikal tuzilmalar", "Апикальные специализации"),
                headers = listOf(LocalizedText("Feature", "Belgi", "Признак"), LocalizedText("Microvilli", "Mikrovorsinka", "Микроворсинки"), LocalizedText("Cilia / Stereocilia", "Kiprik / Stereotsiliya", "Реснички / Стереоцилии")),
                rows = listOf(
                    ComparisonRow(LocalizedText("Core cytoskeleton", "Sitoskelet", "Цитоскелет"), LocalizedText("Actin filaments", "Aktin", "Актин"), LocalizedText("9+2 microtubules / Actin", "9+2 mikronaycha / Aktin", "9+2 микротрубочки / Актин")),
                    ComparisonRow(LocalizedText("Motility", "Harakatchanlik", "Подвижность"), LocalizedText("Non-motile", "Harakatsiz", "Неподвижные"), LocalizedText("Motile (dynein) / Non-motile", "Harakatli / Harakatsiz", "Подвижные / Неподвижные"))
                )
            ),
            clinicalCorrelations = listOf(
                LocalizedText("Metaplasia: smoker's bronchial pseudostratified epithelium converts to stratified squamous; reflux transforms esophagus to goblet-rich columnar (Barrett's).", "Metaplaziya: chekuvchilarda bronx epiteliysi yassiga, refluksda qiziloʻngach ustunsimonga oʻtadi.", "Метаплазия: у курильщиков эпителий бронхов меняется на плоский; при рефлюксе — пищевод Барретта."),
                LocalizedText("Bullous pemphigoid destroys hemidesmosomes (subepidermal split), whereas pemphigus vulgaris destroys desmosomes.", "Pemfigoid yarimdesmosomani, pemfigus vulgaris desmosomani zararlaydi.", "Пемфигоид поражает полудесмосомы, вульгарная пузырчатка — десмосомы.")
            ),
            pathologyNotes = listOf(
                LocalizedText("Loss of basement membrane integrity distinguishes invasive carcinoma from carcinoma in situ.", "Bazal membrananing yorilishi invaziv karsinomani ajratadi.", "Прорыв базальной мембраны отличает инвазивную карциному от carcinoma in situ.")
            ),
            labObservations = listOf(
                LocalizedText("Inspect SL-01 microvilli brush border and goblet cells at 40× objective.", "SL-01 da 40× obyektivda choʻtkasimon hoshiya va qadahsimon hujayralarni koʻring.", "Осмотрите на SL-01 при 40× щёточную каёмку и бокаловидные клетки.")
            ),
            examQuestions = listOf(
                QuickCheckQuestion(
                    LocalizedText("Which syndrome is caused by defective ciliary dynein arms?", "Qaysi sindrom kiprik dinein nuqsonidan kelib chiqadi?", "Какой синдром вызван дефектом динеиновых ручек ресничек?"),
                    listOf(LocalizedText("Kartagener syndrome", "Kartagener sindromi", "Синдром Картагенера"), LocalizedText("Marfan syndrome", "Marfan sindromi", "Синдром Марфана"), LocalizedText("Scurvy", "Singa", "Цинга"), LocalizedText("Celiac disease", "Seliakiya", "Целиакия")),
                    0,
                    LocalizedText("Primary ciliary dyskinesia causes chronic sinusitis, bronchiectasis, and situs inversus.", "Dinein nuqsoni surunkali sinusit, bronxoektaz va situs inversus beradi.", "Первичная цилиарная дискинезия ведёт к синуситам, бронхоэктазам и situs inversus.")
                )
            ),
            references = standardRefs
        ),
        HistologyCategory.CONNECTIVE to CompleteChapterMaterial(
            version = "2.0.0", readMinutes = 14,
            embryology = LocalizedText("Connective tissues derive chiefly from embryonic mesoderm (mesenchyme), except facial/cranial connective elements arising from neural crest ectomesenchyme.", "Biriktiruvchi toʻqima asosan mezodermadan (mezenxima), bosh-yuz sohasida esa nerv tarogʻidan kelib chiqadi.", "Соединительная ткань происходит преимущественно из мезодермы (мезенхимы), в области головы — из нервного гребня."),
            sections = listOf(
                StudySection("ct_subtypes", LocalizedText("Connective Tissue Proper & Adipose", "Asosiy turlari va yogʻ toʻqimasi", "Собственно соединительная и жировая ткань"), LocalizedText("Loose areolar fills lamina propria and subepithelial beds permitting leukocyte trafficking. Dense regular packs parallel type I collagen bundles in tendons and ligaments for uniaxial tension. Dense irregular interweaves collagen in dermis and organ capsules resisting multidirectional forces. Reticular tissue builds type III collagen scaffolds for lymphoid organs. White adipose stores energy (single lipid droplet, flattened peripheral nucleus, leptin); brown adipose dissipates heat via UCP-1 (thermogenin) uncoupling in mitochondria.", "Gʻovak toʻqima epiteliy ostida immun hujayralar harakatini taʼminlaydi. Zich tartibli — pay/bogʻlamlar. Zich tartibsiz — derma va kapsulalar. Retikulyar — limfoid karkas. Oq yogʻ energiya saqlaydi, qoʻngʻir yogʻ UCP-1 orqali issiqlik chiqaradi.", "Рыхлая ткань обеспечивает транспорт лейкоцитов. Плотная оформленная образует сухожилия; неоформленная — дерму и капсулы; ретикулярная — каркас лимфоидных органов. Белый жир запасает энергию, бурый вырабатывает тепло через UCP-1.")),
                StudySection("ct_cells_ecm", LocalizedText("Resident/Wandering Cells & ECM", "Hujayralar va hujayralararo matritsa", "Клетки и внеклеточный матрикс"), LocalizedText("Fibroblasts secrete procollagen, elastin, fibronectin, and GAGs. Macrophages derive from monocytes and execute phagocytosis and antigen presentation. Mast cells release preformed histamine/heparin upon IgE cross-linking. Plasma cells show eccentric 'clock-face' chromatin and prominent Golgi hof producing immunoglobulins.", "Fibroblastlar prokollagen, elastin va GAG ishlaydi. Makrofaglar monotsitdan hosil boʻladi. Semiz hujayralar IgE taʼsirida gistamin chiqaradi. Plazmatik hujayralarda 'soat yuzi' xromatin va antitana sintezi mavjud.", "Фибробласты синтезируют проколлаген, эластин и ГАГ. Макрофаги фагоцитируют и презентируют антиген. Тучные клетки выделяют гистамин. Плазматические клетки имеют эксцентричное ядро «циферблат» и секретируют антитела."))
            ),
            comparisonTable = ComparisonTable(
                LocalizedText("Major Collagen Types", "Asosiy kollagen turlari", "Основные типы коллагена"),
                listOf(LocalizedText("Type", "Tur", "Тип"), LocalizedText("Distribution", "Joylashuvi", "Локализация"), LocalizedText("Role", "Vazifasi", "Роль")),
                listOf(
                    ComparisonRow(LocalizedText("Type I", "I tur", "Тип I"), LocalizedText("Bone, skin, tendon", "Suyak, teri, pay", "Кость, кожа, сухожилия"), LocalizedText("High tensile strength", "Yuqori mustahkamlik", "Прочность на разрыв")),
                    ComparisonRow(LocalizedText("Type II", "II tur", "Тип II"), LocalizedText("Hyaline/elastic cartilage", "Gialin/elastik togʻay", "Гиалиновый хрящ"), LocalizedText("Compression resistance", "Siqilishga chidamlilik", "Сопротивление сжатию")),
                    ComparisonRow(LocalizedText("Type III", "III tur", "Тип III"), LocalizedText("Reticular stroma, vessels", "Retikulyar stroma", "Ретикулярная строма"), LocalizedText("Delicate organ scaffold", "Nozik karkas", "Тонкий каркас")),
                    ComparisonRow(LocalizedText("Type IV", "IV tur", "Тип IV"), LocalizedText("Basement membrane", "Bazal membrana", "Базальная мембрана"), LocalizedText("Sheet-forming filter", "Filtr qatlami", "Сеть фильтрации"))
                )
            ),
            clinicalCorrelations = listOf(LocalizedText("Ehlers–Danlos syndromes disrupt collagen synthesis/cross-linking → hypermobile joints and fragile skin.", "Ehlers–Danlos sindromida kollagen buzilib, boʻgʻimlar oʻta harakatchan boʻladi.", "Синдром Элерса–Данло нарушает синтез коллагена, вызывая гипермобильность суставов.")),
            pathologyNotes = listOf(LocalizedText("Chronic inflammation replaces parenchyma with fibroblast-driven collagen fibrosis (scarring).", "Surunkali yalligʻlanish parenximani fibroz chandiq bilan almashtiradi.", "Хроническое воспаление ведёт к коллагеновому фиброзу и рубцеванию.")),
            labObservations = listOf(LocalizedText("Locate wavy collagen bundles, spindle fibroblasts, and granular mast cell on SL-02.", "SL-02 da kollagen, fibroblast va semiz hujayrani toping.", "Найдите на SL-02 пучки коллагена, фибробласты и тучную клетку.")),
            examQuestions = listOf(QuickCheckQuestion(LocalizedText("Which cell features an eccentric 'clock-face' nucleus and pale Golgi hof?", "Qaysi hujayrada 'soat yuzi' yadro va och Goldji zonasi bor?", "Какая клетка имеет ядро «циферблат» и светлый дворик Гольджи?"), listOf(LocalizedText("Plasma cell", "Plazmatik hujayra", "Плазматическая клетка"), LocalizedText("Fibroblast", "Fibroblast", "Фибробласт"), LocalizedText("Mast cell", "Semiz hujayra", "Тучная клетка"), LocalizedText("Adipocyte", "Adipotsit", "Адипоцит")), 0, LocalizedText("Activated B cells differentiate into antibody-secreting plasma cells.", "Faollashgan B-hujayralar plazmatik hujayraga aylanadi.", "Плазматические клетки дифференцируются из B-лимфоцитов для синтеза антител."))),
            references = standardRefs
        ),
        HistologyCategory.CARTILAGE_BONE to CompleteChapterMaterial(
            version = "2.0.0", readMinutes = 15,
            embryology = LocalizedText("Most appendicular and axial long bones form via endochondral ossification from a hyaline cartilage template; flat cranial bones and clavicles form by intramembranous ossification directly inside mesenchyme.", "Uzun suyaklar endoxondral (togʻay modelidan), yassi bosh suyaklari esa toʻgʻridan-toʻgʻri mezenximadan (intramembranoz) shakllanadi.", "Длинные кости формируются энхондрально на хрящевой модели; плоские кости черепа — десмально из мезенхимы."),
            sections = listOf(
                StudySection("cb_cartilage", LocalizedText("Cartilage Subtypes & Growth", "Togʻay turlari va oʻsishi", "Виды хряща и рост"), LocalizedText("Hyaline cartilage contains smooth glassy type II collagen/aggrecan matrix (trachea, articular surfaces, costal cartilage). Elastic cartilage adds branching dark elastic fibers (pinna, epiglottis). Fibrocartilage lacks perichondrium and blends type I + II collagen bundles (intervertebral discs, pubic symphysis, menisci).", "Gialin togʻay — shishasimon II tur kollagen (traxeya, boʻgʻim). Elastik — elastik tolali (quloq suprasi, epiglottis). Tolali — perixondriysiz, I+II kollagen (disklar, menisk).", "Гиалиновый хрящ — стекловидный матрикс (трахея, суставы). Эластический содержит эластические волокна (ушная раковина, надгортанник). Волокнистый лишён надхрящницы и сочетает коллаген I и II (межпозвоночные диски).")),
                StudySection("cb_bone", LocalizedText("Osteon Architecture & Remodeling", "Osteon tuzilishi va qayta qurilish", "Строение остеона и ремоделирование"), LocalizedText("Compact bone organizes concentric lamellae around Haversian canals connected transversely by Volkmann canals. Osteocytes communicate via gap junctions inside canaliculi. Bone remodeling balances osteoblast osteoid deposition (alkaline phosphatase, osteocalcin) with osteoclast H⁺/cathepsin K resorption.", "Zich suyak Gavers kanali atrofida konsentrik plastinkalardan tuzilgan; Volkman kanallari ularni koʻndalang bogʻlaydi. Osteoblast suyak quradi, osteoklast rezorbsiya qiladi.", "Компактная кость образует остеоны вокруг гаверсовых каналов, связанных фолькмановскими каналами. Ремоделирование уравновешивает работу остеобластов и остеокластов."))
            ),
            comparisonTable = ComparisonTable(
                LocalizedText("Three Cartilage Types", "Uch togʻay turi", "Три типа хряща"),
                listOf(LocalizedText("Type", "Tur", "Тип"), LocalizedText("Perichondrium", "Perixondriy", "Надхрящница"), LocalizedText("Key Fibers", "Tolalar", "Волокна")),
                listOf(
                    ComparisonRow(LocalizedText("Hyaline", "Gialin", "Гиалиновый"), LocalizedText("Yes (except articular)", "Bor (boʻgʻimdan tashqari)", "Есть (кроме суставного)"), LocalizedText("Type II", "II tur", "Тип II")),
                    ComparisonRow(LocalizedText("Elastic", "Elastik", "Эластический"), LocalizedText("Yes", "Bor", "Есть"), LocalizedText("Type II + elastin", "II tur + elastin", "Тип II + эластин")),
                    ComparisonRow(LocalizedText("Fibrocartilage", "Tolali", "Волокнистый"), LocalizedText("No", "Yoʻq", "Нет"), LocalizedText("Type I + II", "I + II tur", "Тип I + II"))
                )
            ),
            clinicalCorrelations = listOf(LocalizedText("Osteoporosis reflects net osteoclast excess reducing trabecular mass; osteopetrosis impairs osteoclast carbonic anhydrase.", "Osteoporoz — osteoklast ustunligi natijasida suyak massasi kamayishi.", "Остеопороз — преобладание резорбции над остеосинтезом.")),
            pathologyNotes = listOf(LocalizedText("Rickets/osteomalacia results from vitamin D deficiency leaving unmineralized wide osteoid seams.", "Raxit/osteomalyatsiya D vitamini yetishmovchiligida minerallashmagan osteoid toʻplanishidir.", "Рахит и остеомаляция вызваны дефицитом витамина D и избытком неминерализованного остеоида.")),
            labObservations = listOf(LocalizedText("Compare SL-03 hyaline lacunae with SL-10 concentric osteon lamellae.", "SL-03 gialin lakunalarini SL-10 osteon plastinkalari bilan solishtiring.", "Сравните лакуны SL-03 с концентрическими пластинками остеона SL-10.")),
            examQuestions = listOf(QuickCheckQuestion(LocalizedText("Which cartilage lacks a perichondrium?", "Qaysi togʻayda perixondriy yoʻq?", "Какой хрящ лишён надхрящницы?"), listOf(LocalizedText("Fibrocartilage", "Tolali togʻay", "Волокнистый хрящ"), LocalizedText("Elastic cartilage", "Elastik togʻay", "Эластический хрящ"), LocalizedText("Costal hyaline", "Qovurgʻa gialin togʻayi", "Рёберный гиалиновый"), LocalizedText("Tracheal ring", "Traxeya halqasi", "Кольцо трахеи")), 0, LocalizedText("Fibrocartilage merges smoothly into dense CT and always lacks perichondrium.", "Tolali togʻayda perixondriy boʻlmaydi.", "Волокнистый хрящ плавно переходит в плотную соединительную ткань без надхрящницы."))),
            references = standardRefs
        ),
        HistologyCategory.BLOOD to CompleteChapterMaterial(
            version = "2.0.0", readMinutes = 14,
            embryology = LocalizedText("Hematopoiesis shifts sequentially: yolk sac (weeks 3–8) → fetal liver & spleen (months 2–6) → red bone marrow (late gestation through adulthood).", "Gemopoez bosqichma-bosqich koʻchadi: sarigʻlik xaltasi → jigar va taloq → qizil suyak iligi.", "Кроветворение последовательно переходит из желточного мешка в печень/селезёнку и затем в красный костный мозг."),
            sections = listOf(
                StudySection("bl_diff", LocalizedText("Peripheral Blood Differential", "Periferik qon formulasi", "Лейкоцитарная формула крови"), LocalizedText("Approximate adult reference percentages: Neutrophils 55–70%, Lymphocytes 20–35%, Monocytes 3–8%, Eosinophils 1–4%, Basophils 0–1%. Erythrocytes (4.5–5.5 M/µL) survive ~120 days before splenic macrophage clearance. Platelets (150k–400k/µL) bud from polyploid bone-marrow megakaryocytes.", "Taxminiy norma: Neytrofil 55–70%, Limfotsit 20–35%, Monotsit 3–8%, Eozinofil 1–4%, Bazofil 0–1%. Eritrotsit ~120 kun yashaydi. Trombotsitlar megakariotsitlardan ajraladi.", "Норма у взрослых: нейтрофилы 55–70%, лимфоциты 20–35%, моноциты 3–8%, эозинофилы 1–4%, базофилы 0–1%. Эритроциты живут ~120 дней; тромбоциты отшнуровываются от мегакариоцитов.")),
                StudySection("bl_marrow", LocalizedText("Bone Marrow & Hematopoiesis", "Suyak iligi va gemopoez", "Костный мозг и гемопоэз"), LocalizedText("Hematopoietic stem cells (CD34+) differentiate along myeloid (RBC, platelet, granulocyte, monocyte) and lymphoid (B, T, NK) lineages regulated by EPO, TPO, G-CSF, and interleukins inside reticular sinusoidal niches.", "CD34+ oʻzak hujayralari EPO, TPO va sitokinlar nazoratida miyeloid va limfoid yoʻnalishlarda rivojlanadi.", "Стволовые клетки CD34+ дифференцируются в миелоидные и лимфоидные линии под действием ЭПО, ТПО и интерлейкинов."))
            ),
            comparisonTable = ComparisonTable(
                LocalizedText("Leukocyte Key Identification", "Leykotsit belgilari", "Признаки лейкоцитов"),
                listOf(LocalizedText("Cell", "Hujayra", "Клетка"), LocalizedText("Nucleus", "Yadro", "Ядро"), LocalizedText("Primary Role", "Vazifasi", "Роль")),
                listOf(
                    ComparisonRow(LocalizedText("Neutrophil", "Neytrofil", "Нейтрофил"), LocalizedText("3–5 lobes", "3–5 boʻlak", "3–5 сегментов"), LocalizedText("Acute bacterial defense", "Bakteriya fagositozi", "Бактериальный фагоцитоз")),
                    ComparisonRow(LocalizedText("Eosinophil", "Eozinofil", "Эозинофил"), LocalizedText("Bilobed", "Ikki boʻlak", "Двудольное"), LocalizedText("Parasites / allergy", "Parazit / allergiya", "Паразиты / аллергия")),
                    ComparisonRow(LocalizedText("Monocyte", "Monotsit", "Моноцит"), LocalizedText("Kidney-shaped", "Buyraksimon", "Бобовидное"), LocalizedText("Tissue macrophage precursor", "Makrofag oʻtmishdoshi", "Предшественник макрофагов"))
                )
            ),
            clinicalCorrelations = listOf(LocalizedText("Iron deficiency produces microcytic hypochromic RBCs (enlarged central pallor); B12/folate deficiency yields macrocytic RBCs and hypersegmented neutrophils (>5 lobes).", "Temir tanqisligi mikrositar gipoxrom anemiya, B12 tanqisligi gipersegmentlangan neytrofil beradi.", "Дефицит железа вызывает микроцитарную анемию; дефицит B12 — мегалобластную анемию и гиперсегментацию нейтрофилов.")),
            pathologyNotes = listOf(LocalizedText("Auer rods inside myeloblasts are pathognomonic for acute promyelocytic/myeloid leukemia.", "Auer tayoqchalari oʻtkir miyeloid leykozga xos.", "Палочки Ауэра характерны для острого миелоидного лейкоза.")),
            labObservations = listOf(LocalizedText("Switch to 100× oil objective on SL-04 to measure RBCs (~7.5 µm) against leukocytes.", "SL-04 da 100× obyektivda eritrotsit oʻlchamini leykotsit bilan solishtiring.", "Используйте 100× на SL-04 для сравнения размеров эритроцитов и лейкоцитов.")),
            examQuestions = listOf(QuickCheckQuestion(LocalizedText("Which cell sheds platelets into bone-marrow sinusoids?", "Qaysi hujayra trombotsitlarni hosil qiladi?", "Какая клетка образует тромбоциты?"), listOf(LocalizedText("Megakaryocyte", "Megakariotsit", "Мегакариоцит"), LocalizedText("Myeloblast", "Miyeloblast", "Миелобласт"), LocalizedText("Reticulocyte", "Retikulotsit", "Ретикулоцит"), LocalizedText("Plasma cell", "Plazmatik hujayra", "Плазматическая клетка")), 0, LocalizedText("Polyploid megakaryocytes extend proplatelet arms across sinusoidal walls.", "Megakariotsitlar pro-trombotsit oʻsimtalari orqali trombotsit ajratadi.", "Мегакариоциты формируют протромбоциты в синусоидах костного мозга."))),
            references = standardRefs
        )
    )
}
