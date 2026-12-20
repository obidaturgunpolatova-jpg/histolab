package com.example.data

import com.example.model.HierarchyBreakdown
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.QuickCheckQuestion
import com.example.model.TopicDetail

object TopicLibraryDataPart2 {

    val topics: List<TopicDetail> = listOf(
        TopicDetail(
            category = HistologyCategory.MUSCLE,
            primarySpecimenId = "spec_cardiac",
            introduction = LocalizedText(
                "Muscle tissue converts chemical ATP energy into directed mechanical contraction through sliding actin and myosin filaments.",
                "Muskul toʻqimasi aktin va miozin tolalarining sirpanishi orqali ATF energiyasini mexanik qisqarishga aylantiradi.",
                "Мышечная ткань преобразует энергию АТФ в сокращение за счёт скольжения актина и миозина."
            ),
            classification = listOf(
                LocalizedText("Skeletal (striated, voluntary, multinucleated peripheral nuclei)", "Skelet (targʻil, ixtiyoriy, koʻp periferik yadroli)", "Скелетная (исчерченная, произвольная, периферические ядра)"),
                LocalizedText("Cardiac (striated, involuntary, branching, central nuclei, discs)", "Yurak (targʻil, ixtiyorsiz, tarmoqlanuvchi, kiritma disklar)", "Сердечная (исчерченная, непроизвольная, вставочные диски)"),
                LocalizedText("Smooth (non-striated, involuntary, spindle cells, central nucleus)", "Silliq (targʻilsiz, ixtiyorsiz, urchuqsimon)", "Гладкая (неисчерченная, веретеновидные клетки)")
            ),
            characteristics = listOf(
                LocalizedText("Sarcomere spans Z-disc to Z-disc (actin I-band, myosin+actin A-band).", "Sarkomer Z-chiziqdan Z-chiziqqacha davom etadi.", "Саркомер простирается между двумя Z-дисками."),
                LocalizedText("Skeletal triads sit at A–I junctions; cardiac diads sit at Z-discs.", "Skelet triadasi A–I da, yurak diadasi Z-diskda.", "Триады скелетной мышцы — на границе A–I, диады миокарда — у Z-дисков.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Skeletal myofiber & satellite stem cells", "Skelet mushak tolasi va satellit hujayralar", "Скелетное мышечное волокно и сателлиты"),
                LocalizedText("Cardiomyocytes & Purkinje conducting fibers", "Kardiomiotsit va Purkinye tolalari", "Кардиомиоциты и волокна Пуркинье"),
                LocalizedText("Smooth myocytes (caveolae, dense bodies)", "Silliq miotsitlar (zich tanachalar)", "Гладкие миоциты (плотные тельца)")
            ),
            importantStructures = listOf(
                LocalizedText("Epimysium, perimysium, endomysium sheaths", "Epimiziy, perimiziy va endomiziy qobiqlari", "Эпимизий, перимизий и эндомизий"),
                LocalizedText("Intercalated discs (desmosomes, fascia adherens, gap junctions)", "Kiritma disklar", "Вставочные диски"),
                LocalizedText("Sarcoplasmic reticulum (Ca²⁺ storage) & T-tubules", "Sarkoplazmatik toʻr va T-naychalar", "Саркоплазматический ретикулум и T-трубочки")
            ),
            functions = listOf(
                LocalizedText("Locomotion, posture, cardiac pumping, peristalsis, vasoconstriction, and thermogenesis.", "Harakat, qomat, yurak nasosi, peristaltika va issiqlik hosil qilish.", "Движение, поза, насосная функция сердца, перистальтика и термогенез.")
            ),
            identificationTips = listOf(
                LocalizedText("Cross-striations + central single nucleus + step-like discs = cardiac muscle.", "Targʻillik + markaziy yadro + kiritma disk = yurak muskuli.", "Исчерченность + центральное ядро + вставочный диск = миокард."),
                LocalizedText("Unbranched parallel fibers + peripheral nuclei = skeletal muscle.", "Tarmoqlanmagan tolalar + periferik yadrolar = skelet muskuli.", "Параллельные волокна + периферические ядра = скелетная мышца.")
            ),
            examFacts = listOf(
                LocalizedText("Smooth muscle lacks troponin; Ca²⁺–calmodulin activates MLCK.", "Silliq muskulda troponin yoʻq; kalmodulin ishlaydi.", "В гладкой мышце нет тропонина; работает кальмодулин."),
                LocalizedText("Adult cardiac muscle shows minimal regeneration, healing by fibrous scar.", "Yurak muskuli deyarli regeneratsiyalanmaydi (chandiq).", "Миокард практически не регенерирует, замещаясь рубцом.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Cardiac striated muscle", "Yurak targʻil muskuli", "Сердечная мышечная ткань"),
                LocalizedText("Cardiomyocyte", "Kardiomiotsit", "Кардиомиоцит"),
                LocalizedText("Endomysial collagen", "Endomiziy kollageni", "Коллаген эндомизия"),
                LocalizedText("Sarcomere & intercalated disc", "Sarkomer va kiritma disk", "Саркомер и вставочный диск"),
                LocalizedText("Heart myocardium", "Yurak miokardi", "Миокард сердца")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which muscle type relies on calmodulin instead of troponin for Ca²⁺-triggered contraction?", "Qaysi muskulda troponin oʻrniga kalmodulin ishlaydi?", "В какой мышце вместо тропонина работает кальмодулин?"),
                listOf(
                    LocalizedText("Smooth muscle", "Silliq muskul", "Гладкая мышца"),
                    LocalizedText("Skeletal muscle", "Skelet muskuli", "Скелетная мышца"),
                    LocalizedText("Cardiac muscle", "Yurak muskuli", "Сердечная мышца"),
                    LocalizedText("Purkinje fibers", "Purkinye tolalari", "Волокна Пуркинье")
                ),
                0,
                LocalizedText("Calcium binds calmodulin, activating myosin light-chain kinase (MLCK).", "Kalsiy kalmodulinga bogʻlanib MLCK ni faollashtiradi.", "Кальций связывает кальмодулин и активирует киназу лёгких цепей миозина.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.NERVOUS,
            primarySpecimenId = "spec_nervous",
            introduction = LocalizedText(
                "Nervous tissue forms rapid electrical-chemical signaling networks via excitable neurons supported by specialized neuroglia across the CNS and PNS.",
                "Nerv toʻqimasi qoʻzgʻaluvchan neyronlar va tayanch neyrogliya orqali tez elektr-kimyoviy signal uzatishni taʼminlaydi.",
                "Нервная ткань обеспечивает быструю передачу импульсов с помощью нейронов и нейроглии в ЦНС и ПНС."
            ),
            classification = listOf(
                LocalizedText("Neurons: multipolar, bipolar, pseudounipolar (DRG)", "Neyronlar: koʻp qutbli, ikki qutbli, soxta bir qutbli", "Нейроны: мультиполярные, биполярные, псевдоуниполярные"),
                LocalizedText("CNS glia: astrocytes, oligodendrocytes, microglia, ependymal cells", "MNS gliyasi: astrosit, oligodendrosit, mikrogliya, ependima", "Глия ЦНС: астроциты, олигодендроциты, микроглия, эпендимоциты"),
                LocalizedText("PNS glia: Schwann cells & satellite cells", "PNS gliyasi: Shvann va satellit hujayralar", "Глия ПНС: шванновские клетки и сателлиты")
            ),
            characteristics = listOf(
                LocalizedText("Neuron somas contain Nissl bodies (rER) absent from axon hillock.", "Nissl tanachalari akson tepaligida boʻlmaydi.", "Тельца Ниссля отсутствуют в аксонном холмике."),
                LocalizedText("Cerebellum displays 3 cortical layers (molecular, Purkinje, granular); cerebrum displays 6 layers.", "Miyachada 3 qavat (Purkinye), katta yarimshar poʻstlogʻida 6 qavat bor.", "Мозжечок имеет 3 слоя (клетки Пуркинье), кора мозга — 6 слоёв.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Multipolar motor neurons & cerebellar Purkinje cells", "Harakat neyronlari va Purkinye hujayralari", "Мотонейроны и клетки Пуркинье"),
                LocalizedText("Astrocytes (blood–brain barrier) & Microglia (mesodermal macrophages)", "Astrositlar (gemato-ensefalik toʻsiq) va mikrogliya", "Астроциты (ГЭБ) и микроглия (макрофаги)"),
                LocalizedText("Oligodendrocytes (many CNS axons) vs Schwann cells (1 PNS internode)", "Oligodendrosit va Shvann hujayralari", "Олигодендроциты (ЦНС) и шванновские клетки (ПНС)")
            ),
            importantStructures = listOf(
                LocalizedText("Peripheral nerve sheaths: epineurium, perineurium, endoneurium", "Nerv qobiqlari: epinevriy, perinevriy, endonevriy", "Оболочки нерва: эпиневрий, периневрий, эндоневрий"),
                LocalizedText("Nodes of Ranvier & chemical synapses", "Ranvye boʻgʻinlari va sinapslar", "Перехваты Ранвье и синапсы"),
                LocalizedText("Spinal cord anterior horn motor neurons & dorsal root ganglia", "Orqa miya old shoxlari va orqa ildiz gangliylari", "Передние рога спинного мозга и спинномозговые ганглии")
            ),
            functions = listOf(
                LocalizedText("Sensory integration, motor output, memory, homeostasis, and glial trophic defense.", "Sezgi tahlili, harakat, xotira va trofik himoya.", "Сенсорная интеграция, моторика, память и трофическая защита.")
            ),
            identificationTips = listOf(
                LocalizedText("Large pale 'owl-eye' nucleus + Nissl clumps = neuron soma.", "Yirik 'boyqush koʻzi' yadro + Nissl = neyron tanasi.", "Ядро «совиный глаз» + тельца Ниссля = тело нейрона."),
                LocalizedText("Wavy pink fascicles encircled by perineurium = peripheral nerve.", "Toʻlqinsimon tutamlar + perinevriy = periferik nerv.", "Волнистые пучки в периневрии = периферический нерв.")
            ),
            examFacts = listOf(
                LocalizedText("Multiple sclerosis demyelinates CNS axons (oligodendrocytes); Guillain–Barré hits PNS (Schwann).", "Koʻp tarqalgan skleroz MNS da, Giyen–Barre PNS da demiyelinizatsiya qiladi.", "Рассеянный склероз поражает ЦНС, синдром Гийена–Барре — ПНС."),
                LocalizedText("Gemato-ensefalik toʻsiq (BBB) relies on tight junctions, basement membrane, and astrocyte end-feet.", "Gemato-ensefalik toʻsiq zich birikma va astrosit oyoqchalaridan tuzilgan.", "ГЭБ образован плотными контактами эндотелия и ножками астроцитов.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Excitable nervous tissue", "Nerv toʻqimasi", "Нервная ткань"),
                LocalizedText("Multipolar neuron & astrocyte", "Neyron va astrosit", "Нейрон и астроцит"),
                LocalizedText("Neuropil network", "Neyropil toʻri", "Нейропиль"),
                LocalizedText("Myelin sheath & synapse", "Miyelin va sinaps", "Миелин и синапс"),
                LocalizedText("Spinal cord / Brain / Nerve", "Orqa miya / Bosh miya / Nerv", "Спинной / Головной мозг / Нерв")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which neuroglial cell originates from embryonic mesoderm (yolk sac) rather than neural tube?", "Qaysi neyrogliya hujayrasi mezodermadan kelib chiqadi?", "Какая клетка глии имеет мезодермальное происхождение?"),
                listOf(
                    LocalizedText("Microglia", "Mikrogliya", "Микроглия"),
                    LocalizedText("Astrocyte", "Astrosit", "Астроцит"),
                    LocalizedText("Oligodendrocyte", "Oligodendrosit", "Олигодендроцит"),
                    LocalizedText("Ependymal cell", "Ependima hujayrasi", "Эпендимоцит")
                ),
                0,
                LocalizedText("Microglia act as resident phagocytes in the CNS and derive from yolk-sac progenitors.", "Mikrogliya MNS ning makrofag hujayrasidir.", "Микроглия — резидентные макрофаги ЦНС из желточного мешка.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.CARDIOVASCULAR,
            primarySpecimenId = "spec_artery",
            introduction = LocalizedText(
                "The cardiovascular system organizes the heart wall and vascular tree into three concentric tunics tuned for pressure, exchange, and venous return.",
                "Yurak-qon tomir tizimi yurak devori va tomirlarni bosim hamda almashinuvga moslashgan uch konsentrik qavatga ajratadi.",
                "Сердечно-сосудистая система включает сердце и сосуды из трёх оболочек, адаптированных к давлению и обмену."
            ),
            classification = listOf(
                LocalizedText("Arteries: elastic (aorta), muscular (distributing), arterioles (resistance)", "Arteriyalar: elastik, mushakli, arteriolalar", "Артерии: эластические, мышечные, артериолы"),
                LocalizedText("Capillaries: continuous, fenestrated, sinusoidal", "Kapillyarlar: uzluksiz, fenestrlangan, sinusoid", "Капилляры: непрерывные, фенестрированные, синусоидные"),
                LocalizedText("Veins: venules, medium veins (valves), large veins; Heart wall & valves", "Venalar: venulalar, oʻrta (klapanli), yirik; yurak devori", "Вены: венулы, средние (с клапанами), крупные; стенка сердца")
            ),
            characteristics = listOf(
                LocalizedText("Heart wall: endocardium (with Purkinje fibers), myocardium, epicardium.", "Yurak devori: endokard, miokard, epikard.", "Стенка сердца: эндокард (волокна Пуркинье), миокард, эпикард."),
                LocalizedText("Arteries show round lumens and thick media; veins collapse with thicker adventitia.", "Arteriya yumaloq va qalin mediali, vena yassi va qalin adventitsiyali.", "У артерий круглый просвет и толстая медиа, у вен — спавшийся просвет и толстая адвентиция.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Endothelial cells (NO, prostacyclin, Weibel–Palade bodies)", "Endoteliy hujayralari", "Эндотелиоциты (тельца Вейбеля–Паладе)"),
                LocalizedText("Vascular smooth muscle cells & pericytes", "Silliq mushak hujayralari va peritsitlar", "Гладкие миоциты и перициты"),
                LocalizedText("Subendocardial Purkinje fibers", "Purkinye oʻtkazuvchi tolalari", "Волокна Пуркинье")
            ),
            importantStructures = listOf(
                LocalizedText("Internal & external elastic laminae", "Ichki va tashqi elastik membranalar", "Внутренняя и наружная эластические мембраны"),
                LocalizedText("Vasa vasorum & cardiac fibrous skeleton valves", "Vasa vasorum va yurak klapanlari", "Vasa vasorum и клапаны сердца")
            ),
            functions = listOf(
                LocalizedText("Systemic perfusion, blood-pressure damping, capillary exchange, and unidirectional return.", "Qon bilan taʼminlash, bosimni muvozanatlash va kapillyar almashinuv.", "Перфузия, демпфирование давления, обмен веществ и венозный возврат.")
            ),
            identificationTips = listOf(
                LocalizedText("Prominent scalloped pink/purple internal elastic lamina → muscular artery.", "Toʻlqinsimon ichki elastik tasma — mushak arteriyasi.", "Волнистая внутренняя эластическая мембрана — мышечная артерия."),
                LocalizedText("Pale large swollen fibers under endocardium → Purkinje fibers.", "Endokard ostidagi och yirik tolalar — Purkinye tolalari.", "Светлые крупные волокна под эндокардом — волокна Пуркинье.")
            ),
            examFacts = listOf(
                LocalizedText("Arterioles control total peripheral resistance and mean arterial pressure.", "Arteriolalar umumiy periferik qarshilikni boshqaradi.", "Артериолы регулируют общее периферическое сопротивление."),
                LocalizedText("Atherosclerosis begins with endothelial injury and subintimal foam-cell plaques.", "Ateroskleroz endoteliy shikastlanishidan boshlanadi.", "Атеросклероз начинается с повреждения эндотелия и пенистых клеток.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Layered vascular wall", "Qatlamli tomir devori", "Слоистая стенка сосуда"),
                LocalizedText("Endothelial & smooth muscle cell", "Endoteliy va silliq miotsit", "Эндотелиоцит и миоцит"),
                LocalizedText("Elastic laminae & collagen", "Elastik tasma va kollagen", "Эластические мембраны"),
                LocalizedText("Tunica intima/media/adventitia", "Intima / media / adventitsiya", "Интима / медиа / адвентиция"),
                LocalizedText("Muscular artery / Heart", "Mushak arteriyasi / Yurak", "Артерия / Сердце")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which capillary type allows free passage of blood cells in liver, spleen, and bone marrow?", "Qaysi kapillyar turi jigar va suyak iligida hujayra oʻtishiga yoʻl beradi?", "Какой тип капилляров характерен для печени, селезёнки и костного мозга?"),
                listOf(
                    LocalizedText("Sinusoidal (discontinuous) capillary", "Sinusoid kapillyar", "Синусоидный (прерывистый) капилляр"),
                    LocalizedText("Continuous capillary", "Uzluksiz kapillyar", "Непрерывный капилляр"),
                    LocalizedText("Fenestrated capillary", "Fenestrlangan kapillyar", "Фенестрированный капилляр"),
                    LocalizedText("Lymphatic capillary", "Limfa kapillyari", "Лимфатический капилляр")
                ),
                0,
                LocalizedText("Discontinuous basal lamina and large pores let proteins and cells cross freely.", "Katta teshiklar va uzuq bazal membrana hujayra oʻtishiga imkon beradi.", "Прерывистая базальная мембрана и крупные поры пропускают клетки.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.DIGESTIVE,
            primarySpecimenId = "spec_intestine",
            introduction = LocalizedText(
                "The digestive tract runs from oral cavity through esophagus, stomach, small/large intestines, and appendix, supported by salivary glands, liver, gallbladder, and pancreas.",
                "Hazm trakti ogʻiz boʻshligʻidan yoʻgʻon ichakkacha choʻzilib, soʻlak bezlari, jigar, oʻt pufagi va oshqozon osti bezi bilan toʻldiriladi.",
                "Пищеварительная система охватывает тракт от полости рта до толстой кишки и железы: слюнные, печень, желчный пузырь и поджелудочную железу."
            ),
            classification = listOf(
                LocalizedText("Oral cavity, tongue (papillae), salivary glands (parotid serous, submandibular mixed, sublingual mucous)", "Ogʻiz, til va soʻlak bezlari", "Полость рта, язык и слюнные железы"),
                LocalizedText("Tubular GI tract: esophagus → stomach → duodenum/jejunum/ileum → colon & appendix", "Naychasimon trakt: qiziloʻngach → oshqozon → ichaklar → appendiks", "Тракт: пищевод → желудок → тонкая/толстая кишка → аппендикс"),
                LocalizedText("Accessory glands: liver lobules, gallbladder, exocrine pancreas (acini)", "Qoʻshimcha bezlar: jigar, oʻt pufagi, oshqozon osti bezi", "Железы: печень, желчный пузырь, поджелудочная железа")
            ),
            characteristics = listOf(
                LocalizedText("Universal 4-layer GI wall: mucosa, submucosa (Meissner plexus), muscularis externa (Auerbach), serosa/adventitia.", "Toʻrt devor qavati: shilliq, shilliq osti (Meysner), mushak (Auerbax), seroza.", "4 слоя стенки: слизистая, подслизистая (Мейснер), мышечная (Ауэрбах), сероза."),
                LocalizedText("Small intestine shows villi; colon lacks villi and displays straight goblet-rich crypts.", "Ingichka ichakda vorsinka bor, yoʻgʻon ichakda yoʻq.", "Тонкая кишка имеет ворсинки, толстая — только прямые крипты.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Gastric parietal (HCl/IF), chief (pepsinogen), enteroendocrine cells", "Oshqozon parietal, bosh va endokrin hujayralari", "Париетальные, главные и эндокринные клетки желудка"),
                LocalizedText("Enterocytes, goblet cells, Paneth cells (antimicrobial lysozyme)", "Enterotsit, qadahsimon va Panet hujayralari", "Энтероциты, бокаловидные и клетки Панета"),
                LocalizedText("Hepatocytes, Kupffer macrophages, Ito stellate cells, pancreatic acinar cells", "Gepatosit, Kupfer, Ito va atsinar hujayralar", "Гепатоциты, клетки Купфера, Ито и ацинарные клетки")
            ),
            importantStructures = listOf(
                LocalizedText("Brunner's glands (duodenum), Peyer's patches (ileum)", "Brunner bezlari (duodenum), Peyer blyashkalari (ileum)", "Железы Бруннера (12-п кишка), пейеровы бляшки (подвздошная)"),
                LocalizedText("Hepatic lobule, portal triad, central vein, space of Disse", "Jigar boʻlakchasi, portal triada, Disse boʻshligʻi", "Печёночная долька, портальная триада, пространство Диссе")
            ),
            functions = listOf(
                LocalizedText("Mechanical digestion, acid/enzyme secretion, nutrient & bile absorption, detoxification, and mucosal immunity.", "Hazm, sekretsiya, soʻrilish, detoksikatsiya va immun himoya.", "Переваривание, секреция, всасывание, детоксикация и иммунитет.")
            ),
            identificationTips = listOf(
                LocalizedText("Submucosal mucous glands → duodenum; Peyer's patches → ileum.", "Shilliq osti bezlari — duodenum; Peyer blyashkasi — ileum.", "Подслизистые железы — двенадцатиперстная кишка; пейеровы бляшки — подвздошная."),
                LocalizedText("Ring of lymphoid follicles with zero villi → appendix.", "Vorsinkasiz limfoid halqa — appendiks.", "Кольцо лимфоидных фолликулов без ворсинок — аппендикс.")
            ),
            examFacts = listOf(
                LocalizedText("Autoimmune loss of parietal cells causes pernicious anemia (B12 deficiency).", "Parietal hujayra yoʻqolishi pernitsioz anemiyaga olib keladi.", "Гибель париетальных клеток ведёт к пернициозной анемии (дефицит B12)."),
                LocalizedText("Hepatic Ito stellate cells store vitamin A and trigger fibrosis in cirrhosis.", "Ito hujayralari A vitamini saqlaydi va sirrozda fibroz beradi.", "Клетки Ито запасают витамин A и вызывают фиброз при циррозе.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Absorptive digestive mucosa", "Hazm shilliq qavati", "Слизистая пищеварительного тракта"),
                LocalizedText("Enterocyte & Paneth cell", "Enterotsit va Panet", "Энтероцит и клетка Панета"),
                LocalizedText("Lamina propria", "Xususiy plastinka", "Собственная пластинка"),
                LocalizedText("Villus, lacteal & crypt", "Vorsinka, lakteal, kripta", "Ворсинка, млечный сосуд, крипта"),
                LocalizedText("Small intestine / Liver", "Ingichka ichak / Jigar", "Тонкая кишка / Печень")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which small-intestine segment is uniquely identified by submucosal Brunner's glands?", "Qaysi ichak boʻlimi shilliq ostidagi Brunner bezlari bilan farqlanadi?", "Какой отдел тонкой кишки отличается подслизистыми железами Бруннера?"),
                listOf(
                    LocalizedText("Duodenum", "Oʻn ikki barmoqli ichak (duodenum)", "Двенадцатиперстная кишка"),
                    LocalizedText("Jejunum", "Och ichak", "Тощая кишка"),
                    LocalizedText("Ileum", "Yonbosh ichak", "Подвздошная кишка"),
                    LocalizedText("Appendix", "Appendiks", "Аппендикс")
                ),
                0,
                LocalizedText("Brunner's glands secrete alkaline bicarbonate mucus neutralizing acidic gastric chyme entering the duodenum.", "Brunner bezlari kislotali ximusni neytrallaydi.", "Железы Бруннера нейтрализуют кислый химус бикарбонатной слизью.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.RESPIRATORY_URINARY_ENDOCRINE,
            primarySpecimenId = "spec_kidney",
            introduction = LocalizedText(
                "Vital homeostatic organ systems: airways and alveoli for gas exchange, nephrons for filtration/reabsorption, and ductless endocrine glands for systemic signaling.",
                "Hayotiy gomeostaz tizimlari: gaz almashinuvi (nafas), filtratsiya (siydik) va gormonal boshqaruv (endokrin).",
                "Ключевые системы гомеостаза: дыхательные пути и альвеолы, нефроны почек и эндокринные железы внутренней секреции."
            ),
            classification = listOf(
                LocalizedText("Respiratory: nasal cavity, trachea, bronchi, bronchioles, alveoli", "Nafas: burun, traxeya, bronx, bronxiola, alveola", "Дыхательная: нос, трахея, бронхи, бронхиолы, альвеолы"),
                LocalizedText("Urinary: renal corpuscle, PCT, loop of Henle, DCT, collecting duct, ureter/bladder", "Siydik: nefron, yigʻuvchi naycha, siydik yoʻli/pufagi", "Мочевая: нефрон, собирательные трубочки, мочеточник, пузырь"),
                LocalizedText("Endocrine: pituitary, thyroid, parathyroid, adrenal cortex/medulla, pancreatic islets", "Endokrin: gipofiz, qalqonsimon, qalqonsimon yon, buyrak usti, Langerhans orolchalari", "Эндокринная: гипофиз, щитовидная, паращитовидная, надпочечники, островки")
            ),
            characteristics = listOf(
                LocalizedText("Trachea/bronchi contain hyaline cartilage; bronchioles lack cartilage and rely on smooth muscle.", "Traxeyada togʻay bor, bronxiolada yoʻq.", "Трахея и бронхи содержат хрящ, бронхиолы — только гладкую мышцу."),
                LocalizedText("Kidney PCT has eosinophilic brush border; DCT has pale wide lumen.", "PCT choʻtkasimon hoshiyali, DCT och keng boʻshliqli.", "Проксимальный каналец имеет щёточную каёмку, дистальный — светлый просвет.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Pneumocytes I (gas barrier) & II (surfactant), alveolar dust macrophages", "I/II pnevmotsit va chang makrofaglari", "Пневмоциты I/II и альвеолярные макрофаги"),
                LocalizedText("Podocytes, mesangial cells, macula densa, JG renin cells", "Podotsit, mezangial, makula densa va YG hujayralar", "Подоциты, мезангиальные клетки, плотное пятно, ЮГА"),
                LocalizedText("Thyroid follicular & parafollicular C cells; adrenal zona GFR cells", "Qalqonsimon follikulyar/C hujayralar; buyrak usti zonalari", "Тироциты, C-клетки и зоны коры надпочечника")
            ),
            importantStructures = listOf(
                LocalizedText("Blood–air barrier & interalveolar pores of Kohn", "Qon–havo toʻsigʻi va Kon teshiklari", "Аэрогематический барьер и поры Кона"),
                LocalizedText("Juxtaglomerular apparatus (RAAS regulation)", "Yukstaglomerulyar apparat (RAAT)", "Юкстагломерулярный аппарат (РААС)"),
                LocalizedText("Thyroid colloid follicles & adrenal cortex (GFR)", "Qalqonsimon kolloid follikulalar va buyrak usti poʻstlogʻi", "Фолликулы щитовидной железы и кора надпочечника")
            ),
            functions = listOf(
                LocalizedText("O₂/CO₂ exchange, acid–base and fluid balance, blood pressure control, and hormone secretion.", "Gaz almashinuvi, suv-tuz muvozanati va gormon sintezi.", "Газообмен, водно-солевой баланс и гормональная регуляция.")
            ),
            identificationTips = listOf(
                LocalizedText("Lacy empty air spaces + star bronchiole = lung.", "Toʻrsimon havo pufaklari + yulduzsimon bronxiola = oʻpka.", "Кружевные альвеолы + складчатая бронхиола = лёгкое."),
                LocalizedText("Pink colloid spheres lined by simple cuboidal cells = thyroid.", "Pushti kolloid pufaklar = qalqonsimon bez.", "Розовый коллоид в кубическом эпителии = щитовидная железа.")
            ),
            examFacts = listOf(
                LocalizedText("Neonatal RDS stems from surfactant deficiency (immature type II pneumocytes).", "Yangi tugʻilganlar RDS sindromi surfaktant yetishmasligidan boʻladi.", "РДС новорождённых вызван дефицитом сурфактанта."),
                LocalizedText("Adrenal cortex mnemonic: GFR — Glomerulosa (aldosterone), Fasciculata (cortisol), Reticularis (androgens).", "GFR: glomeruloza (aldosteron), fastsikulyata (kortizol), retikulyaris (androgen).", "Зоны коры: клубочковая (альдостерон), пучковая (кортизол), сетчатая (андрогены).")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Homeostatic organ systems", "Gomeostaz aʼzo tizimlari", "Органные системы гомеостаза"),
                LocalizedText("Podocyte / Pneumocyte II / Thyrocyte", "Podotsit / Pnevmotsit / Tirotsit", "Подоцит / Пневмоцит / Тироцит"),
                LocalizedText("Glomerular basement membrane", "Glomerulyar bazal membrana", "Гломерулярная базальная мембрана"),
                LocalizedText("Nephron & alveolus", "Nefron va alveola", "Нефрон и альвеола"),
                LocalizedText("Kidney / Lung / Thyroid", "Buyrak / Oʻpka / Qalqonsimon bez", "Почка / Лёгкое / Щитовидная железа")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which cell synthesizes and secretes pulmonary surfactant reducing alveolar surface tension?", "Qaysi hujayra alveola sirt tarangligini kamaytiruvchi surfaktant ajratadi?", "Какая клетка синтезирует лёгочный сурфактант?"),
                listOf(
                    LocalizedText("Type II pneumocyte", "II tur pnevmotsit", "Пневмоцит II типа"),
                    LocalizedText("Type I pneumocyte", "I tur pnevmotsit", "Пневмоцит I типа"),
                    LocalizedText("Club (Clara) cell", "Klara hujayrasi", "Клетка Клара"),
                    LocalizedText("Podocyte", "Podotsit", "Подоцит")
                ),
                0,
                LocalizedText("Type II pneumocytes contain lamellar bodies storing phospholipid surfactant.", "II tur pnevmotsitlarda lamellar tanachalar bor.", "Пневмоциты II типа содержат ламеллярные тельца с сурфактантом.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.REPRODUCTIVE_IMMUNE_SENSORY,
            primarySpecimenId = "spec_skin",
            introduction = LocalizedText(
                "Protective, reproductive, immune, and special sensory systems: lymphatic organs, skin & appendages, male/female gonads, eye, and inner ear.",
                "Himoya, koʻpayish, immun va sezgi tizimlari: limfoid aʼzolar, teri, jinsiy bezlar, koʻz va quloq.",
                "Системы защиты, иммунитета, репродукции и органов чувств: лимфоузлы, кожа, гонады, глаз и ухо."
            ),
            classification = listOf(
                LocalizedText("Immune/Lymphoid: thymus (Hassall's corpuscles), lymph node, spleen (white/red pulp), tonsils", "Immun: timus, limfa tuguni, taloq, bodom bezlari", "Иммунная: тимус, лимфоузел, селезёнка, миндалины"),
                LocalizedText("Integument: thick/thin skin, hair follicles, sebaceous, eccrine/apocrine glands", "Teri: qalin/yupqa teri, soch follikulalari, yogʻ/ter bezlari", "Кожа: толстая/тонкая, волосяные фолликулы, сальные и потовые железы"),
                LocalizedText("Reproductive: testis/epididymis/prostate; ovary/uterus/cervix/mammary gland", "Jinsiy: urugʻdon/prostata; tuxumdon/bachadon/sut bezi", "Репродуктивная: яичко/простата; яичник/матка/молочная железа"),
                LocalizedText("Special Senses: eye (cornea, 10-layer retina), ear (organ of Corti)", "Sezgi: koʻz (shox parda, toʻr parda), quloq (Korti organi)", "Органы чувств: глаз (роговица, сетчатка), ухо (кортиев орган)")
            ),
            characteristics = listOf(
                LocalizedText("Thick skin holds 5 epidermal strata (Come Let's Get Sun Burned); thin skin lacks lucidum.", "Qalin terida 5 qavat bor; yupqasida yaltiroq qavat yoʻq.", "Толстая кожа имеет 5 слоёв эпидермиса; тонкая — без блестящего слоя."),
                LocalizedText("Lymph node has subcapsular sinus and cortex; spleen has central arterioles in white pulp.", "Limfa tugunida sinus bor; taloq oq pulpasida markaziy arteriola.", "В лимфоузле есть синус; в белой пульпе селезёнки — центральная артериола.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Keratinocytes, melanocytes, Langerhans APCs, Merkel mechanoreceptors", "Keratinotsit, melanotsit, Langergans va Merkel hujayralari", "Кератиноциты, меланоциты, клетки Лангерганса и Меркеля"),
                LocalizedText("B/T lymphocytes, Sertoli/Leydig cells, ovarian granulosa/theca cells", "B/T limfotsitlar, Sertoli/Leydig, granuloza hujayralari", "B/T-лимфоциты, клетки Сертоли/Лейдига, гранулёза"),
                LocalizedText("Rods/cones photoreceptors & cochlear hair cells", "Tayoqcha/kolbacha va eshitish tukli hujayralari", "Палочки/колбочки и волосковые клетки улитки")
            ),
            importantStructures = listOf(
                LocalizedText("Thymic Hassall's corpuscles & lymph node HEVs", "Timus Gassal tanachalari va HEV venulalar", "Тельца Гассаля тимуса и венулы HEV"),
                LocalizedText("Blood–testis barrier (Sertoli tight junctions)", "Gemato-testikulyar toʻsiq", "Гематотестикулярный барьер"),
                LocalizedText("Corneal Bowman/Descemet membranes & 10-layer retina", "Shox parda va 10 qavatli toʻr parda", "Слои роговицы и 10-слойная сетчатка")
            ),
            functions = listOf(
                LocalizedText("Barrier immunity, adaptive antibody/T-cell defense, gametogenesis, vision, and audition.", "Teri toʻsigʻi, immun himoya, gametogenez, koʻrish va eshitish.", "Барьерный и адаптивный иммунитет, гаметогенез, зрение и слух.")
            ),
            identificationTips = listOf(
                LocalizedText("Concentric pink keratinized swirls in lymphoid tissue → thymus Hassall's corpuscle.", "Limfoid toʻqimadagi konsentrik pushti doiralar — Gassal tanachasi.", "Концентрические розовые структуры — тельца Гассаля (тимус)."),
                LocalizedText("Tall stereocilia lining pseudostratified tubules packed with sperm → epididymis.", "Uzun stereotsiliyali naychalar — urugʻdon ortigʻi.", "Стереоцилии в канальцах со сперматозоидами — придаток яичка.")
            ),
            examFacts = listOf(
                LocalizedText("Avascular cornea stays transparent via regular collagen lattice and endothelial pump.", "Shox parda tomirsiz va tartibli kollagen sabab shaffofdir.", "Прозрачность роговицы обусловлена упорядоченным коллагеном и отсутствием сосудов."),
                LocalizedText("Sertoli cells secrete ABP & inhibin; Leydig cells secrete testosterone under LH.", "Sertoli ingibin, Leydig esa LG taʼsirida testosteron ajratadi.", "Клетки Сертоли выделяют ингибин, клетки Лейдига — тестостерон под влиянием ЛГ.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Immune / Integument / Sensory", "Immun / Teri / Sezgi", "Иммунная / Кожа / Органы чувств"),
                LocalizedText("Keratinocyte / Lymphocyte / Rod", "Keratinotsit / Limfotsit / Tayoqcha", "Кератиноцит / Лимфоцит / Палочка"),
                LocalizedText("Reticular mesh / Keratin", "Retikulyar toʻr / Keratin", "Ретикулярная сеть / Кератин"),
                LocalizedText("Germinal center / Papilla / Retina", "Germinal markaz / Soʻrgʻich / Toʻr parda", "Центр размножения / Сосочек / Сетчатка"),
                LocalizedText("Lymph node / Skin / Eye / Ear", "Limfa tuguni / Teri / Koʻz / Quloq", "Лимфоузел / Кожа / Глаз / Ухо")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which lymphoid organ contains Hassall's corpuscles and lacks afferent lymphatics?", "Qaysi limfoid aʼzoda Gassal tanachalari bor va afferent limfa yoʻli yoʻq?", "Какой лимфоидный орган содержит тельца Гассаля и не имеет афферентной лимфы?"),
                listOf(
                    LocalizedText("Thymus", "Timus (ayrisimon bez)", "Тимус"),
                    LocalizedText("Lymph node", "Limfa tuguni", "Лимфоузел"),
                    LocalizedText("Spleen", "Taloq", "Селезёнка"),
                    LocalizedText("Palatine tonsil", "Tanglay bodomcha bezi", "Нёбная миндалина")
                ),
                0,
                LocalizedText("Thymic epithelial reticular cells form Hassall's corpuscles in the medulla.", "Timus miya qavatida Gassal tanachalari joylashgan.", "Тельца Гассаля образуются из эпителиоретикулярных клеток мозгового вещества тимуса.")
            )
        )
    )

    val allTopics: List<TopicDetail> = TopicLibraryDataPart1.topics + topics

    fun findByCategory(category: HistologyCategory): TopicDetail =
        allTopics.find { it.category == category } ?: allTopics.first()
}
