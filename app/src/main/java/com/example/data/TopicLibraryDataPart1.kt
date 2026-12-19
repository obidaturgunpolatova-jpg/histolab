package com.example.data

import com.example.model.HierarchyBreakdown
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.QuickCheckQuestion
import com.example.model.TopicDetail

object TopicLibraryDataPart1 {
    val topics: List<TopicDetail> = listOf(
        TopicDetail(
            category = HistologyCategory.EPITHELIAL,
            primarySpecimenId = "spec_epithelium",
            introduction = LocalizedText(
                "Epithelial tissue forms continuous sheets of tightly joined cells that line body surfaces, hollow cavities, and exocrine or endocrine glands. It exhibits strict apical-basal polarity and receives nutrients by diffusion across an underlying basement membrane.",
                "Epitelial toʻqima tana sirtlari, ichi boʻsh aʼzolar va bezlarni qoplovchi zich birikkan hujayra qatlamlaridan iborat. U qatʼiy apikal-bazal qutblanishga ega boʻlib, ozuqa moddalarini bazal membrana orqali diffuziya yoʻli bilan oladi."
            ),
            hierarchy = HierarchyBreakdown(
                tissue = LocalizedText("Epithelial tissue (avascular lining sheet)", "Epitelial toʻqima (qon tomirsiz qoplama qavat)"),
                cell = LocalizedText("Enterocyte, goblet cell, basal cell", "Enterotsit, qadahsimon hujayra, bazal hujayra"),
                matrix = LocalizedText("Minimal intercellular space; thin basal lamina", "Minimal hujayralararo boʻshliq; yupqa bazal lamina"),
                structure = LocalizedText("Brush border (microvilli), tight junctions, desmosomes", "Choʻtkasimon hoshiya (mikrovorsinkalar), zich tutashmalar"),
                organ = LocalizedText("Small intestine mucosa, epidermis, renal tubules", "Ingichka ichak shilliq qavati, epidermis, buyrak kanalchalari")
            ),
            classification = listOf(
                LocalizedText("Simple squamous (endothelium, alveoli) — diffusion", "Bir qavatli yassi (endoteliy, alveolalar) — diffuziya"),
                LocalizedText("Simple cuboidal (thyroid follicles, ducts) — secretion", "Bir qavatli kubsimon (qalqonsimon bez follikulalari) — sekretsiya"),
                LocalizedText("Simple columnar (intestine, stomach) — absorption", "Bir qavatli ustunsimon (ichak, oshqozon) — soʻrilish"),
                LocalizedText("Pseudostratified ciliated columnar (trachea) — mucociliary clearance", "Koʻp qatorli kiprikli (traxeya) — shilliq-kiprikli tozalash"),
                LocalizedText("Stratified squamous (skin, esophagus) — protection", "Koʻp qavatli yassi (teri, qiziloʻngach) — himoya"),
                LocalizedText("Transitional epithelium / urothelium (bladder) — distensibility", "Oʻtuvchi epiteliy / uroteliy (qovuq) — choʻziluvchanlik")
            ),
            characteristics = listOf(
                LocalizedText("Tightly packed cells with negligible extracellular matrix", "Minimal hujayralararo matritsali zich joylashgan hujayralar"),
                LocalizedText("Distinct apical, lateral, and basal membrane domains", "Aniq apikal, lateral va bazal membrana qismlari"),
                LocalizedText("Avascular; nourished by capillaries in the lamina propria", "Qon tomirsiz; xususiy plastinka kapillyarlari orqali oziqlanadi"),
                LocalizedText("High regenerative capacity driven by basal stem cells", "Bazal ildiz hujayralar hisobiga yuqori regeneratsiya qobiliyati")
            ),
            mainCellTypes = listOf(
                LocalizedText("Absorptive enterocytes with actin-core microvilli", "Aktin oʻzakli mikrovorsinkalarga ega soʻruvchi enterotsitlar"),
                LocalizedText("Goblet cells synthesizing protective mucin glycoproteins", "Himoya mutsin glikoproteinlarini sintezlovchi qadahsimon hujayralar"),
                LocalizedText("Ciliated respiratory cells moving surface mucus", "Shilliqni harakatlantiruvchi kiprikli nafas yoʻli hujayralari")
            ),
            importantStructures = listOf(
                LocalizedText("Basement membrane (basal lamina + reticular lamina)", "Bazal membrana (bazal lamina + retikular lamina)"),
                LocalizedText("Tight junctions (zonula occludens) sealing paracellular gaps", "Zich tutashmalar (zonula occludens)"),
                LocalizedText("Microvilli, stereocilia, and motile cilia (9+2 axoneme)", "Mikrovorsinkalar, stereotsiliyalar va harakatchan kipriklar")
            ),
            functions = listOf(
                LocalizedText("Physical, chemical, and microbial barrier protection", "Mexanik, kimyoviy va mikroblardan himoya toʻsigʻi"),
                LocalizedText("Selective nutrient absorption and ion transport", "Tanlab soʻrish va ion tashish"),
                LocalizedText("Secretion of mucus, enzymes, and hormones", "Shilliq, fermentlar va gormonlar sekretsiyasi"),
                LocalizedText("Gas diffusion across thin squamous interfaces", "Yupqa yassi qatlamlar orqali gaz almashinuvi")
            ),
            identificationTips = listOf(
                LocalizedText("Always locate a free lumen or surface edge first.", "Avvalo erkin boʻshliq (lyumen) yoki tashqi sirt chegarasini toping."),
                LocalizedText("Count cell layers reaching the basement membrane, not nuclear rows.", "Yadro qatorlarini emas, bazal membranaga yetib boruvchi hujayra qavatlarini sanang."),
                LocalizedText("Look at the shape of the most superficial cell layer to name stratified types.", "Koʻp qavatli epiteliyni nomlash uchun eng ustki hujayra shaklini koʻring.")
            ),
            quickCheck = QuickCheckQuestion(
                prompt = LocalizedText(
                    "Which epithelial specialization directly expands the absorptive surface area of intestinal enterocytes?",
                    "Qaysi epitelial tuzilma ichak enterotsitlarining soʻrilish yuzasini bevosita oshiradi?"
                ),
                options = listOf(
                    LocalizedText("Motile cilia", "Harakatchan kipriklar"),
                    LocalizedText("Microvilli (brush border)", "Mikrovorsinkalar (choʻtkasimon hoshiya)"),
                    LocalizedText("Hemidesmosomes", "Gemidesmosomalar"),
                    LocalizedText("Intercalated discs", "Kiritma disklar")
                ),
                correctIndex = 1,
                explanation = LocalizedText(
                    "Microvilli are short, actin-supported apical projections visible as the brush border that dramatically enlarge absorptive membrane area.",
                    "Mikrovorsinkalar — aktin bilan mustahkamlangan qisqa apikal oʻsimtalar boʻlib, choʻtkasimon hoshiya sifatida koʻrinadi va soʻrilish yuzasini keskin oshiradi."
                )
            )
        ),
        TopicDetail(
            category = HistologyCategory.CONNECTIVE,
            primarySpecimenId = "spec_connective",
            introduction = LocalizedText(
                "Connective tissue provides structural, metabolic, and immune support throughout the body. Unlike epithelium, it consists primarily of abundant extracellular matrix containing protein fibers and hydrated ground substance secreted by resident cells.",
                "Biriktiruvchi toʻqima organizmda tayanch, metabolik va immun vazifalarni bajaradi. Epiteliyadan farqli ravishda, u asosan rezident hujayralar ajratgan oqsil tolalari va gidratlangan asosiy moddadan iborat moʻl matritsaga ega."
            ),
            hierarchy = HierarchyBreakdown(
                tissue = LocalizedText("Connective tissue proper (loose or dense)", "Xususiy biriktiruvchi toʻqima (gʻovak yoki zich)"),
                cell = LocalizedText("Fibroblast, macrophage, mast cell, plasma cell", "Fibroblast, makrofag, semiz hujayra, plazmotsit"),
                matrix = LocalizedText("Type I/III collagen, elastin, proteoglycan ground substance", "I/III tip kollagen, elastin, proteoglikan asosiy modda"),
                structure = LocalizedText("Collagen fiber bundles, elastic networks, basement stroma", "Kollagen tutamlari, elastik toʻr, stroma"),
                organ = LocalizedText("Dermis, tendons, ligaments, lamina propria", "Derma, paylar, boylamlar, xususiy plastinka")
            ),
            classification = listOf(
                LocalizedText("Loose areolar tissue — flexible packing and vascular stroma", "Gʻovak tolali toʻqima — egiluvchan tayanch va tomir stromasi"),
                LocalizedText("Adipose tissue — lipid energy storage and insulation", "Yogʻ toʻqimasi — energiya zaxirasi va termoizolyatsiya"),
                LocalizedText("Reticular tissue — meshwork supporting lymph nodes and spleen", "Retikular toʻqima — limfa tugunlari va taloq karkasi"),
                LocalizedText("Dense irregular (dermis) — multidirectional tensile strength", "Zich shakllanmagan (derma) — koʻp yoʻnalishli mustahkamlik"),
                LocalizedText("Dense regular (tendons) — parallel uniaxial force resistance", "Zich shakllangan (paylar) — bir yoʻnalishli choʻzilishga chidamlilik")
            ),
            characteristics = listOf(
                LocalizedText("Extracellular matrix volume exceeds cell volume", "Hujayralararo matritsa hajmi hujayralar hajmidan katta"),
                LocalizedText("Generally well vascularized (except tendons and cartilage)", "Odatda qon tomirlarga boy (pay va togʻaydan tashqari)"),
                LocalizedText("Derived mainly from embryonic mesenchyme", "Asosan embrional mezenximadan rivojlanadi")
            ),
            mainCellTypes = listOf(
                LocalizedText("Fibroblasts synthesizing collagen, elastin, and ground substance", "Kollagen, elastin va asosiy modda sintezlovchi fibroblastlar"),
                LocalizedText("Macrophages performing phagocytosis and antigen presentation", "Fagotsitoz va antigen taqdimotini bajaruvchi makrofaglar"),
                LocalizedText("Mast cells releasing histamine during allergic reactions", "Allergik reaksiyalarda gistamin ajratuvchi semiz hujayralar"),
                LocalizedText("Plasma cells secreting circulating antibodies (Ig)", "Antitanalar (Ig) ishlab chiqaruvchi plazmotsitlar")
            ),
            importantStructures = listOf(
                LocalizedText("Type I collagen — thick pink wavy bundles resisting tension", "I tip kollagen — choʻzilishga chidamli qalin pushti toʻlqinsimon tutamlar"),
                LocalizedText("Elastic fibers — branching threads conferring recoil", "Elastik tolalar — qaytuvchanlik beruvchi tarmoqlangan tolalar"),
                LocalizedText("Reticular fibers (type III) — delicate silver-staining mesh", "Retikular tolalar (III tip) — kumush tuzlari bilan boʻyaluvchi nozik toʻr")
            ),
            functions = listOf(
                LocalizedText("Mechanical binding and architectural scaffolding", "Mexanik bogʻlash va tayanch karkas yaratish"),
                LocalizedText("Medium for nutrient and waste diffusion from capillaries", "Kapillyarlardan ozuqa va chiqindi almashinuvi muhiti"),
                LocalizedText("Host defense via resident and wandering immune cells", "Mahalliy va koʻchib yuruvchi immun hujayralar orqali himoya")
            ),
            identificationTips = listOf(
                LocalizedText("Look for eosinophilic wavy collagen ribbons separated by pale matrix.", "Och matritsa bilan ajratilgan toʻlqinsimon pushti kollagen tasmalariga qarang."),
                LocalizedText("Distinguish dense regular (aligned parallel) from dense irregular (interlacing angles).", "Zich shakllangan (parallel) va shakllanmagan (turli burchak ostida) toʻqimani ajrating.")
            ),
            quickCheck = QuickCheckQuestion(
                prompt = LocalizedText(
                    "Which resident cell is primarily responsible for synthesizing collagen fibers and proteoglycans?",
                    "Kollagen tolalari va proteoglikanlarni sintezlash uchun qaysi hujayra asosiy javobgar?"
                ),
                options = listOf(
                    LocalizedText("Mast cell", "Semiz hujayra"),
                    LocalizedText("Fibroblast", "Fibroblast"),
                    LocalizedText("Erythrocyte", "Eritrotsit"),
                    LocalizedText("Oligodendrocyte", "Oligodendrotsit")
                ),
                correctIndex = 1,
                explanation = LocalizedText(
                    "Fibroblasts are the principal synthetic cells of connective tissue proper, producing procollagen, elastin, and ground substance components.",
                    "Fibroblastlar — xususiy biriktiruvchi toʻqimaning asosiy sintetik hujayralari boʻlib, kollagen, elastin va asosiy moddani ishlab chiqaradi."
                )
            )
        ),
        TopicDetail(
            category = HistologyCategory.CARTILAGE_BONE,
            primarySpecimenId = "spec_cartilage",
            introduction = LocalizedText(
                "Cartilage and bone are specialized supportive connective tissues built to resist mechanical compression and tension. Cartilage features a flexible hydrated avascular matrix, whereas bone is mineralized with hydroxyapatite and actively remodeled.",
                "Togʻay va suyak mexanik bosim hamda choʻzilishga chidamli ixtisoslashgan tayanch biriktiruvchi toʻqimalardir. Togʻay qon tomirsiz egiluvchan matritsaga ega, suyak esa gidroksiapatit bilan minerallashgan va doimiy qayta quriladi."
            ),
            hierarchy = HierarchyBreakdown(
                tissue = LocalizedText("Cartilage (avascular) & osseous tissue (mineralized)", "Togʻay (tomirsiz) va suyak toʻqimasi (minerallashgan)"),
                cell = LocalizedText("Chondrocyte, chondroblast; osteoblast, osteocyte, osteoclast", "Xondrotsit, xondroblast; osteoblast, osteotsit, osteoklast"),
                matrix = LocalizedText("Type II collagen + aggrecan (cartilage); hydroxyapatite (bone)", "II tip kollagen + aggrekan; gidroksiapatit"),
                structure = LocalizedText("Lacunae, isogenous groups, perichondrium; osteon (Haversian system)", "Lakunalar, izogen guruhlar, perixondriy; osteon"),
                organ = LocalizedText("Tracheal rings, articular surfaces, long bones", "Traxeya halqalari, boʻgʻim yuzalari, naysimon suyaklar")
            ),
            classification = listOf(
                LocalizedText("Hyaline cartilage — trachea, nasal septum, articular joints", "Gialin togʻay — traxeya, burun toʻsigʻi, boʻgʻim yuzalari"),
                LocalizedText("Elastic cartilage — auricle of ear, epiglottis", "Elastik togʻay — quloq suprasi, epiglottis"),
                LocalizedText("Fibrocartilage — intervertebral discs, pubic symphysis", "Tolali togʻay — umurtqalararo disklar, qov simfizi"),
                LocalizedText("Compact (cortical) & spongy (trabecular) bone", "Zich (kortikal) va gʻovak (trabekular) suyak")
            ),
            characteristics = listOf(
                LocalizedText("Cartilage lacks blood vessels and nerves; heals slowly", "Togʻayda qon tomir va nervlar yoʻq; sekin bitadi"),
                LocalizedText("Basophilic territorial halos surround cartilage lacunae", "Togʻay lakunalarini bazofil territorial halqa oʻrab turadi"),
                LocalizedText("Bone contains osteons with concentric lamellae and central canal", "Suyak konsentrik plastinkali va markaziy kanalli osteonlardan iborat")
            ),
            mainCellTypes = listOf(
                LocalizedText("Chondroblasts / chondrocytes occupying lacunae", "Lakunalar ichidagi xondroblast / xondrotsitlar"),
                LocalizedText("Osteoblasts depositing unmineralized osteoid", "Minerallashmagan osteoid hosil qiluvchi osteoblastlar"),
                LocalizedText("Osteoclasts — multinucleated bone-resorbing cells", "Koʻp yadroli suyak yemiruvchi osteoklastlar")
            ),
            importantStructures = listOf(
                LocalizedText("Perichondrium providing appositional growth and nutrition", "Appozitsion oʻsish va oziqlanishni beruvchi perixondriy"),
                LocalizedText("Isogenous groups formed by interstitial mitosis", "Interstitsial boʻlinishdan hosil boʻlgan izogen guruhlar"),
                LocalizedText("Canaliculi linking osteocytes to Haversian blood vessels", "Osteotsitlarni Gavers tomirlariga ulovchi kanalchalar")
            ),
            functions = listOf(
                LocalizedText("Low-friction gliding across synovial joint surfaces", "Boʻgʻim yuzalarida ishqalanishsiz sirpanish"),
                LocalizedText("Structural air-passage patency in trachea and bronchi", "Traxeya va bronxlar boʻshligʻini ochiq saqlash"),
                LocalizedText("Calcium/phosphate homeostasis and mechanical leverage", "Kalsiy/fosfat gomeostazi va mexanik tayanch")
            ),
            identificationTips = listOf(
                LocalizedText("Glassy blue-lavender matrix with paired lacunae points to hyaline cartilage.", "Juft lakunali shishasimon havorang-binafsha matritsa gialin togʻayni bildiradi."),
                LocalizedText("Note absence of perichondrium specifically on articular cartilage and fibrocartilage.", "Boʻgʻim togʻayi va tolali togʻayda perixondriy boʻlmasligini eslab qoling.")
            ),
            quickCheck = QuickCheckQuestion(
                prompt = LocalizedText(
                    "What is the name of a cluster of 2–4 chondrocytes derived from a single parent cell inside hyaline cartilage?",
                    "Gialin togʻayda bitta ona hujayradan boʻlinish natijasida hosil boʻlgan 2–4 ta xondrotsit toʻplami nima deyiladi?"
                ),
                options = listOf(
                    LocalizedText("Osteon", "Osteon"),
                    LocalizedText("Isogenous group", "Izogen guruh"),
                    LocalizedText("Syncytium", "Sinsitiy"),
                    LocalizedText("Zonula occludens", "Zonula occludens")
                ),
                correctIndex = 1,
                explanation = LocalizedText(
                    "Isogenous groups arise by interstitial mitotic division of chondrocytes within a viscous matrix before cells slowly separate.",
                    "Izogen guruhlar xondrotsitlarning quyuq matritsa ichida interstitsial mitoz orqali boʻlinishidan hosil boʻladi."
                )
            )
        ),
        TopicDetail(
            category = HistologyCategory.BLOOD,
            primarySpecimenId = "spec_blood",
            introduction = LocalizedText(
                "Blood is a specialized fluid connective tissue composed of formed elements (erythrocytes, leukocytes, and platelets) suspended within a liquid extracellular matrix called plasma.",
                "Qon — plazma deb ataluvchi suyuq hujayralararo matritsada muallaq joylashgan shaklli elementlardan (eritrotsitlar, leykotsitlar va trombotsitlar) iborat maxsus suyuq biriktiruvchi toʻqima."
            ),
            hierarchy = HierarchyBreakdown(
                tissue = LocalizedText("Fluid connective tissue (circulating vascular tissue)", "Suyuq biriktiruvchi toʻqima"),
                cell = LocalizedText("Erythrocyte, neutrophil, lymphocyte, monocyte, eosinophil, basophil", "Eritrotsit, neytrofil, limfotsit, monotsit, eozinofil, bazofil"),
                matrix = LocalizedText("Plasma (water, albumin, globulins, fibrinogen, ions)", "Plazma (suv, albumin, globulin, fibrinogen, ionlar)"),
                structure = LocalizedText("Platelets (megakaryocyte fragments), biconcave RBC disc", "Trombotsitlar, ikki botiq eritrotsit diski"),
                organ = LocalizedText("Vascular system & bone marrow (hematopoietic organ)", "Qon tomir tizimi va suyak koʻmigi")
            ),
            classification = listOf(
                LocalizedText("Erythrocytes (~45% blood volume) — gas transport", "Eritrotsitlar (qon hajmining ~45%) — gaz tashish"),
                LocalizedText("Granulocytes: neutrophils, eosinophils, basophils", "Granulotsitlar: neytrofil, eozinofil, bazofil"),
                LocalizedText("Agranulocytes: lymphocytes, monocytes", "Agranulotsitlar: limfotsit, monotsit"),
                LocalizedText("Platelets (thrombocytes) — coagulation & plug formation", "Trombotsitlar — qon ivishi va tromb hosil qilish")
            ),
            characteristics = listOf(
                LocalizedText("Erythrocytes are ~7.5 µm wide and lack nuclei in mammals", "Eritrotsitlar ~7,5 mkm va sutemizuvchilarda yadrosizdir"),
                LocalizedText("Neutrophils show 3–5 dark nuclear lobes connected by thin strands", "Neytrofillarda ingichka koʻprikli 3–5 yadro boʻlagi bor"),
                LocalizedText("Small lymphocytes have a round dark nucleus filling ~90% of the cell", "Kichik limfotsit yadrosi hujayraning ~90% qismini egallaydi")
            ),
            mainCellTypes = listOf(
                LocalizedText("Neutrophils (60–70% of WBCs): acute bacterial phagocytosis", "Neytrofillar (60–70%): oʻtkir bakterial fagotsitoz"),
                LocalizedText("Lymphocytes (20–30%): B-cell and T-cell adaptive immunity", "Limfotsitlar (20–30%): B va T hujayra immuniteti"),
                LocalizedText("Monocytes (3–8%): differentiate into tissue macrophages", "Monotsitlar (3–8%): toʻqima makrofaglariga aylanadi"),
                LocalizedText("Eosinophils (2–4%): parasitic defense and allergy modulation", "Eozinofillar (2–4%): parazitga qarshi va allergik javob")
            ),
            importantStructures = listOf(
                LocalizedText("Central pallor of erythrocytes indicating biconcave profile", "Eritrotsitning ikki botiq shaklini koʻrsatuvchi markaziy oqarish"),
                LocalizedText("Azurophilic and specific leukocyte cytoplasmic granules", "Leykotsitlarning azurofil va maxsus donachalari"),
                LocalizedText("Platelet alpha and dense granules triggering clotting", "Qon ivishini boshlovchi trombotsit donachalari")
            ),
            functions = listOf(
                LocalizedText("Oxygen and carbon dioxide transport across lungs and tissues", "Oʻpka va toʻqimalar oʻrtasida O₂ va CO₂ tashish"),
                LocalizedText("Innate and adaptive immune surveillance", "Tugʻma va orttirilgan immun nazorat"),
                LocalizedText("Hemostasis, thermoregulation, and acid-base buffering", "Gemostaz, termoregulyatsiya va kislota-ishqor muvozanati")
            ),
            identificationTips = listOf(
                LocalizedText("Always use adjacent RBC size (~7.5 µm) as your internal microscopic ruler.", "Eritrotsit oʻlchamini (~7,5 mkm) mikroskopik chizgʻich sifatida ishlating."),
                LocalizedText("Count nuclear lobes: segmented (3–5) = neutrophil; bilobed with red granules = eosinophil.", "Yadro boʻlaklarini sanang: 3–5 boʻlakli — neytrofil; 2 boʻlakli qizil donali — eozinofil.")
            ),
            quickCheck = QuickCheckQuestion(
                prompt = LocalizedText(
                    "Which leukocyte is normally the most abundant in a healthy adult peripheral blood smear?",
                    "Sogʻlom katta yoshli odam qon surtmasida qaysi leykotsit eng koʻp uchraydi?"
                ),
                options = listOf(
                    LocalizedText("Basophil", "Bazofil"),
                    LocalizedText("Eosinophil", "Eozinofil"),
                    LocalizedText("Neutrophil", "Neytrofil"),
                    LocalizedText("Monocyte", "Monotsit")
                ),
                correctIndex = 2,
                explanation = LocalizedText(
                    "Neutrophils account for roughly 60–70% of circulating leukocytes in healthy adults and respond first to acute bacterial infection.",
                    "Neytrofillar sogʻlom kattalarda barcha leykotsitlarning taxminan 60–70% ini tashkil qiladi va oʻtkir bakterial infeksiyaga birinchi boʻlib javob beradi."
                )
            )
        )
    )
}
