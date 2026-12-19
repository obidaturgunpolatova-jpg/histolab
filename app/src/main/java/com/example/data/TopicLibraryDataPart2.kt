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
                "Muscle tissue transforms chemical energy (ATP) into mechanical force via organized arrays of actin and myosin filaments. Histology distinguishes three specialized types: skeletal, cardiac, and smooth muscle.",
                "Muskul toʻqimasi aktin va miozin iplari yordamida kimyoviy energiyani (ATF) mexanik kuchga aylantiradi. Gistologiyada uch turi farqlanadi: skelet, yurak va silliq muskul."
            ),
            hierarchy = HierarchyBreakdown(
                tissue = LocalizedText("Striated (skeletal/cardiac) or non-striated smooth muscle", "Koʻndalang-targʻil yoki silliq muskul toʻqimasi"),
                cell = LocalizedText("Cardiomyocyte, skeletal myofiber, smooth muscle spindle cell", "Kardiomiotsit, skelet miosimplasti, silliq miotsit"),
                matrix = LocalizedText("Thin endomysial basal lamina and reticular fibers", "Yupqa endomiziy bazal laminasi va retikular tolalar"),
                structure = LocalizedText("Sarcomeres (A/I bands, Z-disc), intercalated discs", "Sarkomerlar (A/I disklar, Z-chiziq), kiritma disklar"),
                organ = LocalizedText("Heart myocardium, biceps brachii, intestinal muscularis", "Yurak miokardi, skelet muskullari, ichak devori")
            ),
            classification = listOf(
                LocalizedText("Skeletal muscle — voluntary, cylindrical, multinucleated, peripheral nuclei", "Skelet muskuli — ixtiyoriy, silindrsimon, koʻp periferik yadroli"),
                LocalizedText("Cardiac muscle — involuntary, branching, central single nucleus, intercalated discs", "Yurak muskuli — ixtiyorsiz, tarmoqlanuvchi, markaziy yadroli, kiritma diskli"),
                LocalizedText("Smooth muscle — involuntary, spindle-shaped, non-striated, central oval nucleus", "Silliq muskul — ixtiyorsiz, urchuqsimon, targʻilsiz, markaziy yadroli")
            ),
            characteristics = listOf(
                LocalizedText("Skeletal and cardiac muscle display crisp cross-striations", "Skelet va yurak muskulida aniq koʻndalang targʻillik koʻrinadi"),
                LocalizedText("Intercalated discs synchronize myocardial contraction", "Kiritma disklar miokard qisqarishini sinxronlashtiradi"),
                LocalizedText("Smooth muscle relies on dense bodies rather than sarcomeres", "Silliq muskul sarkomer oʻrniga zich tanachalardan foydalanadi")
            ),
            mainCellTypes = listOf(
                LocalizedText("Cardiomyocytes rich in mitochondria for aerobic pumping", "Aerob qisqarish uchun mitoxondriyaga boy kardiomiotsitlar"),
                LocalizedText("Skeletal muscle fibers supported by regenerative satellite cells", "Satellit hujayralar bilan quvvatlanuvchi skelet tolalari"),
                LocalizedText("Smooth muscle cells regulating vascular and visceral lumen diameter", "Tomir va ichki aʼzolar boʻshligʻini boshqaruvchi silliq miotsitlar")
            ),
            importantStructures = listOf(
                LocalizedText("Sarcomere — functional contractile unit from Z-disc to Z-disc", "Sarkomer — Z-chiziqdan Z-chiziqqacha boʻlgan funksional birlik"),
                LocalizedText("Intercalated disc — desmosomes, fascia adherens, gap junctions", "Kiritma disk — desmosoma, adgeziv va tirqishli tutashmalar"),
                LocalizedText("T-tubules and sarcoplasmic reticulum regulating Ca²⁺ release", "Ca²⁺ ajralishini boshqaruvchi T-naychalar va sarkoplazmatik toʻr")
            ),
            functions = listOf(
                LocalizedText("Voluntary posture and skeletal locomotion", "Ixtiyoriy qomat va tayanch-harakat"),
                LocalizedText("Continuous rhythmic blood propulsion by the heart", "Yurak orqali uzluksiz ritmik qon haydash"),
                LocalizedText("Peristalsis and blood pressure autoregulation", "Peristaltika va qon bosimini boshqarish")
            ),
            identificationTips = listOf(
                LocalizedText("Check nuclear position first: peripheral = skeletal; single central = cardiac or smooth.", "Avvalo yadro joylashuviga qarang: chetda — skelet; markazda — yurak yoki silliq."),
                LocalizedText("Branching + dark transverse lines unmistakably confirm cardiac muscle.", "Tarmoqlanish va toʻq koʻndalang chiziqlar yurak muskulini aniq tasdiqlaydi.")
            ),
            quickCheck = QuickCheckQuestion(
                prompt = LocalizedText(
                    "Which histological structure allows rapid electrical impulse spread between adjacent cardiomyocytes?",
                    "Qoʻshni kardiomiotsitlar oʻrtasida elektr impulsining tez tarqalishini qaysi tuzilma taʼminlaydi?"
                ),
                options = listOf(
                    LocalizedText("Gap junctions inside intercalated discs", "Kiritma disklardagi tirqishli tutashmalar"),
                    LocalizedText("Haversian canals", "Gavers kanallari"),
                    LocalizedText("Basement membrane hemidesmosomes", "Bazal membrana gemidesmosomalari"),
                    LocalizedText("Goblet cell granules", "Qadahsimon hujayra donachalari")
                ),
                correctIndex = 0,
                explanation = LocalizedText(
                    "Gap junctions within the longitudinal regions of intercalated discs permit direct ionic coupling between cardiomyocytes.",
                    "Kiritma disklarning boʻylama qismidagi tirqishli tutashmalar (neksuslar) kardiomiotsitlar orasida toʻgʻridan-toʻgʻri ion almashinuvini taʼminlaydi."
                )
            )
        ),
        TopicDetail(
            category = HistologyCategory.NERVOUS,
            primarySpecimenId = "spec_nervous",
            introduction = LocalizedText(
                "Nervous tissue coordinates rapid sensing, integration, and motor output across the central and peripheral nervous systems. It consists of electrically excitable neurons supported metabolically and structurally by diverse neuroglia.",
                "Nerv toʻqimasi markaziy va periferik nerv tizimida tezkor sezish, tahlil va harakat javoblarini boshqaradi. U elektr qoʻzgʻaluvchan neyronlar va ularni qoʻllab-quvvatlovchi neyrogliya hujayralaridan iborat."
            ),
            hierarchy = HierarchyBreakdown(
                tissue = LocalizedText("Nervous tissue (neural parenchyma + neuropil)", "Nerv toʻqimasi (neyronlar + neyropil)"),
                cell = LocalizedText("Multipolar neuron, astrocyte, oligodendrocyte, Schwann cell, microglia", "Koʻp qutbli neyron, astrosit, oligodendrotsit, Shvann hujayrasi, mikroglia"),
                matrix = LocalizedText("Minimal classical fibers; proteoglycan-rich neuropil", "Minimal klassik tolalar; proteoglikanli neyropil"),
                structure = LocalizedText("Nissl bodies, myelin sheath, node of Ranvier, synapse", "Nissl tanachalari, miyelin qobigʻi, Ranvye boʻgʻini, sinaps"),
                organ = LocalizedText("Cerebral cortex, spinal cord, peripheral nerve trunks", "Bosh miya poʻstlogʻi, orqa miya, periferik nervlar")
            ),
            classification = listOf(
                LocalizedText("Neurons by polarity: multipolar, bipolar, pseudounipolar", "Neyronlar qutbliligi: koʻp qutbli, ikki qutbli, psevdounipolyar"),
                LocalizedText("CNS glia: astrocytes, oligodendrocytes, microglia, ependyma", "MNT gliyasi: astrosit, oligodendrotsit, mikroglia, ependima"),
                LocalizedText("PNS glia: Schwann cells and satellite cells", "PNT gliyasi: Shvann hujayralari va satellit hujayralar")
            ),
            characteristics = listOf(
                LocalizedText("Large euchromatic 'owl-eye' nucleus with dense central nucleolus", "Zich yadrochali yirik och 'boyqush koʻzi' yadrosi"),
                LocalizedText("Basophilic Nissl clumps present in soma and dendrites, absent in axon hillock", "Nissl tanachalari soma va dendritlarda bor, akson tepaligida yoʻq"),
                LocalizedText("Myelin appears pale in routine H&E because lipids dissolve in processing", "Miyelin oddiy G&E da och koʻrinadi, chunki lipidlar erib ketadi")
            ),
            mainCellTypes = listOf(
                LocalizedText("Multipolar motor neurons controlling skeletal effectors", "Harakatni boshqaruvchi koʻp qutbli neyronlar"),
                LocalizedText("Astrocytes maintaining the blood-brain barrier", "Gemato-ensefalik toʻsiqni saqlovchi astrositlar"),
                LocalizedText("Oligodendrocytes (CNS) & Schwann cells (PNS) producing myelin", "Miyelin hosil qiluvchi oligodendrotsit va Shvann hujayralari"),
                LocalizedText("Microglia serving as CNS resident macrophages", "MNT ning rezident makrofaglari — mikroglia")
            ),
            importantStructures = listOf(
                LocalizedText("Nissl bodies (chromatophilic rER) supporting protein synthesis", "Oqsil sintezlovchi Nissl tanachalari (donador EPT)"),
                LocalizedText("Node of Ranvier enabling rapid saltatory conduction", "Sakrovchan oʻtkazishni taʼminlovchi Ranvye boʻgʻini"),
                LocalizedText("Synaptic bouton releasing neurotransmitters", "Neyromediator ajratuvchi sinaptik oxir")
            ),
            functions = listOf(
                LocalizedText("Sensory reception and high-speed signal propagation", "Sezgi qabul qilish va signalni tez uzatish"),
                LocalizedText("Neural integration, memory, and autonomic homeostasis", "Tahlil, xotira va vegetativ gomeostaz"),
                LocalizedText("Axonal metabolic insulation and repair guidance", "Aksonlarni izolyatsiya qilish va tiklashni qoʻllash")
            ),
            identificationTips = listOf(
                LocalizedText("Look for the bright 'owl-eye' nucleolus inside a triangular or stellate purple cell body.", "Uchburchak yoki yulduzsimon somadagi yaqqol 'boyqush koʻzi' yadrochasini toping."),
                LocalizedText("Small round nuclei scattered in pink fibrillar neuropil belong to neuroglia.", "Pushti neyropilda sochilgan mayda yumaloq yadrolar neyrogliyaga tegishli.")
            ),
            quickCheck = QuickCheckQuestion(
                prompt = LocalizedText(
                    "Which glial cell forms the myelin sheath around axons inside the central nervous system (CNS)?",
                    "Markaziy nerv tizimida (MNT) aksonlar atrofida miyelin qobigʻini qaysi gliyal hujayra hosil qiladi?"
                ),
                options = listOf(
                    LocalizedText("Schwann cell", "Shvann hujayrasi"),
                    LocalizedText("Oligodendrocyte", "Oligodendrotsit"),
                    LocalizedText("Fibroblast", "Fibroblast"),
                    LocalizedText("Chondrocyte", "Xondrotsit")
                ),
                correctIndex = 1,
                explanation = LocalizedText(
                    "Oligodendrocytes myelinate multiple CNS axons simultaneously, whereas Schwann cells myelinate single axon segments in the PNS.",
                    "Oligodendrotsitlar MNT da bir nechta aksonni miyelinlaydi, Shvann hujayralari esa PNT da bitta akson segmentini qoplaydi."
                )
            )
        ),
        TopicDetail(
            category = HistologyCategory.CARDIOVASCULAR,
            primarySpecimenId = "spec_artery",
            introduction = LocalizedText(
                "The cardiovascular system circulates blood continuously through the heart and hierarchical vascular tubes. Arteries, capillaries, and veins share three basic wall tunics whose proportions reflect local blood pressure.",
                "Yurak-qon tomir tizimi yurak va qon tomirlar orqali uzluksiz qon aylanishini taʼminlaydi. Arteriyalar, kapillyarlar va venalar bosimga moslashgan uchta devor qavatiga ega."
            ),
            hierarchy = HierarchyBreakdown(
                tissue = LocalizedText("Composite organ wall: epithelium + smooth muscle + connective tissue", "Murakkab devor: epiteliy + silliq mushak + biriktiruvchi toʻqima"),
                cell = LocalizedText("Endothelial cell, vascular smooth muscle cell, pericyte, fibroblast", "Endoteliotsit, silliq miotsit, peritsit, fibroblast"),
                matrix = LocalizedText("Internal/external elastic laminae, collagen adventitia", "Ichki/tashqi elastik membranalar, kollagen adventitsiya"),
                structure = LocalizedText("Tunica intima, tunica media, tunica adventitia, vasa vasorum", "Tunica intima, tunica media, tunica adventitia, vasa vasorum"),
                organ = LocalizedText("Aorta, radial artery, vena cava, capillary beds", "Aorta, bilak arteriyasi, kovak vena, kapillyar toʻr")
            ),
            classification = listOf(
                LocalizedText("Elastic arteries (aorta) — rich elastic lamellae dampening systolic pressure", "Elastik arteriyalar (aorta) — sistolik bosimni yumshatuvchi elastik plastinkalar"),
                LocalizedText("Muscular arteries — thick smooth-muscle media regulating organ flow", "Mushak tipidagi arteriyalar — qon oqimini boshqaruvchi qalin media"),
                LocalizedText("Arterioles — primary site of systemic vascular resistance", "Arteriolalar — tizimli qon tomir qarshiligining asosiy nuqtasi"),
                LocalizedText("Capillaries — continuous, fenestrated, or sinusoidal exchange vessels", "Kapillyarlar — uzluksiz, fenestrlangan va sinusoidal almashinuv tomirlari"),
                LocalizedText("Veins — wider thinner-walled vessels often equipped with valves", "Venalar — keng, yupqa devorli va koʻpincha klapanli tomirlar")
            ),
            characteristics = listOf(
                LocalizedText("Arteries maintain a round lumen with a thick tunica media", "Arteriyalar qalin media va dumaloq boʻshliqni saqlaydi"),
                LocalizedText("Muscular arteries display a crisp wavy internal elastic lamina", "Mushak arteriyalarida aniq toʻlqinsimon ichki elastik membrana boʻladi"),
                LocalizedText("Large veins have thicker tunica adventitia containing longitudinal muscle", "Yirik venalarda tashqi qavat qalinroq boʻladi")
            ),
            mainCellTypes = listOf(
                LocalizedText("Endothelial cells producing nitric oxide (NO) and preventing clotting", "Azot oksidi (NO) ajratuvchi va trombozdan himoyalovchi endoteliotsitlar"),
                LocalizedText("Vascular smooth muscle regulating luminal diameter", "Tomir diametrini boshqaruvchi silliq miotsitlar"),
                LocalizedText("Pericytes supporting capillary stability and angiogenesis", "Kapillyar barqarorligini taʼminlovchi peritsitlar")
            ),
            importantStructures = listOf(
                LocalizedText("Internal elastic lamina separating intima from media", "Intima va mediani ajratuvchi ichki elastik membrana"),
                LocalizedText("Vasa vasorum supplying outer walls of large vessels", "Yirik tomirlarning tashqi devorini oziqlantiruvchi vasa vasorum"),
                LocalizedText("Venous valves preventing retrograde flow against gravity", "Qonning orqaga oqishini toʻsuvchi vena klapanlari")
            ),
            functions = listOf(
                LocalizedText("Pressurized delivery of oxygenated blood and nutrients", "Kislorod va ozuqa moddalarni bosim ostida yetkazish"),
                LocalizedText("Regional blood flow redistribution via arteriolar constriction", "Arteriola qisqarishi orqali qon oqimini taqsimlash"),
                LocalizedText("Capillary exchange of gases, fluids, and leukocytes", "Kapillyarlarda gaz, suyuqlik va leykotsit almashinuvi")
            ),
            identificationTips = listOf(
                LocalizedText("Compare paired artery and vein side-by-side: artery is round and thick-walled; vein is collapsed and thin.", "Yonma-yon arteriya va venani solishtiring: arteriya dumaloq va qalin; vena yassilangan va yupqa."),
                LocalizedText("If media clearly dominates wall thickness with a scalloped inner rim, select muscular artery.", "Media eng qalin qavat boʻlsa va ichki chegara toʻlqinsimon boʻlsa — mushak arteriyasi.")
            ),
            quickCheck = QuickCheckQuestion(
                prompt = LocalizedText(
                    "Which vascular layer is typically the thickest in a muscular (distributing) artery?",
                    "Mushak tipidagi (taqsimlovchi) arteriyada odatda qaysi qavat eng qalin hisoblanadi?"
                ),
                options = listOf(
                    LocalizedText("Tunica intima", "Tunica intima"),
                    LocalizedText("Tunica media", "Tunica media"),
                    LocalizedText("Tunica adventitia", "Tunica adventitia"),
                    LocalizedText("Mesothelium", "Mezoteliy")
                ),
                correctIndex = 1,
                explanation = LocalizedText(
                    "The tunica media contains numerous concentric layers of smooth muscle that adjust blood flow to target organs.",
                    "Tunica media koʻp qavatli konsentrik silliq mushaklardan iborat boʻlib, aʼzolarga boradigan qon oqimini boshqaradi."
                )
            )
        ),
        TopicDetail(
            category = HistologyCategory.DIGESTIVE,
            primarySpecimenId = "spec_intestine",
            introduction = LocalizedText(
                "The gastrointestinal tract shares a conserved four-layer architectural plan: mucosa, submucosa, muscularis externa, and serosa or adventitia. The small intestine specializes this plan with villi and crypts to maximize absorption.",
                "Oshqozon-ichak trakti toʻrt asosiy qavat rejasiga ega: shilliq, shilliq osti, tashqi mushak va seroz/adventitsiya. Ingichka ichak bu tuzilmani vorsinka va kriptalar bilan soʻrilishga moslashtirgan."
            ),
            hierarchy = HierarchyBreakdown(
                tissue = LocalizedText("Composite tubular organ wall with absorptive epithelium", "Soʻruvchi epiteliyli murakkab naychasimon devor"),
                cell = LocalizedText("Enterocyte, goblet cell, Paneth cell, enteroendocrine cell", "Enterotsit, qadahsimon hujayra, Panet hujayrasi, enteroendokrin hujayra"),
                matrix = LocalizedText("Loose lamina propria and dense irregular submucosa", "Gʻovak xususiy plastinka va zich shilliq osti qavati"),
                structure = LocalizedText("Villus, central lacteal, crypt of Lieberkühn, muscularis mucosae", "Vorsinka, markaziy limfa kapillyari, Liberyukun kriptasi"),
                organ = LocalizedText("Duodenum, jejunum, ileum", "Oʻn ikki barmoqli, och va yonbosh ichaklar")
            ),
            classification = listOf(
                LocalizedText("Mucosa: epithelium + lamina propria + muscularis mucosae", "Shilliq qavat: epiteliy + xususiy plastinka + mushak plastinkasi"),
                LocalizedText("Submucosa: vessels, lymphatics, Meissner's nerve plexus", "Shilliq osti: tomirlar, limfa, Meyssner nerv chigali"),
                LocalizedText("Muscularis externa: inner circular & outer longitudinal layers", "Tashqi mushak: ichki aylana va tashqi boʻylama qavatlar"),
                LocalizedText("Serosa (intraperitoneal) vs. adventitia (retroperitoneal)", "Seroza (intraperitoneal) va adventitsiya (retroperitoneal)")
            ),
            characteristics = listOf(
                LocalizedText("Leaf- or finger-like villi project into the intestinal lumen", "Ichak boʻshligʻiga barmoqsimon vorsinkalar chiqib turadi"),
                LocalizedText("Tubular crypts of Lieberkühn sit between villus bases", "Vorsinka asoslari orasida Liberyukun kriptalari joylashgan"),
                LocalizedText("Goblet cell density increases progressively from duodenum to ileum", "Qadahsimon hujayralar soni duodenumdan yonbosh ichakkacha ortadi")
            ),
            mainCellTypes = listOf(
                LocalizedText("Enterocytes bearing brush-border digestive enzymes", "Choʻtkasimon hoshiyali fermentlarga ega enterotsitlar"),
                LocalizedText("Paneth cells at crypt bases secreting lysozyme and defensins", "Kripta tubida lizotsim va defenzin ajratuvchi Panet hujayralari"),
                LocalizedText("Crypt stem cells renewing intestinal lining every 3–5 days", "Ichak qoplamasini har 3–5 kunda yangilovchi ildiz hujayralar")
            ),
            importantStructures = listOf(
                LocalizedText("Central lacteal transporting dietary lipids via lymph", "Oziq lipidlarini limfa orqali tashuvchi markaziy kapillyar"),
                LocalizedText("Plicae circulares (valves of Kerckring) amplifying area", "Yuzani kengaytiruvchi aylanma burmalar"),
                LocalizedText("Auerbach's myenteric plexus coordinating peristalsis", "Peristaltikani boshqaruvchi Auerbax chigali")
            ),
            functions = listOf(
                LocalizedText("Terminal enzymatic digestion and nutrient absorption", "Yakuniy fermentativ hazm qilish va ozuqa soʻrilishi"),
                LocalizedText("Mucosal immune defense via secretory IgA and GALT", "Sekretor IgA va GALT orqali immun himoya"),
                LocalizedText("Forward propulsion of chyme by coordinated peristalsis", "Muvofiqlashgan peristaltika orqali ximusni siljitish")
            ),
            identificationTips = listOf(
                LocalizedText("Villi present + no Brunner's glands or Peyer's patches strongly suggests jejunum.", "Vorsinkalar bor, ammo Brunner bezlari va Peyer pilakchalari yoʻq boʻlsa — och ichak."),
                LocalizedText("Always identify muscularis mucosae to clearly separate mucosa from submucosa.", "Shilliq qavatni shilliq ostidan ajratish uchun doimo mushak plastinkasini toping.")
            ),
            quickCheck = QuickCheckQuestion(
                prompt = LocalizedText(
                    "Which structure inside an intestinal villus directly absorbs dietary lipids packaged as chylomicrons?",
                    "Ichak vorsinkasidagi qaysi tuzilma xilomikron shaklidagi lipidlarni bevosita soʻrib oladi?"
                ),
                options = listOf(
                    LocalizedText("Central lacteal", "Markaziy limfa kapillyari"),
                    LocalizedText("Paneth cell granule", "Panet hujayrasi donachasi"),
                    LocalizedText("Internal elastic lamina", "Ichki elastik membrana"),
                    LocalizedText("Node of Ranvier", "Ranvye boʻgʻini")
                ),
                correctIndex = 0,
                explanation = LocalizedText(
                    "Chylomicrons enter the blind-ended lymphatic capillary (central lacteal) running up the core of each villus.",
                    "Xilomikronlar har bir vorsinka oʻzagidan oʻtuvchi berk uchli limfa kapillyariga (markaziy laktealga) soʻriladi."
                )
            )
        )
    )

    val allTopics: List<TopicDetail> = TopicLibraryDataPart1.topics + topics

    fun findByCategory(category: HistologyCategory): TopicDetail =
        allTopics.find { it.category == category } ?: allTopics.first()
}
