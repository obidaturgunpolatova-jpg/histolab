package com.example.data

import com.example.model.Difficulty
import com.example.model.HistologyCategory
import com.example.model.LocalizedText
import com.example.model.QuizQuestion

object QuizBankPart1 {
    val questions: List<QuizQuestion> = listOf(
        // EPITHELIAL (5)
        QuizQuestion(
            "q_ep_1", HistologyCategory.EPITHELIAL, Difficulty.BEGINNER,
            LocalizedText("Which structural feature separates epithelial tissue from underlying connective tissue?", "Epitelial toʻqimani ostki biriktiruvchi toʻqimadan qaysi tuzilma ajratadi?"),
            listOf(LocalizedText("Basement membrane", "Bazal membrana"), LocalizedText("Intercalated disc", "Kiritma disk"), LocalizedText("Perichondrium", "Perixondriy"), LocalizedText("Endomysium", "Endomiziy")),
            0,
            LocalizedText("Epithelia rest on an acellular basement membrane composed of basal and reticular laminae.", "Epiteliy bazal va retikular laminalardan tashkil topgan hujayrasiz bazal membrana ustida yotadi.")
        ),
        QuizQuestion(
            "q_ep_2", HistologyCategory.EPITHELIAL, Difficulty.BEGINNER,
            LocalizedText("What do goblet cells primarily secrete onto the epithelial surface?", "Qadahsimon hujayralar epiteliy yuzasiga asosan nima ajratadi?"),
            listOf(LocalizedText("Collagen", "Kollagen"), LocalizedText("Mucin (mucus)", "Mutsin (shilliq)"), LocalizedText("Insulin", "Insulin"), LocalizedText("Elastin", "Elastin")),
            1,
            LocalizedText("Goblet cells are unicellular exocrine glands packed with mucin granules that form protective mucus.", "Qadahsimon hujayralar himoya shilliq hosil qiluvchi mutsin donachalariga boy bir hujayrali bezlardir.")
        ),
        QuizQuestion(
            "q_ep_3", HistologyCategory.EPITHELIAL, Difficulty.INTERMEDIATE,
            LocalizedText("Which epithelium lines the trachea and propels mucus upward?", "Traxeyani qoplovchi va shilliqni yuqoriga siljituvchi epiteliy qaysi?"),
            listOf(LocalizedText("Simple squamous", "Bir qavatli yassi"), LocalizedText("Transitional epithelium", "Oʻtuvchi epiteliy"), LocalizedText("Pseudostratified ciliated columnar", "Koʻp qatorli kiprikli ustunsimon"), LocalizedText("Keratinized stratified squamous", "Muguzlanuvchi koʻp qavatli yassi")),
            2,
            LocalizedText("All cells touch the basement membrane in pseudostratified epithelium, while apical cilia drive the mucociliary escalator.", "Koʻp qatorli epiteliyada barcha hujayralar bazal membranaga tegadi, kipriklar esa shilliqni yuqoriga haydaydi.")
        ),
        QuizQuestion(
            "q_ep_4", HistologyCategory.EPITHELIAL, Difficulty.INTERMEDIATE,
            LocalizedText("Which intercellular junction seals paracellular gaps to prevent free leakage between enterocytes?", "Enterotsitlar orasidagi tirqishdan moddalar oʻtishini qaysi tutashma toʻsadi?"),
            listOf(LocalizedText("Gap junction", "Tirqishli tutashma"), LocalizedText("Zonula occludens (tight junction)", "Zonula occludens (zich tutashma)"), LocalizedText("Hemidesmosome", "Gemidesmosoma"), LocalizedText("Focal adhesion", "Fokal adgeziya")),
            1,
            LocalizedText("Tight junctions (zonula occludens) fuse adjacent apical membranes to maintain polarized transport.", "Zich tutashmalar qoʻshni apikal membranalarni jips birlashtirib, qutblangan transportni saqlaydi.")
        ),
        QuizQuestion(
            "q_ep_5", HistologyCategory.EPITHELIAL, Difficulty.ADVANCED,
            LocalizedText("How are epithelial cells supplied with oxygen and nutrients?", "Epitelial hujayralar kislorod va ozuqa moddalar bilan qanday taʼminlanadi?"),
            listOf(LocalizedText("Direct intraepithelial arterioles", "Epiteliy ichidagi arteriolalar orqali"), LocalizedText("Diffusion from lamina propria capillaries", "Xususiy plastinka kapillyarlaridan diffuziya orqali"), LocalizedText("Lymphatic lacteals only", "Faqat limfa kapillyarlari orqali"), LocalizedText("Self-vascularization", "Ichki tomirlar orqali")),
            1,
            LocalizedText("Because epithelium is avascular, nutrients diffuse across the basement membrane from underlying connective tissue capillaries.", "Epiteliy qon tomirsiz boʻlgani uchun ozuqa moddalar ostki biriktiruvchi toʻqima kapillyarlaridan diffuziya orqali oʻtadi.")
        ),
        // CONNECTIVE (5)
        QuizQuestion(
            "q_ct_1", HistologyCategory.CONNECTIVE, Difficulty.BEGINNER,
            LocalizedText("Which protein fiber confers high tensile strength in thick pink wavy bundles?", "Qalin pushti toʻlqinsimon tutamlarda choʻzilishga yuqori chidamlilik beruvchi tola qaysi?"),
            listOf(LocalizedText("Collagen fiber", "Kollagen tola"), LocalizedText("Elastic fiber", "Elastik tola"), LocalizedText("Myosin filament", "Miozin ipi"), LocalizedText("Actin microvillus", "Aktin mikrovorsinkasi")),
            0,
            LocalizedText("Type I collagen forms thick eosinophilic bundles resisting tensile force in dermis and tendons.", "I tip kollagen derma va paylarda choʻzilishga chidamli qalin eozinofil tutamlar hosil qiladi.")
        ),
        QuizQuestion(
            "q_ct_2", HistologyCategory.CONNECTIVE, Difficulty.BEGINNER,
            LocalizedText("Which cell stores histamine and heparin for immediate hypersensitivity responses?", "Tezkor allergik javob uchun gistamin va geparin saqlovchi hujayra qaysi?"),
            listOf(LocalizedText("Adipocyte", "Adipotsit"), LocalizedText("Mast cell", "Semiz hujayra"), LocalizedText("Osteocyte", "Osteotsit"), LocalizedText("Endothelial cell", "Endoteliotsit")),
            1,
            LocalizedText("Mast cells release preformed histamine and heparin granules upon IgE cross-linking.", "Semiz hujayralar IgE bogʻlanganda gistamin va geparin donachalarini ajratadi.")
        ),
        QuizQuestion(
            "q_ct_3", HistologyCategory.CONNECTIVE, Difficulty.INTERMEDIATE,
            LocalizedText("How does dense regular connective tissue differ from dense irregular connective tissue?", "Zich shakllangan biriktiruvchi toʻqima shakllanmagandan nimasi bilan farq qiladi?"),
            listOf(LocalizedText("Lack of fibroblasts", "Fibroblastlarning yoʻqligi"), LocalizedText("Parallel aligned collagen bundles", "Parallel tartibli kollagen tutamlari"), LocalizedText("Mineralized matrix", "Minerallashgan matritsa"), LocalizedText("Presence of cilia", "Kipriklar mavjudligi")),
            1,
            LocalizedText("Tendons and ligaments show tightly packed parallel bundles aligned along one axis of pull.", "Pay va boylamlarda kollagen tutamlari bitta tortish oʻqi boʻylab zich parallel joylashgan.")
        ),
        QuizQuestion(
            "q_ct_4", HistologyCategory.CONNECTIVE, Difficulty.INTERMEDIATE,
            LocalizedText("Which tissue forms the delicate reticular meshwork supporting lymph nodes and spleen?", "Limfa tugunlari va taloqning nozik karkasini qaysi toʻqima hosil qiladi?"),
            listOf(LocalizedText("Reticular tissue (type III collagen)", "Retikular toʻqima (III tip kollagen)"), LocalizedText("Hyaline cartilage", "Gialin togʻay"), LocalizedText("Compact bone", "Zich suyak"), LocalizedText("Smooth muscle", "Silliq muskul")),
            0,
            LocalizedText("Reticular fibers made of type III collagen create an open scaffolding for lymphoid cells.", "III tip kollagendan iborat retikular tolalar limfoid hujayralar uchun och karkas yaratadi.")
        ),
        QuizQuestion(
            "q_ct_5", HistologyCategory.CONNECTIVE, Difficulty.ADVANCED,
            LocalizedText("Which resident cell of connective tissue secretes circulating immunoglobulins (antibodies)?", "Biriktiruvchi toʻqimadagi qaysi hujayra immunoglobulin (antitana) ishlab chiqaradi?"),
            listOf(LocalizedText("Fibroblast", "Fibroblast"), LocalizedText("Plasma cell", "Plazmotsit"), LocalizedText("Macrophage", "Makrofag"), LocalizedText("Pericyte", "Peritsit")),
            1,
            LocalizedText("Plasma cells differentiate from activated B lymphocytes and display clock-face chromatin and abundant rER.", "Plazmotsitlar faollashgan B-limfotsitlardan hosil boʻlib, antitanalar ishlab chiqaradi.")
        ),
        // CARTILAGE & BONE (5)
        QuizQuestion(
            "q_cb_1", HistologyCategory.CARTILAGE_BONE, Difficulty.BEGINNER,
            LocalizedText("What cavity houses mature chondrocytes within cartilage matrix?", "Togʻay matritsasi ichida yetuk xondrotsitlar joylashgan boʻshliq nima deyiladi?"),
            listOf(LocalizedText("Lacuna", "Lakuna"), LocalizedText("Lumen", "Lyumen"), LocalizedText("Villus", "Vorsinka"), LocalizedText("Synapse", "Sinaps")),
            0,
            LocalizedText("Chondrocytes reside inside small matrix cavities called lacunae.", "Xondrotsitlar matritsa ichidagi kichik boʻshliqlar — lakunalarda yashaydi.")
        ),
        QuizQuestion(
            "q_cb_2", HistologyCategory.CARTILAGE_BONE, Difficulty.INTERMEDIATE,
            LocalizedText("Which collagen type predominates inside hyaline cartilage matrix?", "Gialin togʻay matritsasida qaysi kollagen tipi ustunlik qiladi?"),
            listOf(LocalizedText("Type I", "I tip"), LocalizedText("Type II", "II tip"), LocalizedText("Type III", "III tip"), LocalizedText("Type IV", "IV tip")),
            1,
            LocalizedText("Fine type II collagen fibrils share the same refractive index as proteoglycans, yielding a glassy look.", "Nozik II tip kollagen tolalari proteoglikanlar bilan bir xil nur sindirib, shishasimon koʻrinish beradi.")
        ),
        QuizQuestion(
            "q_cb_3", HistologyCategory.CARTILAGE_BONE, Difficulty.INTERMEDIATE,
            LocalizedText("Which cartilage type lacks a perichondrium and endures heavy compression in intervertebral discs?", "Perixondriysi boʻlmagan va umurtqalararo disklarda bosimga chidaydigan togʻay qaysi?"),
            listOf(LocalizedText("Elastic cartilage", "Elastik togʻay"), LocalizedText("Fibrocartilage", "Tolali togʻay"), LocalizedText("Tracheal hyaline cartilage", "Traxeya gialin togʻayi"), LocalizedText("Compact bone", "Zich suyak")),
            1,
            LocalizedText("Fibrocartilage combines thick type I collagen bundles with chondrocyte rows and lacks a perichondrium.", "Tolali togʻay qalin I tip kollagen tutamlariga ega va perixondriyga ega emas.")
        ),
        QuizQuestion(
            "q_cb_4", HistologyCategory.CARTILAGE_BONE, Difficulty.INTERMEDIATE,
            LocalizedText("What is the multinucleated cell responsible for resorbing mineralized bone matrix?", "Minerallashgan suyak matritsasini yemiruvchi koʻp yadroli hujayra qaysi?"),
            listOf(LocalizedText("Osteoblast", "Osteoblast"), LocalizedText("Osteocyte", "Osteotsit"), LocalizedText("Osteoclast", "Osteoklast"), LocalizedText("Chondroblast", "Xondroblast")),
            2,
            LocalizedText("Osteoclasts originate from monocyte-macrophage lineage and occupy Howship's lacunae.", "Osteoklastlar monotsit-makrofag qatoridan kelib chiqib, suyak rezorbsiyasini amalga oshiradi.")
        ),
        QuizQuestion(
            "q_cb_5", HistologyCategory.CARTILAGE_BONE, Difficulty.ADVANCED,
            LocalizedText("What is the functional cylindrical structural unit of mature compact bone?", "Yetuk zich suyakning silindrsimon funksional tuzilma birligi nima?"),
            listOf(LocalizedText("Osteon (Haversian system)", "Osteon (Gavers tizimi)"), LocalizedText("Isogenous group", "Izogen guruh"), LocalizedText("Sarcomere", "Sarkomer"), LocalizedText("Crypt of Lieberkühn", "Liberyukun kriptasi")),
            0,
            LocalizedText("Osteons consist of concentric mineralized lamellae encircling a vascular central Haversian canal.", "Osteonlar markaziy Gavers kanalini oʻrab oluvchi konsentrik minerallashgan plastinkalardan iborat.")
        ),
        // BLOOD (5)
        QuizQuestion(
            "q_bl_1", HistologyCategory.BLOOD, Difficulty.BEGINNER,
            LocalizedText("Why do mature human erythrocytes display a pale central region on blood smears?", "Yetuk odam eritrotsitlari surtmada nima sababdan markazda ochroq koʻrinadi?"),
            listOf(LocalizedText("Presence of a large nucleus", "Yirik yadro borligi"), LocalizedText("Biconcave disc shape", "Ikki botiq disk shakli"), LocalizedText("Fat droplet storage", "Yogʻ tomchisi toʻplanishi"), LocalizedText("Thick cell wall", "Qalin hujayra devori")),
            1,
            LocalizedText("The thinner center of the biconcave disc transmits more light, creating characteristic central pallor.", "Ikki botiq diskning yupqa markazi koʻproq yorugʻlik oʻtkazgani uchun markaziy oqarish koʻrinadi.")
        ),
        QuizQuestion(
            "q_bl_2", HistologyCategory.BLOOD, Difficulty.BEGINNER,
            LocalizedText("From which bone marrow giant cell do circulating platelets derive?", "Trombotsitlar suyak koʻmigidagi qaysi yirik hujayradan hosil boʻladi?"),
            listOf(LocalizedText("Megakaryocyte", "Megakariotsit"), LocalizedText("Myoblast", "Mioblast"), LocalizedText("Plasma cell", "Plazmotsit"), LocalizedText("Eosinophil", "Eozinofil")),
            0,
            LocalizedText("Platelets bud off as membrane-bound cytoplasmic fragments from mature megakaryocytes.", "Trombotsitlar yetuk megakariotsit sitoplazmasidan ajralib chiquvchi boʻlaklardir.")
        ),
        QuizQuestion(
            "q_bl_3", HistologyCategory.BLOOD, Difficulty.INTERMEDIATE,
            LocalizedText("Which leukocyte typically exhibits a bilobed nucleus and bright red-orange specific granules?", "Ikki boʻlakli yadro va yorqin qizgʻish-toʻq sariq donachalarga ega leykotsit qaysi?"),
            listOf(LocalizedText("Neutrophil", "Neytrofil"), LocalizedText("Eosinophil", "Eozinofil"), LocalizedText("Lymphocyte", "Limfotsit"), LocalizedText("Monocyte", "Monotsit")),
            1,
            LocalizedText("Eosinophils stain brightly eosinophilic due to major basic protein granules targeting helminths.", "Eozinofillar gelmintlarga qarshi oqsil donachalari tufayli yorqin eozinofil boʻyaladi.")
        ),
        QuizQuestion(
            "q_bl_4", HistologyCategory.BLOOD, Difficulty.INTERMEDIATE,
            LocalizedText("Which agranulocyte is the largest leukocyte in blood smears and differentiates into macrophages?", "Qon surtmasidagi eng yirik leykotsit boʻlib, makrofagga aylanuvchi agranulotsit qaysi?"),
            listOf(LocalizedText("Small lymphocyte", "Kichik limfotsit"), LocalizedText("Monocyte", "Monotsit"), LocalizedText("Basophil", "Bazofil"), LocalizedText("Platelet", "Trombotsit")),
            1,
            LocalizedText("Monocytes have indented kidney-shaped nuclei and abundant pale gray-blue cytoplasm.", "Monotsitlar loviyasimon yadro va koʻp kulrang-havorang sitoplazmaga ega.")
        ),
        QuizQuestion(
            "q_bl_5", HistologyCategory.BLOOD, Difficulty.ADVANCED,
            LocalizedText("What constitutes the fluid extracellular matrix of blood?", "Qonning suyuq hujayralararo matritsasini nima tashkil qiladi?"),
            listOf(LocalizedText("Plasma", "Plazma"), LocalizedText("Lymph", "Limfa"), LocalizedText("Interstitial osteoid", "Osteoid"), LocalizedText("Mucin", "Mutsin")),
            0,
            LocalizedText("Plasma represents ~55% of blood volume and carries dissolved proteins including albumin and fibrinogen.", "Plazma qon hajmining ~55% ini tashkil etadi va albumin, fibrinogen kabi oqsillarni oʻz ichiga oladi.")
        )
    )
}
