package com.example.data

import com.example.model.HierarchyBreakdown
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.QuickCheckQuestion
import com.example.model.TopicDetail

object TopicLibraryDataPart1 {

    val topics: List<TopicDetail> = listOf(
        TopicDetail(
            category = HistologyCategory.GENERAL_HISTOLOGY,
            primarySpecimenId = "spec_histotech",
            introduction = LocalizedText(
                "General histology studies how biological tissues are prepared, stained, and examined under light and electron microscopy—from biopsy fixation to coverslipping and artifact recognition.",
                "Umumiy gistologiya biologik toʻqimalarni yorugʻlik va elektron mikroskopiya uchun tayyorlash, boʻyash hamda artefaktlarni farqlash usullarini oʻrganadi.",
                "Общая гистология изучает методы подготовки, окраски и микроскопического анализа тканей — от фиксации биопсии до распознавания артефактов."
            ),
            classification = listOf(
                LocalizedText("Light Microscopy (brightfield, phase-contrast, fluorescence, confocal)", "Yorugʻlik mikroskopiyasi (yorugʻ maydon, faza-kontrast, fluoressent)", "Световая микроскопия (светлопольная, фазово-контрастная, флуоресцентная)"),
                LocalizedText("Electron Microscopy (TEM ultrastructure, SEM surface 3D)", "Elektron mikroskopiya (TEM ultratuzilma, SEM sirt)", "Электронная микроскопия (ТЭМ ультраструктура, СЭМ поверхность)"),
                LocalizedText("Routine & Special Stains (H&E, PAS, Masson trichrome, Verhoeff, silver)", "Asosiy va maxsus boʻyoqlar (G&E, PAS, Masson, Verhoeff, kumush)", "Рутинные и спец. окраски (Г&Э, ШИК, трихром по Массону, Верхофф, серебро)"),
                LocalizedText("Immunohistochemistry (IHC) & in situ hybridization", "Immunogistoximiya (IGX) va gibridizatsiya", "Иммуногистохимия (ИГХ) и гибридизация in situ")
            ),
            characteristics = listOf(
                LocalizedText("Fixation (10% neutral buffered formalin) halts autolysis by cross-linking proteins.", "Fiksatsiya (10% formalin) oqsillarni bogʻlab autolizni toʻxtatadi.", "Фиксация (10% забуференный формалин) останавливает аутолиз сшивкой белков."),
                LocalizedText("Graded alcohols dehydrate; xylene clears; paraffin embeds for 4–6 µm microtomy.", "Spirtlar degidratatsiya qiladi, ksilol yoritadi, parafin 4–6 mkm kesma uchun qotiradi.", "Спирты обезвоживают, ксилол просветляет, парафин позволяет резать 4–6 мкм."),
                LocalizedText("Hematoxylin (basic dye) stains acidic DNA/rRNA purple-blue; eosin (acidic) stains proteins pink.", "Gematoksilin kislotali DNK/rRNKni binafshaga, eozin oqsillarni pushtiga boʻyaydi.", "Гематоксилин красит ДНК/рРНК в фиолетово-синий, эозин белки — в розовый.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Nucleus (basophilic euchromatin vs heterochromatin)", "Yadro (euxromatin va geteroxromatin)", "Ядро (эухроматин и гетерохроматин)"),
                LocalizedText("Ribosome-rich cytoplasm (basophilic, e.g., plasma cells)", "Ribosomaga boy bazofil sitoplazma", "Базофильная цитоплазма, богатая рибосомами"),
                LocalizedText("Mitochondria-rich cytoplasm (eosinophilic, e.g., parietal cells)", "Mitoxondriyaga boy eozinofil sitoplazma", "Эозинофильная цитоплазма, богатая митохондриями")
            ),
            importantStructures = listOf(
                LocalizedText("Microtome blade & paraffin ribbon", "Mikrotom pichogʻi va parafin lenta", "Нож микротома и парафиновая лента"),
                LocalizedText("Common artifacts: shrinkage cleft, chatter, tissue fold, air bubble", "Artefaktlar: qisqarish yorigʻi, tebranish izi, burma, havo pufagi", "Артефакты: усадочная щель, полосы ножа, складка, пузырёк воздуха"),
                LocalizedText("Objective numerical aperture (NA) governs true optical resolution", "Obyektiv sonli aperturasi (NA) optik ajratishni belgilaydi", "Числовая апертура объектива (NA) определяет разрешение")
            ),
            functions = listOf(
                LocalizedText("Preserve native tissue architecture for accurate diagnostic interpretation.", "Toʻqima tuzilishini aniq baholash uchun tabiiy holatda saqlash.", "Сохранение структуры ткани для точной морфологической оценки."),
                LocalizedText("Localize specific carbohydrates (PAS), collagen (Masson), or antigens (IHC).", "Uglevod (PAS), kollagen (Masson) yoki antigenlarni (IGX) aniqlash.", "Выявление углеводов (ШИК), коллагена (Массон) и антигенов (ИГХ).")
            ),
            identificationTips = listOf(
                LocalizedText("Air bubbles show crisp dark refractive rings under coverslips.", "Havo pufaklari aniq qora sindiruvchi halqaga ega.", "Пузырьки воздуха имеют чёткий тёмный преломляющий контур."),
                LocalizedText("Folds appear as double-thick, hyper-stained linear bands.", "Burmalar ikki baravar qalin toʻq chiziq koʻrinishida boʻladi.", "Складки выглядят как перекрашенные двойные тёмные полосы."),
                LocalizedText("Empty lipid spaces reflect xylene dissolution during processing.", "Boʻsh yogʻ vakuolalari ksilolda erib ketish natijasidir.", "Пустые вакуоли липидов — следствие растворения в ксилоле.")
            ),
            examFacts = listOf(
                LocalizedText("Limit of brightfield light microscope resolution is ~0.2 µm (Abbe equation).", "Yorugʻlik mikroskopi ajratish chegarasi ~0.2 mkm.", "Предел разрешения светового микроскопа ~0.2 мкм."),
                LocalizedText("Frozen sections skip dehydration/embedding for rapid intraoperative biopsy.", "Muzlatilgan kesmalar shoshilinch operatsiya ichi diagnostikasida ishlatiladi.", "Криостатные срезы применяют для срочной интраоперационной биопсии.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Tissue section", "Toʻqima kesmasi", "Гистологический срез"),
                LocalizedText("Stained cell profiles", "Boʻyalgan hujayralar", "Окрашенные клетки"),
                LocalizedText("Extracellular stains (PAS/Masson)", "Matritsa boʻyoqlari", "Окраска матрикса"),
                LocalizedText("Paraffin-embedded block", "Parafin bloki", "Парафиновый блок"),
                LocalizedText("Whole organ biopsy", "Aʼzo biopsiyasi", "Биопсия органа")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Why do mature adipocytes look empty in routine paraffin H&E sections?", "Nima uchun yetuk adipotsitlar oddiy parafin G&E kesmalarida boʻsh koʻrinadi?", "Почему зрелые адипоциты выглядят пустыми на парафиновых срезах Г&Э?"),
                listOf(
                    LocalizedText("Lipids dissolve in alcohol/xylene during clearing", "Lipidlar spirt va ksilolda erib ketadi", "Липиды растворяются в спиртах и ксилоле при проводке"),
                    LocalizedText("Hematoxylin destroys lipid membranes", "Gematoksilin lipidni yemiradi", "Гематоксилин разрушает липиды"),
                    LocalizedText("Adipocytes contain only water", "Adipotsitlarda faqat suv bor", "Адипоциты содержат только воду"),
                    LocalizedText("Formalin evaporates neutral fats", "Formalin yogʻni bugʻlatadi", "Формалин испаряет жиры")
                ),
                0,
                LocalizedText("Dehydrating alcohols and clearing xylene extract neutral triglycerides, leaving a thin cytoplasmic rim.", "Spirtlar va ksilol triglitseridlarni eritib, faqat yupqa chet halqani qoldiradi.", "Обезвоживающие спирты и ксилол вымывают триглицериды, оставляя тонкий ободок цитоплазмы.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.EPITHELIAL,
            primarySpecimenId = "spec_epithelium",
            introduction = LocalizedText(
                "Epithelial tissue consists of tightly apposed, polarized cells forming protective sheets lining cavities/surfaces and constituting exocrine and endocrine glands.",
                "Epitelial toʻqima boʻshliqlarni qoplovchi va bezlarni hosil qiluvchi zich joylashgan qutblangan hujayralardan iborat.",
                "Эпителиальная ткань состоит из плотно сомкнутых поляризованных клеток, выстилающих поверхности и формирующих железы."
            ),
            classification = listOf(
                LocalizedText("Simple: squamous, cuboidal, columnar, pseudostratified ciliated", "Bir qavatli: yassi, kubsimon, ustunsimon, koʻp qatorli kiprikli", "Однослойный: плоский, кубический, цилиндрический, псевдомногослойный"),
                LocalizedText("Stratified: squamous (keratinized/non), cuboidal, columnar, transitional (urothelium)", "Koʻp qavatli: yassi (muguzlanuvchi/muguzlanmaydigan), kubsimon, ustunsimon, oʻtuvchi", "Многослойный: плоский (ороговевающий/неороговевающий), кубический, цилиндрический, переходный"),
                LocalizedText("Glandular: exocrine (merocrine, apocrine, holocrine) & endocrine", "Bezli: ekzokrin (merokrin, apokrin, golokrin) va endokrin", "Железистый: экзокринный (мерокринный, апокринный, голокринный) и эндокринный")
            ),
            characteristics = listOf(
                LocalizedText("Avascular — nourished by diffusion across basement membrane from lamina propria.", "Qon tomirsiz — bazal membrana orqali diffuziya bilan oziqlanadi.", "Лишён сосудов — питается диффузно через базальную мембрану."),
                LocalizedText("Strong apical-basal polarity maintained by tight junctions (zonula occludens).", "Zich birikmalar taʼminlaydigan apikal-bazal qutblanish.", "Чёткая апико-базальная полярность благодаря плотным контактам."),
                LocalizedText("High mitotic renewal from basal stem cells.", "Bazal oʻzak hujayralardan tez yangilanish.", "Высокая регенерация за счёт базальных стволовых клеток.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Enterocytes / absorptive columnar cells", "Enterotsitlar (soʻruvchi hujayralar)", "Энтероциты (всасывающие клетки)"),
                LocalizedText("Goblet cells (unicellular mucin glands)", "Qadahsimon hujayralar", "Бокаловидные клетки"),
                LocalizedText("Ciliated pseudostratified & umbrella (urothelial) cells", "Kiprikli va soyabonsimon (uroteliy) hujayralar", "Реснитчатые и зонтичные клетки уротелия")
            ),
            importantStructures = listOf(
                LocalizedText("Apical specializations: microvilli (actin), cilia (9+2 microtubules), stereocilia", "Apikal tuzilmalar: mikrovorsinka, kiprik, stereotsiliya", "Апикальные структуры: микроворсинки, реснички (9+2), стереоцилии"),
                LocalizedText("Junctions: tight, adherens, desmosomes, gap junctions, hemidesmosomes", "Birikmalar: zich, tutashtiruvchi, desmosoma, tirqishli, yarimdesmosoma", "Контакты: плотные, адгезивные, десмосомы, щелевые, полудесмосомы"),
                LocalizedText("Basement membrane (basal lamina + reticular lamina)", "Bazal membrana (bazal va retikulyar plastinka)", "Базальная мембрана (базальная и ретикулярная пластинки)")
            ),
            functions = listOf(
                LocalizedText("Barrier protection, selective absorption, transcellular transport, and secretion.", "Himoya, tanlab soʻrilish, tashish va sekretsiya.", "Защита, избирательное всасывание, транспорт и секреция."),
                LocalizedText("Sensory reception (neuroepithelium) and mucociliary clearance.", "Sezgi qabul qilish va mukotsiliar tozalash.", "Сенсорное восприятие и мукоцилиарный клиренс.")
            ),
            identificationTips = listOf(
                LocalizedText("Classify stratified epithelia by the shape of the most superficial apical layer.", "Koʻp qavatli epiteliyni eng ustki qavat shakliga qarab aniqlang.", "Многослойный эпителий классифицируют по форме поверхностного слоя."),
                LocalizedText("Pseudostratified cells ALL touch the basement membrane despite staggered nuclei.", "Koʻp qatorli epiteliyning barcha hujayralari bazal membranaga tegadi.", "В псевдомногослойном эпителии все клетки касаются базальной мембраны.")
            ),
            examFacts = listOf(
                LocalizedText("Kartagener syndrome disrupts axonemal dynein arms causing immotile cilia.", "Kartagener sindromida dinein yetishmasligi kipriklarni falajlaydi.", "Синдром Картагенера нарушает динеиновые ручки ресничек."),
                LocalizedText("Pemphigus vulgaris targets desmoglein-3 (desmosomes), causing intraepidermal blisters.", "Pemfigus vulgaris desmoglein-3 ni zararlaydi.", "Вульгарная пузырчатка поражает десмоглеин-3 десмосом.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Simple columnar epithelium", "Bir qavatli ustunsimon epiteliy", "Однослойный цилиндрический эпителий"),
                LocalizedText("Enterocyte & goblet cell", "Enterotsit va qadahsimon hujayra", "Энтероцит и бокаловидная клетка"),
                LocalizedText("Basement membrane", "Bazal membrana", "Базальная мембрана"),
                LocalizedText("Microvillous brush border", "Choʻtkasimon hoshiya", "Щёточная каёмка"),
                LocalizedText("Small intestine mucosa", "Ingichka ichak shilliq qavati", "Слизистая тонкой кишки")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which junction forms an impermeable seal preventing paracellular leakage?", "Qaysi birikma hujayralararo sizib oʻtishni toʻsadi?", "Какой контакт предотвращает межклеточную утечку?"),
                listOf(
                    LocalizedText("Tight junction (zonula occludens)", "Zich birikma (zonula occludens)", "Плотный контакт (zonula occludens)"),
                    LocalizedText("Gap junction", "Tirqishli birikma", "Щелевой контакт"),
                    LocalizedText("Hemidesmosome", "Yarimdesmosoma", "Полудесмосома"),
                    LocalizedText("Desmosome", "Desmosoma", "Десмосома")
                ),
                0,
                LocalizedText("Claudin and occludin strands create the apical paracellular barrier.", "Klaudin va okklyudin tolalari apikal toʻsiqni hosil qiladi.", "Нити клаудинов и окклюдина формируют непроницаемый барьер.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.CONNECTIVE,
            primarySpecimenId = "spec_connective",
            introduction = LocalizedText(
                "Connective tissue provides structural, metabolic, and immune support via sparse cells dispersed inside abundant extracellular matrix (fibers + ground substance).",
                "Biriktiruvchi toʻqima moʻl hujayralararo matritsa (tolalar va asosiy modda) ichidagi hujayralar orqali tayanch, oziqlanish va himoyani taʼminlaydi.",
                "Соединительная ткань обеспечивает опору, питание и защиту за счёт клеток в обильном внеклеточном матриксе."
            ),
            classification = listOf(
                LocalizedText("Loose (areolar), Dense regular (tendons/ligaments), Dense irregular (dermis)", "Gʻovak, zich tartibli (pay/bogʻlam), zich tartibsiz (derma)", "Рыхлая, плотная оформленная (сухожилия), плотная неоформленная (дерма)"),
                LocalizedText("Elastic tissue (ligamentum flavum), Reticular tissue (lymphoid stroma)", "Elastik va retikulyar toʻqima", "Эластическая и ретикулярная ткани"),
                LocalizedText("Adipose: white (unilocular) & brown (multilocular thermogenic)", "Yogʻ toʻqimasi: oq va qoʻngʻir", "Жировая: белая (однокапельная) и бурая (многокапельная)")
            ),
            characteristics = listOf(
                LocalizedText("Dominated by ECM rather than tightly packed cells.", "Zich hujayralardan koʻra matritsa ustunlik qiladi.", "Преобладает внеклеточный матрикс над клетками."),
                LocalizedText("Richly vascularized (except cartilage) and innervated.", "Qon tomirlarga boy (togʻaydan tashqari).", "Хорошо васкуляризирована (кроме хряща).")
            ),
            mainCellTypes = listOf(
                LocalizedText("Fibroblasts / myofibroblasts (ECM synthesis & wound contraction)", "Fibroblastlar / miofibroblastlar", "Фибробласты / миофибробласты"),
                LocalizedText("Macrophages (phagocytosis), Mast cells (histamine/heparin)", "Makrofaglar, semiz hujayralar", "Макрофаги, тучные клетки"),
                LocalizedText("Plasma cells (clock-face nucleus, antibodies) & Adipocytes", "Plazmatik hujayralar va adipotsitlar", "Плазматические клетки и адипоциты")
            ),
            importantStructures = listOf(
                LocalizedText("Collagen types I, II, III (reticular), IV (basal lamina)", "Kollagen I, II, III, IV turlari", "Коллаген I, II, III и IV типов"),
                LocalizedText("Elastic fibers (elastin + fibrillin-1)", "Elastik tolalar", "Эластические волокна (эластин + фибриллин-1)"),
                LocalizedText("Glycosaminoglycans (hyaluronan) & proteoglycans", "Glikozaminoglikanlar va proteoglikanlar", "Гликозаминогликаны и протеогликаны")
            ),
            functions = listOf(
                LocalizedText("Mechanical binding, nutrient diffusion, immune defense, and fat energy storage.", "Mexanik bogʻlash, diffuziya, immun himoya va energiya zaxirasi.", "Опора, диффузия, иммунная защита и запас энергии.")
            ),
            identificationTips = listOf(
                LocalizedText("Dense regular shows parallel wavy collagen with flattened tenocyte nuclei.", "Zich tartiblida parallel kollagen va yassi yadrolar koʻrinadi.", "В плотной оформленной ткани пучки параллельны."),
                LocalizedText("Mast cell granules stain purple (metachromasia) with toluidine blue.", "Semiz hujayra toluidin koʻk bilan metaxromatik binafsha boʻyaladi.", "Гранулы тучных клеток метахроматичны при окраске толуидиновым синим.")
            ),
            examFacts = listOf(
                LocalizedText("Marfan syndrome results from FBN1 (fibrillin-1) mutations affecting elastic fibers.", "Marfan sindromi FBN1 gen mutatsiyasidan kelib chiqadi.", "Синдром Марфана вызван мутацией гена фибриллина-1 (FBN1)."),
                LocalizedText("Vitamin C deficiency impairs prolyl/lysyl hydroxylase, causing weak collagen (scurvy).", "C vitamini yetishmovchiligi kollagen gidroksillanishini buzadi (singa).", "Дефицит витамина C нарушает гидроксилирование коллагена (цинга).")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Loose areolar tissue", "Gʻovak biriktiruvchi toʻqima", "Рыхлая соединительная ткань"),
                LocalizedText("Fibroblast & mast cell", "Fibroblast va semiz hujayra", "Фибробласт и тучная клетка"),
                LocalizedText("Collagen/elastin & GAG gel", "Kollagen/elastin va GAG", "Коллаген, эластин и ГАГ"),
                LocalizedText("Collagen fiber bundle", "Kollagen tolalar tutami", "Пучок коллагена"),
                LocalizedText("Dermis / lamina propria", "Derma / xususiy plastinka", "Дерма / собственная пластинка")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which collagen type forms delicate silver-staining reticular networks in lymph nodes?", "Qaysi kollagen turi limfa tugunida kumushlanuvchi retikulyar toʻr hosil qiladi?", "Какой тип коллагена образует ретикулярную сеть лимфоузлов?"),
                listOf(
                    LocalizedText("Type III collagen", "III tur kollagen", "Коллаген III типа"),
                    LocalizedText("Type I collagen", "I tur kollagen", "Коллаген I типа"),
                    LocalizedText("Type II collagen", "II tur kollagen", "Коллаген II типа"),
                    LocalizedText("Type IV collagen", "IV tur kollagen", "Коллаген IV типа")
                ),
                0,
                LocalizedText("Reticular fibers are thin type III collagen fibrils supporting soft lymphoid/hematopoietic organs.", "Retikulyar tolalar III tur kollagendan tuzilgan.", "Ретикулярные волокна состоят из коллагена III типа.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.CARTILAGE_BONE,
            primarySpecimenId = "spec_cartilage",
            introduction = LocalizedText(
                "Cartilage and bone are specialized skeletal connective tissues engineered to absorb compression, transmit loads, and protect vital organs.",
                "Togʻay va suyak toʻqimalari siqilishni yutuvchi, yuk koʻtaruvchi va ichki aʼzolarni himoyalovchi ixtisoslashgan skelet toʻqimalaridir.",
                "Хрящ и кость — специализированные скелетные ткани, выдерживающие сжатие и механические нагрузки."
            ),
            classification = listOf(
                LocalizedText("Cartilage: hyaline (type II), elastic (ear/epiglottis), fibrocartilage (IV disc, no perichondrium)", "Togʻay: gialin, elastik, tolali (perixondriysiz)", "Хрящ: гиалиновый, эластический, волокнистый (без надхрящницы)"),
                LocalizedText("Bone: woven (immature) vs lamellar (compact osteon & spongy trabecular)", "Suyak: toʻrsimon (yosh) va plastinkali (zich osteon, gʻovak)", "Кость: грубоволокнистая и пластинчатая (компактная/губчатая)"),
                LocalizedText("Ossification: intramembranous (flat skull) vs endochondral (long bones)", "Ossifikatsiya: toʻgʻridan-toʻgʻri va endoxondral", "Остеогенез: перепончатый (десмальный) и энхондральный")
            ),
            characteristics = listOf(
                LocalizedText("Cartilage is avascular and grows appositionally (perichondrium) and interstitially (isogenous groups).", "Togʻay tomirsiz, appozitsion va interstitsial oʻsadi.", "Хрящ лишён сосудов и растёт аппозиционно и интерстициально."),
                LocalizedText("Bone is vascular, hydroxyapatite-mineralized, and remodeled continuously by BMUs.", "Suyak tomirli, gidroksiapatitli va doim qayta quriladi.", "Кость васкуляризирована, минерализована гидроксиапатитом и ремоделируется.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Chondroblasts / Chondrocytes (cartilage matrix)", "Xondroblast va xondrotsitlar", "Хондробласты и хондроциты"),
                LocalizedText("Osteoblasts (osteoid synthesis), Osteocytes (mechanosensing in lacunae)", "Osteoblast va osteotsitlar", "Остеобласты и остеоциты"),
                LocalizedText("Osteoclasts (multinucleated macrophage-derived bone resorbers)", "Osteoklastlar (koʻp yadroli)", "Остеокласты (многоядерные резорбенты)")
            ),
            importantStructures = listOf(
                LocalizedText("Haversian (central) & Volkmann (perforating) canals", "Gavers va Volkman kanallari", "Гаверсовы и фолькмановские каналы"),
                LocalizedText("Canaliculi linking osteocytes via gap junctions", "Osteotsitlarni bogʻlovchi kanalchalar", "Канальцы с щелевыми контактами между остеоцитами"),
                LocalizedText("Epiphyseal growth plate zones (reserve → proliferative → hypertrophic → calcified → ossification)", "Epifizar oʻsish plastinkasi zonalari", "Зоны эпифизарной пластинки роста")
            ),
            functions = listOf(
                LocalizedText("Low-friction joints, airway patency, structural levers, calcium homeostasis, and marrow housing.", "Boʻgʻim silliqligi, tayanch, kalsiy almashinuvi va ilik himoyasi.", "Скольжение суставов, опора, обмен кальция и защита костного мозга.")
            ),
            identificationTips = listOf(
                LocalizedText("Look for glassy blue-purple matrix and lacunae → hyaline cartilage.", "Shishasimon koʻk-binafsha matritsa va lakunalar — gialin togʻay.", "Стекловидный сине-фиолетовый матрикс — гиалиновый хрящ."),
                LocalizedText("Look for bullseye concentric rings → compact bone osteon.", "Konsentrik halqalar — zich suyak osteoni.", "Концентрические кольца — остеон компактной кости.")
            ),
            examFacts = listOf(
                LocalizedText("Fibrocartilage lacks perichondrium and combines type I + II collagen.", "Tolali togʻayda perixondriy yoʻq, I+II kollagen bor.", "Волокнистый хрящ не имеет надхрящницы и содержит коллаген I и II."),
                LocalizedText("PTH stimulates osteoblasts to express RANKL, activating osteoclasts.", "Paratgormon osteoblast orqali RANKL ishlab osteoklastni faollashtiradi.", "Паратгормон через RANKL остеобластов активирует остеокласты.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Compact lamellar bone", "Zich plastinkali suyak", "Компактная кость"),
                LocalizedText("Osteocyte", "Osteotsit", "Остеоцит"),
                LocalizedText("Mineralized type I osteoid", "Minerallashgan I tur osteoid", "Минерализованный остеоид"),
                LocalizedText("Osteon (Haversian system)", "Osteon (Gavers tizimi)", "Остеон (гаверсова система)"),
                LocalizedText("Femoral diaphysis", "Son suyagi diafizi", "Диафиз бедренной кости")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which bone cell is multinucleated and occupies Howship's lacunae?", "Qaysi suyak hujayrasi koʻp yadroli va Xauship lakunasida joylashadi?", "Какая клетка кости многоядерна и лежит в лакунах Хаушипа?"),
                listOf(
                    LocalizedText("Osteoclast", "Osteoklast", "Остеокласт"),
                    LocalizedText("Osteoblast", "Osteoblast", "Остеобласт"),
                    LocalizedText("Osteocyte", "Osteotsit", "Остеоцит"),
                    LocalizedText("Chondroblast", "Xondroblast", "Хондробласт")
                ),
                0,
                LocalizedText("Osteoclasts arise from fused monocyte precursors and acidify the ruffled border to resorb bone.", "Osteoklastlar monotsitlardan hosil boʻlib suyakni rezorbsiya qiladi.", "Остеокласты образуются из моноцитов и резорбируют кость.")
            )
        ),
        TopicDetail(
            category = HistologyCategory.BLOOD,
            primarySpecimenId = "spec_blood",
            introduction = LocalizedText(
                "Blood is a specialized fluid connective tissue comprising formed elements suspended in plasma, continuously renewed by bone marrow hematopoiesis.",
                "Qon — plazmada erigan shaklli elementlardan iborat suyuq biriktiruvchi toʻqima boʻlib, suyak iligida doim yangilanadi.",
                "Кровь — жидкая соединительная ткань из плазмы и форменных элементов, постоянно обновляемая в костном мозге."
            ),
            classification = listOf(
                LocalizedText("Erythrocytes (RBCs, ~7.5 µm histological ruler)", "Eritrotsitlar (~7.5 mkm oʻlchov birligi)", "Эритроциты (~7.5 мкм эталон)"),
                LocalizedText("Granulocytes: Neutrophils, Eosinophils, Basophils", "Granulotsitlar: neytrofil, eozinofil, bazofil", "Гранулоциты: нейтрофилы, эозинофилы, базофилы"),
                LocalizedText("Agranulocytes: Lymphocytes, Monocytes; plus Platelets", "Agranulotsitlar: limfotsit, monotsit; trombotsitlar", "Агранулоциты: лимфоциты, моноциты; тромбоциты")
            ),
            characteristics = listOf(
                LocalizedText("Leukocyte mnemonic (most to least): Never Let Monkeys Eat Bananas (N-L-M-E-B).", "Leykotsit kamayish tartibi: Neytrofil > Limfotsit > Monotsit > Eozinofil > Bazofil.", "Порядок лейкоцитов: Нейтрофилы > Лимфоциты > Моноциты > Эозинофилы > Базофилы."),
                LocalizedText("Wright–Giemsa highlights nuclear chromatin, acidic pink eosinophil granules, and basic purple basophil granules.", "Rayt–Gimza boʻyash yadro va granulalarni aniq koʻrsatadi.", "Окраска по Райту–Гимзе выявляет гранулы и ядра.")
            ),
            mainCellTypes = listOf(
                LocalizedText("Neutrophil (3–5 lobes, bacterial phagocytosis)", "Neytrofil (3–5 boʻlak, bakteriya fagositozi)", "Нейтрофил (3–5 сегментов, фагоцитоз)"),
                LocalizedText("Eosinophil (bilobed, bright red granules, parasites/allergy)", "Eozinofil (ikki boʻlak, yorqin qizil granulalar)", "Эозинофил (2 доли, яркие красные гранулы)"),
                LocalizedText("Basophil (S-shaped obscured nucleus, histamine)", "Bazofil (toʻq binafsha granulalar, gistamin)", "Базофил (тёмные гранулы гистамина)"),
                LocalizedText("Lymphocyte (round dense nucleus) & Monocyte (kidney-shaped nucleus)", "Limfotsit va monotsit", "Лимфоцит и моноцит (бобовидное ядро)")
            ),
            importantStructures = listOf(
                LocalizedText("Red bone marrow sinusoids & megakaryocytes", "Qizil suyak iligi sinusoidlari va megakariotsitlar", "Синусоиды красного костного мозга и мегакариоциты"),
                LocalizedText("Platelet alpha and dense granules", "Trombotsit alfa va zich granulalari", "Альфа- и плотные гранулы тромбоцитов")
            ),
            functions = listOf(
                LocalizedText("Gas transport, innate/adaptive immunity, hemostasis, thermoregulation, and buffering.", "Gaz tashish, immunitet, gemostaz va bufer tizimi.", "Транспорт газов, иммунитет, гемостаз и буферная роль.")
            ),
            identificationTips = listOf(
                LocalizedText("Use an RBC (~7.5 µm) as a built-in ruler on smears.", "Eritrotsit (~7.5 mkm) ni oʻlchagich sifatida ishlating.", "Используйте эритроцит (~7.5 мкм) как масштабную линейку."),
                LocalizedText("Monocytes are the largest circulating WBCs (15–20 µm).", "Monotsitlar qondagi eng yirik leykotsitlardir.", "Моноциты — самые крупные лейкоциты крови (15–20 мкм).")
            ),
            examFacts = listOf(
                LocalizedText("Left shift = increased band neutrophils in acute bacterial infection.", "Chapga siljish — oʻtkir infeksiyada tayoqchayadroli neytrofillar oshishi.", "Сдвиг влево — рост палочкоядерных нейтрофилов при инфекции."),
                LocalizedText("Reticulocytes retain residual rRNA indicating active erythropoiesis.", "Retikulotsitlar faol eritropoez belgisidir.", "Ретикулоциты содержат остаточную рРНК и отражают эритропоэз.")
            ),
            hierarchy = HierarchyBreakdown(
                LocalizedText("Fluid connective tissue (blood)", "Suyuq biriktiruvchi toʻqima (qon)", "Жидкая ткань (кровь)"),
                LocalizedText("Erythrocyte / Neutrophil", "Eritrotsit / Neytrofil", "Эритроцит / Нейтрофил"),
                LocalizedText("Plasma (water + albumin/fibrinogen)", "Plazma", "Плазма (белки, вода)"),
                LocalizedText("Buffy coat & rouleaux", "Leykotsitar qatlam", "Лейкотромбоцитарный слой"),
                LocalizedText("Vascular system & bone marrow", "Qon tomirlar va suyak iligi", "Сосудистое русло и костный мозг")
            ),
            quickCheck = QuickCheckQuestion(
                LocalizedText("Which leukocyte typically shows a bilobed nucleus and bright red-orange specific granules?", "Qaysi leykotsit ikki boʻlakli yadro va yorqin qizil granulalarga ega?", "Какой лейкоцит имеет двудольное ядро и ярко-розовые гранулы?"),
                listOf(
                    LocalizedText("Eosinophil", "Eozinofil", "Эозинофил"),
                    LocalizedText("Neutrophil", "Neytrofil", "Нейтрофил"),
                    LocalizedText("Monocyte", "Monotsit", "Моноцит"),
                    LocalizedText("Lymphocyte", "Limfotsit", "Лимфоцит")
                ),
                0,
                LocalizedText("Eosinophils combat helminth parasites and modulate allergic inflammation.", "Eozinofillar gelmint va allergik jarayonlarda qatnashadi.", "Эозинофилы борются с гельминтами и аллергией.")
            )
        )
    )
}
