package com.example.data

import com.example.model.AnnotationPin
import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.Specimen
import com.example.model.SpecimenVisualType

object SpecimenCatalog {

    val specimens: List<Specimen> = listOf(
        Specimen(
            id = "spec_epithelium",
            code = "SL-01",
            category = HistologyCategory.EPITHELIAL,
            visualType = SpecimenVisualType.MICROGRAPH_EPITHELIUM,
            isRenderedMicrograph = true,
            title = LocalizedText(
                "Simple Columnar Epithelium (Intestinal Mucosa)",
                "Bir qavatli ustunsimon epiteliy (ichak shilliq qavati)"
            ),
            latinClassification = "Epithelium simplex columnare",
            stain = LocalizedText("Hematoxylin & Eosin (H&E)", "Gematoksilin va Eozin (G&E)"),
            baseMagnification = "400×",
            sourceAttribution = LocalizedText(
                "HistoLab illustrative H&E rendering (sample content — verify with licensed slide atlas).",
                "HistoLab namunaviy G&E tasviri (namuna kontent — litsenziyalangan atlas bilan tekshiring)."
            ),
            description = LocalizedText(
                "Tall, polarized absorptive enterocytes form a single orderly layer resting on a basement membrane, interspersed with pale mucin-secreting goblet cells and lined apically by microvilli.",
                "Baland, qutblangan soʻruvchi enterotsitlar bazal membrana ustida bitta tartibli qavat hosil qiladi; ular orasida och shilimshiq ajratuvchi qadahsimon hujayralar va apikal mikrovorsinkalar joylashgan."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin(
                    id = "ep_1", number = 1, xFraction = 0.50f, yFraction = 0.16f,
                    label = LocalizedText("Intestinal Lumen", "Ichak boʻshligʻi (lyumen)"),
                    latinTerm = "Lumen intestini",
                    description = LocalizedText(
                        "Free apical space where nutrients encounter the absorptive surface.",
                        "Ozuqa moddalar soʻruvchi sirt bilan uchrashadigan erkin apikal boʻshliq."
                    )
                ),
                AnnotationPin(
                    id = "ep_2", number = 2, xFraction = 0.34f, yFraction = 0.35f,
                    label = LocalizedText("Brush Border (Microvilli)", "Choʻtkasimon hoshiya (mikrovorsinkalar)"),
                    latinTerm = "Limbus striatus",
                    description = LocalizedText(
                        "Actin-supported apical projections expanding absorptive surface area.",
                        "Aktin bilan mustahkamlangan, soʻrilish yuzasini oshiruvchi apikal oʻsimtalar."
                    )
                ),
                AnnotationPin(
                    id = "ep_3", number = 3, xFraction = 0.62f, yFraction = 0.50f,
                    label = LocalizedText("Goblet Cell", "Qadahsimon hujayra"),
                    latinTerm = "Exocrinocytus caliciformis",
                    description = LocalizedText(
                        "Unicellular exocrine gland packed with pale mucin granules protecting the mucosa.",
                        "Shilliq qavatni himoyalovchi och mutsin donachalariga toʻla bir hujayrali bez."
                    )
                ),
                AnnotationPin(
                    id = "ep_4", number = 4, xFraction = 0.48f, yFraction = 0.65f,
                    label = LocalizedText("Basal Oval Nucleus", "Bazal oval yadro"),
                    latinTerm = "Nucleus basalis",
                    description = LocalizedText(
                        "Uniformly aligned hematoxyphilic nuclei positioned in the basal third of enterocytes.",
                        "Enterotsitlarning bazal uchdan birida bir tekis joylashgan gematoksilinofil yadrolar."
                    )
                ),
                AnnotationPin(
                    id = "ep_5", number = 5, xFraction = 0.50f, yFraction = 0.72f,
                    label = LocalizedText("Basement Membrane", "Bazal membrana"),
                    latinTerm = "Membrana basalis",
                    description = LocalizedText(
                        "Specialized extracellular sheet anchoring epithelium to underlying connective tissue.",
                        "Epiteliyani ostki biriktiruvchi toʻqimaga mahkamlovchi hujayralararo qatlam."
                    )
                ),
                AnnotationPin(
                    id = "ep_6", number = 6, xFraction = 0.30f, yFraction = 0.86f,
                    label = LocalizedText("Lamina Propria", "Xususiy plastinka"),
                    latinTerm = "Lamina propria mucosae",
                    description = LocalizedText(
                        "Loose connective tissue containing capillaries and immune lymphocytes.",
                        "Kapillyarlar va immun limfotsitlarga ega gʻovak biriktiruvchi toʻqima."
                    )
                )
            )
        ),
        Specimen(
            id = "spec_connective",
            code = "SL-02",
            category = HistologyCategory.CONNECTIVE,
            visualType = SpecimenVisualType.SCHEMATIC_CONNECTIVE,
            isRenderedMicrograph = false,
            title = LocalizedText(
                "Loose Areolar Connective Tissue",
                "Gʻovak tolali biriktiruvchi toʻqima"
            ),
            latinClassification = "Textus connectivus laxus",
            stain = LocalizedText("H&E / Verhoeff Schematic", "G&E / Verhoeff sxemasi"),
            baseMagnification = "400×",
            sourceAttribution = LocalizedText(
                "HistoLab vector scientific schematic (sample content — verify with licensed slide atlas).",
                "HistoLab ilmiy vektor sxemasi (namuna kontent — litsenziyalangan atlas bilan tekshiring)."
            ),
            description = LocalizedText(
                "Abundant amorphous ground substance traversed by thick wavy pink collagen bundles, thin branching elastic fibers, spindle-shaped fibroblasts, and immune cells.",
                "Qalin toʻlqinsimon pushti kollagen tutamlari, ingichka tarmoqlanuvchi elastik tolalar, urchuqsimon fibroblastlar va immun hujayralar kesib oʻtuvchi moʻl asosiy modda."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin(
                    id = "ct_1", number = 1, xFraction = 0.32f, yFraction = 0.32f,
                    label = LocalizedText("Collagen Fiber Bundle", "Kollagen tolalar tutami"),
                    latinTerm = "Fibrae collageni",
                    description = LocalizedText(
                        "Thick wavy eosinophilic type I collagen bundles providing tensile strength.",
                        "Choʻzilishga chidamlilik beruvchi qalin toʻlqinsimon I tip kollagen tutamlari."
                    )
                ),
                AnnotationPin(
                    id = "ct_2", number = 2, xFraction = 0.68f, yFraction = 0.28f,
                    label = LocalizedText("Elastic Fiber", "Elastik tola"),
                    latinTerm = "Fibra elastica",
                    description = LocalizedText(
                        "Thin branching fibers rich in elastin enabling recoil after stretching.",
                        "Choʻzilgandan keyin asl holatiga qaytishni taʼminlovchi ingichka tarmoqlangan tolalar."
                    )
                ),
                AnnotationPin(
                    id = "ct_3", number = 3, xFraction = 0.48f, yFraction = 0.56f,
                    label = LocalizedText("Fibroblast", "Fibroblast"),
                    latinTerm = "Fibroblastus",
                    description = LocalizedText(
                        "Primary matrix-secreting spindle cell with an elongated dark nucleus.",
                        "Choʻzinchoq toʻq yadroli, asosiy matritsa sintezlovchi hujayra."
                    )
                ),
                AnnotationPin(
                    id = "ct_4", number = 4, xFraction = 0.72f, yFraction = 0.70f,
                    label = LocalizedText("Mast Cell", "Semiz hujayra (labrotsit)"),
                    latinTerm = "Mastocytus",
                    description = LocalizedText(
                        "Granule-rich sentinel cell storing histamine and heparin for local immunity.",
                        "Mahalliy immunitet uchun gistamin va geparin saqlovchi donador hujayra."
                    )
                ),
                AnnotationPin(
                    id = "ct_5", number = 5, xFraction = 0.20f, yFraction = 0.74f,
                    label = LocalizedText("Ground Substance", "Asosiy modda"),
                    latinTerm = "Substantia fundamentalis",
                    description = LocalizedText(
                        "Hydrated gel of proteoglycans and glycosaminoglycans filling extracellular spaces.",
                        "Hujayralararo boʻshliqni toʻldiruvchi proteoglikan va glikozaminoglikan geli."
                    )
                )
            )
        ),
        Specimen(
            id = "spec_cartilage",
            code = "SL-03",
            category = HistologyCategory.CARTILAGE_BONE,
            visualType = SpecimenVisualType.MICROGRAPH_CARTILAGE,
            isRenderedMicrograph = true,
            title = LocalizedText(
                "Hyaline Cartilage (Tracheal Ring)",
                "Gialin togʻay (traxeya halqasi)"
            ),
            latinClassification = "Cartilago hyalina",
            stain = LocalizedText("Hematoxylin & Eosin (H&E)", "Gematoksilin va Eozin (G&E)"),
            baseMagnification = "200×",
            sourceAttribution = LocalizedText(
                "HistoLab illustrative H&E rendering (sample content — verify with licensed slide atlas).",
                "HistoLab namunaviy G&E tasviri (namuna kontent — litsenziyalangan atlas bilan tekshiring)."
            ),
            description = LocalizedText(
                "Avascular skeletal tissue with smooth glassy basophilic matrix housing chondrocytes in lacunae, frequently grouped in isogenous clusters beneath a fibrous perichondrium.",
                "Qon tomirsiz tayanch toʻqima: tolali perixondriy ostida silliq shishasimon bazofil matritsa ichidagi lakunalarda izogen guruhlar hosil qiluvchi xondrotsitlar joylashgan."
            ),
            difficulty = Difficulty.INTERMEDIATE,
            annotations = listOf(
                AnnotationPin(
                    id = "cb_1", number = 1, xFraction = 0.68f, yFraction = 0.18f,
                    label = LocalizedText("Fibrous Perichondrium", "Tolali perixondriy (togʻay usti)"),
                    latinTerm = "Perichondrium",
                    description = LocalizedText(
                        "Dense vascular connective tissue sheath supplying nutrients by diffusion.",
                        "Diffuziya orqali oziqlantiruvchi zich qon tomirli biriktiruvchi toʻqima qobigʻi."
                    )
                ),
                AnnotationPin(
                    id = "cb_2", number = 2, xFraction = 0.50f, yFraction = 0.31f,
                    label = LocalizedText("Chondroblast", "Xondroblast"),
                    latinTerm = "Chondroblastus",
                    description = LocalizedText(
                        "Flattened matrix-forming cell located along the appositional growth zone.",
                        "Appozitsion oʻsish zonasida joylashgan yassi, matritsa hosil qiluvchi hujayra."
                    )
                ),
                AnnotationPin(
                    id = "cb_3", number = 3, xFraction = 0.48f, yFraction = 0.48f,
                    label = LocalizedText("Territorial Matrix", "Territorial matritsa"),
                    latinTerm = "Matrix territorialis",
                    description = LocalizedText(
                        "Darker basophilic proteoglycan-rich ring immediately surrounding each lacuna.",
                        "Har bir lakunani bevosita oʻrab turuvchi toʻqroq bazofil proteoglikan halqasi."
                    )
                ),
                AnnotationPin(
                    id = "cb_4", number = 4, xFraction = 0.34f, yFraction = 0.80f,
                    label = LocalizedText("Isogenous Group", "Izogen guruh"),
                    latinTerm = "Grex isogenus",
                    description = LocalizedText(
                        "Cluster of 2–4 daughter chondrocytes formed by interstitial mitosis in lacunae.",
                        "Lakunalarda interstitsial boʻlinishdan hosil boʻlgan 2–4 ta xondrotsit toʻplami."
                    )
                ),
                AnnotationPin(
                    id = "cb_5", number = 5, xFraction = 0.15f, yFraction = 0.55f,
                    label = LocalizedText("Interterritorial Matrix", "Interterritorial matritsa"),
                    latinTerm = "Matrix interterritorialis",
                    description = LocalizedText(
                        "Paler glassy extracellular zone containing finely masked type II collagen.",
                        "II tip kollagen tolalarini yashirib turuvchi och shishasimon hujayralararo zona."
                    )
                )
            )
        ),
        Specimen(
            id = "spec_blood",
            code = "SL-04",
            category = HistologyCategory.BLOOD,
            visualType = SpecimenVisualType.MICROGRAPH_BLOOD,
            isRenderedMicrograph = true,
            title = LocalizedText(
                "Peripheral Blood Smear",
                "Periferik qon surtmasi"
            ),
            latinClassification = "Sanguis periphericus",
            stain = LocalizedText("Wright-Giemsa Stain", "Rayt-Gimza boʻyogʻi"),
            baseMagnification = "1000×",
            sourceAttribution = LocalizedText(
                "HistoLab illustrative Wright-Giemsa rendering (sample content — verify with licensed slide atlas).",
                "HistoLab namunaviy Rayt-Gimza tasviri (namuna kontent — litsenziyalangan atlas bilan tekshiring)."
            ),
            description = LocalizedText(
                "Oil-immersion field dominated by anucleate biconcave erythrocytes with central pallor, accompanied by a segmented neutrophil, a small lymphocyte, and scattered platelet fragments.",
                "Markaziy oqarishi bor yadrosiz ikki botiq eritrotsitlar ustunlik qiladigan immersion maydon; unda segmentyadroli neytrofil, kichik limfotsit va trombotsitlar koʻrinadi."
            ),
            difficulty = Difficulty.BEGINNER,
            annotations = listOf(
                AnnotationPin(
                    id = "bl_1", number = 1, xFraction = 0.33f, yFraction = 0.46f,
                    label = LocalizedText("Segmented Neutrophil", "Segmentyadroli neytrofil"),
                    latinTerm = "Neutrophilus segmentonuclearis",
                    description = LocalizedText(
                        "Abundant phagocytic granulocyte showing a 3–5 lobed dark purple nucleus.",
                        "3–5 boʻlakli toʻq binafsha yadroga ega fagotsitar granulotsit."
                    )
                ),
                AnnotationPin(
                    id = "bl_2", number = 2, xFraction = 0.71f, yFraction = 0.34f,
                    label = LocalizedText("Lymphocyte", "Limfotsit"),
                    latinTerm = "Lymphocytus",
                    description = LocalizedText(
                        "Agranulocyte with a dense round nucleus and thin rim of pale blue cytoplasm.",
                        "Zich yumaloq yadro va yupqa havorang sitoplazma hoshiyali agranulotsit."
                    )
                ),
                AnnotationPin(
                    id = "bl_3", number = 3, xFraction = 0.55f, yFraction = 0.58f,
                    label = LocalizedText("Erythrocyte (RBC)", "Eritrotsit (qizil qon tanachasi)"),
                    latinTerm = "Erythrocytus",
                    description = LocalizedText(
                        "Anucleate biconcave disc (~7.5 µm) transporting oxygen via hemoglobin.",
                        "Gemoglobin yordamida kislorod tashuvchi yadrosiz ikki botiq disk (~7,5 mkm)."
                    )
                ),
                AnnotationPin(
                    id = "bl_4", number = 4, xFraction = 0.39f, yFraction = 0.20f,
                    label = LocalizedText("Platelet (Thrombocyte)", "Trombotsit"),
                    latinTerm = "Thrombocytus",
                    description = LocalizedText(
                        "Tiny anucleate cytoplasmic fragment derived from megakaryocytes for hemostasis.",
                        "Qon ivishida qatnashuvchi, megakariotsitdan ajralgan mayda sitoplazmatik boʻlak."
                    )
                ),
                AnnotationPin(
                    id = "bl_5", number = 5, xFraction = 0.18f, yFraction = 0.12f,
                    label = LocalizedText("Plasma Background", "Qon plazmasi foni"),
                    latinTerm = "Plasma sanguinis",
                    description = LocalizedText(
                        "Fluid extracellular matrix of blood containing water, albumin, and electrolytes.",
                        "Suv, albumin va elektrolitlardan iborat suyuq hujayralararo matritsa."
                    )
                )
            )
        ),
        Specimen(
            id = "spec_cardiac",
            code = "SL-05",
            category = HistologyCategory.MUSCLE,
            visualType = SpecimenVisualType.MICROGRAPH_CARDIAC,
            isRenderedMicrograph = true,
            title = LocalizedText(
                "Cardiac Muscle (Myocardium, L.S.)",
                "Yurak muskuli (miokard, boʻylama kesim)"
            ),
            latinClassification = "Textus muscularis cardiacus",
            stain = LocalizedText("Hematoxylin & Eosin (H&E)", "Gematoksilin va Eozin (G&E)"),
            baseMagnification = "400×",
            sourceAttribution = LocalizedText(
                "HistoLab illustrative H&E rendering (sample content — verify with licensed slide atlas).",
                "HistoLab namunaviy G&E tasviri (namuna kontent — litsenziyalangan atlas bilan tekshiring)."
            ),
            description = LocalizedText(
                "Branching striated cardiomyocytes united end-to-end by dark intercalated discs, each displaying a single centrally located oval nucleus.",
                "Toʻq kiritma disklar bilan uchma-uch birikkan tarmoqlanuvchi koʻndalang-targʻil kardiomiotsitlar; har birida bitta markaziy oval yadro joylashgan."
            ),
            difficulty = Difficulty.INTERMEDIATE,
            annotations = listOf(
                AnnotationPin(
                    id = "ms_1", number = 1, xFraction = 0.54f, yFraction = 0.25f,
                    label = LocalizedText("Intercalated Disc", "Kiritma disk"),
                    latinTerm = "Discus intercalatus",
                    description = LocalizedText(
                        "Step-like junctional complex with gap junctions and desmosomes synchronizing contraction.",
                        "Qisqarishni sinxronlovchi tirqishli tutashma va desmosomalardan iborat pogʻonasimon birikma."
                    )
                ),
                AnnotationPin(
                    id = "ms_2", number = 2, xFraction = 0.44f, yFraction = 0.21f,
                    label = LocalizedText("Central Oval Nucleus", "Markaziy oval yadro"),
                    latinTerm = "Nucleus centralis",
                    description = LocalizedText(
                        "Single centrally placed euchromatic nucleus distinguishing cardiac from skeletal fibers.",
                        "Yurak tolasini skelet muskulidan farqlovchi bitta markaziy joylashgan yadro."
                    )
                ),
                AnnotationPin(
                    id = "ms_3", number = 3, xFraction = 0.32f, yFraction = 0.44f,
                    label = LocalizedText("Branching Fiber Junction", "Tarmoqlanuvchi tola"),
                    latinTerm = "Anastomosis myocardiocytorum",
                    description = LocalizedText(
                        "Y-shaped bifurcation creating a functional myocardial syncytium.",
                        "Funksional miokard sinsitiysini hosil qiluvchi Y-simon tarmoqlanish."
                    )
                ),
                AnnotationPin(
                    id = "ms_4", number = 4, xFraction = 0.74f, yFraction = 0.53f,
                    label = LocalizedText("Cross-Striations", "Koʻndalang targʻillik"),
                    latinTerm = "Striae transversae",
                    description = LocalizedText(
                        "Alternating A and I bands produced by organized actin-myosin sarcomeres.",
                        "Tartibli aktin-miozin sarkomerlari hosil qiluvchi almashinuvchi A va I disklar."
                    )
                ),
                AnnotationPin(
                    id = "ms_5", number = 5, xFraction = 0.62f, yFraction = 0.33f,
                    label = LocalizedText("Endomysium & Capillary", "Endomiziy va kapillyar"),
                    latinTerm = "Endomysium",
                    description = LocalizedText(
                        "Delicate vascular connective tissue supplying continuous aerobic metabolism.",
                        "Uzluksiz aerob metabolizmni taʼminlovchi nozik qon tomirli biriktiruvchi qatlam."
                    )
                )
            )
        ),
        Specimen(
            id = "spec_nervous",
            code = "SL-06",
            category = HistologyCategory.NERVOUS,
            visualType = SpecimenVisualType.SCHEMATIC_NERVOUS,
            isRenderedMicrograph = false,
            title = LocalizedText(
                "Multipolar Motor Neuron & Neuroglia",
                "Koʻp qutbli harakat neyroni va neyrogliya"
            ),
            latinClassification = "Neuronum multipolare",
            stain = LocalizedText("Nissl / H&E Schematic", "Nissl / G&E sxemasi"),
            baseMagnification = "400×",
            sourceAttribution = LocalizedText(
                "HistoLab vector scientific schematic (sample content — verify with licensed slide atlas).",
                "HistoLab ilmiy vektor sxemasi (namuna kontent — litsenziyalangan atlas bilan tekshiring)."
            ),
            description = LocalizedText(
                "Large stellate cell body containing basophilic Nissl bodies and a prominent pale nucleus with owl-eye nucleolus, radiating dendrites and a single myelinated axon.",
                "Bazofil Nissl tanachalari hamda yirik yadrochali och yadroga ega yulduzsimon soma, shuningdek dendritlar va bitta miyelinli akson."
            ),
            difficulty = Difficulty.ADVANCED,
            annotations = listOf(
                AnnotationPin(
                    id = "nv_1", number = 1, xFraction = 0.36f, yFraction = 0.44f,
                    label = LocalizedText("Nucleus & Nucleolus", "Yadro va yadrocha"),
                    latinTerm = "Nucleus et nucleolus",
                    description = LocalizedText(
                        "Large euchromatic 'owl-eye' nucleus indicating high transcriptional activity.",
                        "Yuqori transkripsion faollikni koʻrsatuvchi yirik och yadro va aniq yadrocha."
                    )
                ),
                AnnotationPin(
                    id = "nv_2", number = 2, xFraction = 0.28f, yFraction = 0.56f,
                    label = LocalizedText("Nissl Bodies (rER)", "Nissl tanachalari (donador EPT)"),
                    latinTerm = "Substantia chromatophila",
                    description = LocalizedText(
                        "Basophilic clumps of rough endoplasmic reticulum and polyribosomes.",
                        "Donador endoplazmatik toʻr va poliribosomalarning bazofil toʻplamlari."
                    )
                ),
                AnnotationPin(
                    id = "nv_3", number = 3, xFraction = 0.16f, yFraction = 0.25f,
                    label = LocalizedText("Dendrites", "Dendritlar"),
                    latinTerm = "Dendrita",
                    description = LocalizedText(
                        "Branched tapering processes receiving excitatory and inhibitory synaptic inputs.",
                        "Qoʻzgʻatuvchi va tormozlovchi sinaptik signallarni qabul qiluvchi tarmoqlangan oʻsimtalar."
                    )
                ),
                AnnotationPin(
                    id = "nv_4", number = 4, xFraction = 0.62f, yFraction = 0.58f,
                    label = LocalizedText("Myelin Sheath", "Miyelin qobigʻi"),
                    latinTerm = "Stratum myelini",
                    description = LocalizedText(
                        "Lipid-rich insulating wrap accelerating saltatory action potential conduction.",
                        "Harakat potensialining sakrovchan oʻtkazilishini tezlashtiruvchi lipidli qobiq."
                    )
                ),
                AnnotationPin(
                    id = "nv_5", number = 5, xFraction = 0.74f, yFraction = 0.64f,
                    label = LocalizedText("Node of Ranvier", "Ranvye boʻgʻini"),
                    latinTerm = "Nodus neurofibrae",
                    description = LocalizedText(
                        "Unmyelinated axonal gap rich in voltage-gated sodium channels.",
                        "Kuchlanishga bogʻliq natriy kanallariga boy miyelinsiz akson oraligʻi."
                    )
                )
            )
        ),
        Specimen(
            id = "spec_artery",
            code = "SL-07",
            category = HistologyCategory.CARDIOVASCULAR,
            visualType = SpecimenVisualType.SCHEMATIC_ARTERY,
            isRenderedMicrograph = false,
            title = LocalizedText(
                "Muscular Artery Cross-Section",
                "Mushak tipidagi arteriya koʻndalang kesimi"
            ),
            latinClassification = "Arteria muscularis",
            stain = LocalizedText("H&E Wall Layer Schematic", "G&E devor qatlamlari sxemasi"),
            baseMagnification = "100×",
            sourceAttribution = LocalizedText(
                "HistoLab vector scientific schematic (sample content — verify with licensed slide atlas).",
                "HistoLab ilmiy vektor sxemasi (namuna kontent — litsenziyalangan atlas bilan tekshiring)."
            ),
            description = LocalizedText(
                "Three concentric tunics surround a round lumen: thin tunica intima with scalloped internal elastic lamina, thick smooth-muscle tunica media, and fibrous tunica adventitia.",
                "Dumaloq boʻshliqni uchta konsentrik qavat oʻraydi: ichki elastik membranali yupqa intima, qalin silliq mushakli media va tolali adventitsiya."
            ),
            difficulty = Difficulty.INTERMEDIATE,
            annotations = listOf(
                AnnotationPin(
                    id = "cv_1", number = 1, xFraction = 0.50f, yFraction = 0.50f,
                    label = LocalizedText("Vascular Lumen", "Tomir boʻshligʻi"),
                    latinTerm = "Lumen vasis",
                    description = LocalizedText(
                        "Blood-conducting central channel lined by non-thrombogenic endothelium.",
                        "Trombozga qarshi endoteliy bilan qoplangan markaziy qon oʻtkazuvchi kanal."
                    )
                ),
                AnnotationPin(
                    id = "cv_2", number = 2, xFraction = 0.61f, yFraction = 0.44f,
                    label = LocalizedText("Tunica Intima", "Ichki qavat (tunica intima)"),
                    latinTerm = "Tunica intima",
                    description = LocalizedText(
                        "Simple squamous endothelium resting on subendothelial connective tissue.",
                        "Subendotelial qatlam ustidagi bir qavatli yassi endoteliy."
                    )
                ),
                AnnotationPin(
                    id = "cv_3", number = 3, xFraction = 0.64f, yFraction = 0.56f,
                    label = LocalizedText("Internal Elastic Lamina", "Ichki elastik membrana"),
                    latinTerm = "Membrana elastica interna",
                    description = LocalizedText(
                        "Prominent wavy refractile band clearly delineating intima from media.",
                        "Intimani mediadan aniq ajratuvchi toʻlqinsimon yaltiroq elastik chiziq."
                    )
                ),
                AnnotationPin(
                    id = "cv_4", number = 4, xFraction = 0.75f, yFraction = 0.50f,
                    label = LocalizedText("Tunica Media", "Oʻrta qavat (tunica media)"),
                    latinTerm = "Tunica media",
                    description = LocalizedText(
                        "Thick concentric layers of smooth muscle cells controlling vascular tone.",
                        "Tomir tonusini boshqaruvchi qalin konsentrik silliq mushak qatlamlari."
                    )
                ),
                AnnotationPin(
                    id = "cv_5", number = 5, xFraction = 0.87f, yFraction = 0.36f,
                    label = LocalizedText("Tunica Adventitia", "Tashqi qavat (tunica adventitia)"),
                    latinTerm = "Tunica externa",
                    description = LocalizedText(
                        "Outer collagenous sheath containing vasa vasorum and autonomic nerves.",
                        "Vasa vasorum va avtonom nervlarni oʻz ichiga olgan tashqi kollagen qobigʻi."
                    )
                )
            )
        ),
        Specimen(
            id = "spec_intestine",
            code = "SL-08",
            category = HistologyCategory.DIGESTIVE,
            visualType = SpecimenVisualType.SCHEMATIC_INTESTINE,
            isRenderedMicrograph = false,
            title = LocalizedText(
                "Small Intestine Mucosa & Villus",
                "Ingichka ichak shilliq qavati va vorsinkasi"
            ),
            latinClassification = "Tunica mucosa intestini tenuis",
            stain = LocalizedText("H&E Layered Schematic", "G&E qatlamli sxemasi"),
            baseMagnification = "100×",
            sourceAttribution = LocalizedText(
                "HistoLab vector scientific schematic (sample content — verify with licensed slide atlas).",
                "HistoLab ilmiy vektor sxemasi (namuna kontent — litsenziyalangan atlas bilan tekshiring)."
            ),
            description = LocalizedText(
                "Finger-like mucosal villi project into the lumen above tubular intestinal crypts of Lieberkühn, supported by lamina propria with central lacteal, muscularis mucosae, and submucosa.",
                "Barmoqsimon vorsinkalar Liberyukun kriptalari ustidan boʻshliqqa chiqib turadi; markaziy limfa kapillyari, mushak plastinkasi va shilliq osti qavati koʻrsatilgan."
            ),
            difficulty = Difficulty.ADVANCED,
            annotations = listOf(
                AnnotationPin(
                    id = "dg_1", number = 1, xFraction = 0.35f, yFraction = 0.25f,
                    label = LocalizedText("Intestinal Villus", "Ichak vorsinkasi"),
                    latinTerm = "Villus intestinalis",
                    description = LocalizedText(
                        "Mucosal projection lined by enterocytes maximizing nutrient absorption.",
                        "Ozuqa soʻrilishini maksimal oshiruvchi, enterotsitlar bilan qoplangan oʻsimta."
                    )
                ),
                AnnotationPin(
                    id = "dg_2", number = 2, xFraction = 0.35f, yFraction = 0.42f,
                    label = LocalizedText("Central Lacteal", "Markaziy limfa kapillyari"),
                    latinTerm = "Vas lymphaticum centrale",
                    description = LocalizedText(
                        "Blind-ended lymphatic capillary absorbing dietary lipids as chylomicrons.",
                        "Oziq lipidlarini xilomikron shaklida soʻruvchi berk uchli limfa kapillyari."
                    )
                ),
                AnnotationPin(
                    id = "dg_3", number = 3, xFraction = 0.64f, yFraction = 0.62f,
                    label = LocalizedText("Crypt of Lieberkühn", "Liberyukun kriptasi"),
                    latinTerm = "Glandula intestinalis",
                    description = LocalizedText(
                        "Tubular mucosal invagination housing stem cells and antimicrobial Paneth cells.",
                        "Ildiz hujayralar va Panet hujayralari joylashgan naychasimon chuqurcha."
                    )
                ),
                AnnotationPin(
                    id = "dg_4", number = 4, xFraction = 0.50f, yFraction = 0.77f,
                    label = LocalizedText("Muscularis Mucosae", "Shilliq qavat mushak plastinkasi"),
                    latinTerm = "Lamina muscularis mucosae",
                    description = LocalizedText(
                        "Thin smooth muscle band generating gentle local movements of villi.",
                        "Vorsinkalarning mahalliy yengil harakatini taʼminlovchi yupqa silliq mushak."
                    )
                ),
                AnnotationPin(
                    id = "dg_5", number = 5, xFraction = 0.50f, yFraction = 0.89f,
                    label = LocalizedText("Submucosa", "Shilliq osti qavati"),
                    latinTerm = "Tela submucosa",
                    description = LocalizedText(
                        "Dense irregular connective tissue holding larger vessels and Meissner's plexus.",
                        "Yirik tomirlar va Meyssner chigaliga ega zich shakllanmagan biriktiruvchi qavat."
                    )
                )
            )
        )
    )

    fun findById(id: String): Specimen = specimens.find { it.id == id } ?: specimens.first()

    fun findByCategory(category: HistologyCategory): Specimen =
        specimens.find { it.category == category } ?: specimens.first()
}
