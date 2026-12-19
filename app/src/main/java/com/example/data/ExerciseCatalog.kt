package com.example.data

import com.example.model.Difficulty
import com.example.model.IdentifyExercise
import com.example.model.LabelExercise
import com.example.model.LabelTarget
import com.example.model.LocalizedText

object ExerciseCatalog {

    val identifyExercises: List<IdentifyExercise> = listOf(
        // Beginner
        IdentifyExercise(
            id = "id_ep",
            specimenId = "spec_epithelium",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Observe the single row of tall cells, pale mucus-filled oval cells, and apical fringe bordering a free lumen.",
                "Erkin boʻshliq chegarasidagi bitta qator baland hujayralar, och shilimshiq hujayralar va apikal hoshiyani kuzating."
            ),
            options = listOf(
                LocalizedText("Simple Columnar Epithelium", "Bir qavatli ustunsimon epiteliy"),
                LocalizedText("Stratified Squamous Epithelium", "Koʻp qavatli yassi epiteliy"),
                LocalizedText("Hyaline Cartilage", "Gialin togʻay"),
                LocalizedText("Smooth Muscle Tissue", "Silliq muskul toʻqimasi")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Aligned basal oval nuclei, goblet cells, and an apical microvillous brush border are classic hallmarks of simple columnar absorptive epithelium.",
                "Bir tekis bazal oval yadrolar, qadahsimon hujayralar va apikal mikrovorsinkali hoshiya bir qavatli ustunsimon epiteliyning klassik belgilaridir."
            )
        ),
        IdentifyExercise(
            id = "id_blood",
            specimenId = "spec_blood",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Note abundant uniform pink circular discs lacking nuclei alongside rare purple multi-lobed and round leukocytes.",
                "Yadrosiz pushti dumaloq disklar hamda kam sonli binafsha boʻlakli va yumaloq leykotsitlarga eʼtibor bering."
            ),
            options = listOf(
                LocalizedText("Loose Connective Tissue", "Gʻovak biriktiruvchi toʻqima"),
                LocalizedText("Peripheral Blood Smear", "Periferik qon surtmasi"),
                LocalizedText("Compact Bone (Osteon)", "Zich suyak (osteon)"),
                LocalizedText("Adipose Tissue", "Yogʻ toʻqimasi")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Anucleate biconcave erythrocytes with central pallor, segmented neutrophils, small lymphocytes, and platelets clearly indicate peripheral blood.",
                "Markaziy oqarishli yadrosiz eritrotsitlar, segmentyadroli neytrofil, limfotsit va trombotsitlar periferik qon surtmasini aniq koʻrsatadi."
            )
        ),
        IdentifyExercise(
            id = "id_ct",
            specimenId = "spec_connective",
            difficulty = Difficulty.BEGINNER,
            prompt = LocalizedText(
                "Identify the tissue dominated by loose ground substance, thick wavy collagen bundles, thin elastic threads, and spindle cells.",
                "Moʻl asosiy modda, qalin toʻlqinsimon kollagen tutamlari, ingichka elastik tolalar va urchuqsimon hujayralar ustun boʻlgan toʻqimani aniqlang."
            ),
            options = listOf(
                LocalizedText("Dense Regular Tendon", "Zich tartibli pay toʻqimasi"),
                LocalizedText("Skeletal Muscle", "Skelet muskuli"),
                LocalizedText("Loose Areolar Connective Tissue", "Gʻovak tolali biriktiruvchi toʻqima"),
                LocalizedText("Transitional Epithelium", "Oʻtuvchi epiteliy")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Unlike tightly packed tendon fibers, loose areolar connective tissue displays abundant open ground substance with diverse fiber types and fibroblasts.",
                "Zich joylashgan pay tolalaridan farqli ravishda, gʻovak biriktiruvchi toʻqima och asosiy modda va turli tolalar hamda fibroblastlarga boy."
            )
        ),
        // Intermediate
        IdentifyExercise(
            id = "id_cart",
            specimenId = "spec_cartilage",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "Notice the smooth glassy basophilic matrix, paired cells inside clear lacunae, and pink fibrous sheath along the edge.",
                "Silliq shishasimon bazofil matritsa, shaffof lakunalardagi juft hujayralar va chetdagi pushti tolali qobiqni kuzating."
            ),
            options = listOf(
                LocalizedText("Elastic Cartilage", "Elastik togʻay"),
                LocalizedText("Fibrocartilage", "Tolali togʻay"),
                LocalizedText("Hyaline Cartilage", "Gialin togʻay"),
                LocalizedText("Spongy (Trabecular) Bone", "Gʻovak suyak")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Hyaline cartilage exhibits a homogeneous glassy matrix (type II collagen masked by proteoglycans), isogenous groups in lacunae, and a fibrous perichondrium.",
                "Gialin togʻay bir jinsli shishasimon matritsa, lakunalardagi izogen guruhlar va tolali perixondriy bilan xarakterlanadi."
            )
        ),
        IdentifyExercise(
            id = "id_cardiac",
            specimenId = "spec_cardiac",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "Observe striated branching fibers bearing single central oval nuclei and sharp transverse dark step-like junctions.",
                "Bitta markaziy oval yadroli tarmoqlanuvchi targʻil tolalar va keskin koʻndalang toʻq pogʻonasimon birikmalarni kuzating."
            ),
            options = listOf(
                LocalizedText("Skeletal Muscle", "Skelet muskuli"),
                LocalizedText("Cardiac Muscle", "Yurak muskuli"),
                LocalizedText("Smooth Muscle", "Silliq muskul"),
                LocalizedText("Dense Connective Tissue", "Zich biriktiruvchi toʻqima")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Only cardiac muscle combines cross-striations, branching anastomoses, central single nuclei, and intercalated discs.",
                "Faqat yurak muskulida koʻndalang targʻillik, tarmoqlanish, bitta markaziy yadro va kiritma disklar birgalikda uchraydi."
            )
        ),
        IdentifyExercise(
            id = "id_artery",
            specimenId = "spec_artery",
            difficulty = Difficulty.INTERMEDIATE,
            prompt = LocalizedText(
                "Examine the thick concentric wall featuring a scalloped inner elastic band, abundant smooth muscle, and outer fibrous sheath.",
                "Toʻlqinsimon ichki elastik tasma, qalin silliq mushak qatlami va tashqi tolali qobiqli konsentrik devorni tahlil qiling."
            ),
            options = listOf(
                LocalizedText("Large Vein", "Yirik vena"),
                LocalizedText("Lymphatic Capillary", "Limfa kapillyari"),
                LocalizedText("Muscular Artery", "Mushak tipidagi arteriya"),
                LocalizedText("Peripheral Nerve Trunk", "Periferik nerv poyasi")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "A circular lumen, prominent wavy internal elastic lamina, and thick smooth-muscle tunica media identify a muscular (distributing) artery.",
                "Dumaloq boʻshliq, yaqqol toʻlqinsimon ichki elastik membrana va qalin tunica media mushak tipidagi arteriyani bildiradi."
            )
        ),
        // Advanced
        IdentifyExercise(
            id = "id_nervous",
            specimenId = "spec_nervous",
            difficulty = Difficulty.ADVANCED,
            prompt = LocalizedText(
                "Look for the stellate cell body with basophilic cytoplasmic clumps, an 'owl-eye' nucleus, and a segmented lipid-insulated process.",
                "Bazofil sitoplazmatik toʻplamlarga, 'boyqush koʻzi' yadrosiga va segmentlangan lipidli oʻsimtaga ega yulduzsimon hujayrani kuzating."
            ),
            options = listOf(
                LocalizedText("Multipolar Motor Neuron", "Koʻp qutbli harakat neyroni"),
                LocalizedText("Osteocyte in Lacuna", "Lakuna ichidagi osteotsit"),
                LocalizedText("Macrophage", "Makrofag"),
                LocalizedText("Purkinje Fiber", "Purkinye tolasi")
            ),
            correctIndex = 0,
            explanation = LocalizedText(
                "Large euchromatic nucleus with prominent nucleolus, Nissl bodies (rER), multiple dendrites, and a myelinated axon with nodes of Ranvier define a multipolar neuron.",
                "Yirik yadrochali och yadro, Nissl tanachalari, koʻp dendritlar va Ranvye boʻgʻinli miyelinli akson koʻp qutbli neyronni belgilaydi."
            )
        ),
        IdentifyExercise(
            id = "id_intestine",
            specimenId = "spec_intestine",
            difficulty = Difficulty.ADVANCED,
            prompt = LocalizedText(
                "Evaluate the finger-like mucosal projections containing central lymphatic channels above tubular glands and muscularis mucosae.",
                "Markaziy limfa kapillyariga ega barmoqsimon shilliq oʻsimtalar, naychasimon bezlar va mushak plastinkasini baholang."
            ),
            options = listOf(
                LocalizedText("Esophageal Mucosa", "Qiziloʻngach shilliq qavati"),
                LocalizedText("Gastric Fundus", "Oshqozon tubi"),
                LocalizedText("Small Intestine Mucosa", "Ingichka ichak shilliq qavati"),
                LocalizedText("Tracheal Mucosa", "Traxeya shilliq qavati")
            ),
            correctIndex = 2,
            explanation = LocalizedText(
                "Villi containing central lacteals combined with crypts of Lieberkühn and goblet-cell-rich epithelium uniquely characterize the small intestine.",
                "Markaziy limfa kapillyarli vorsinkalar, Liberyukun kriptalari va qadahsimon hujayrali epiteliy ingichka ichakka xosdir."
            )
        )
    )

    val labelExercises: List<LabelExercise> = SpecimenCatalog.specimens.map { specimen ->
        val selectedPins = specimen.annotations.take(5)
        LabelExercise(
            id = "lbl_${specimen.id}",
            specimenId = specimen.id,
            title = specimen.title,
            instruction = LocalizedText(
                "Tap each numbered marker on the specimen and match it to the accurate histological structure.",
                "Preparatdagi har bir raqamli belgini bosing va mos gistologik tuzilmani tanlang."
            ),
            targets = selectedPins.map { pin ->
                LabelTarget(
                    pinId = pin.id,
                    number = pin.number,
                    correctOption = pin.label,
                    latinTerm = pin.latinTerm
                )
            }
        )
    }
}
