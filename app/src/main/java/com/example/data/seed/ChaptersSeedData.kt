package com.example.data.seed

import com.example.data.local.ChapterEntity
import com.example.data.local.SchoolClassEntity
import com.example.data.local.SubjectEntity

object ChaptersSeedData {

    fun classes(): List<SchoolClassEntity> = listOf(
        SchoolClassEntity(id = 1, nameEn = "Class 6", nameHi = "कक्षा 6", orderIndex = 6),
        SchoolClassEntity(id = 2, nameEn = "Class 7", nameHi = "कक्षा 7", orderIndex = 7),
        SchoolClassEntity(id = 3, nameEn = "Class 8", nameHi = "कक्षा 8", orderIndex = 8),
        SchoolClassEntity(id = 4, nameEn = "Class 9", nameHi = "कक्षा 9", orderIndex = 9),
        SchoolClassEntity(id = 5, nameEn = "Class 10", nameHi = "कक्षा 10", orderIndex = 10),
        SchoolClassEntity(id = 6, nameEn = "Class 11", nameHi = "कक्षा 11", orderIndex = 11),
        SchoolClassEntity(id = 7, nameEn = "Class 12", nameHi = "कक्षा 12", orderIndex = 12)
    )

    fun subjects(): List<SubjectEntity> = listOf(
        SubjectEntity(1, "Indian History", "भारतीय इतिहास", "History", "history", 0xFF1D4ED8, "Complete timeline from prehistoric India to Independence | प्रागैतिहासिक काल से स्वतंत्रता तक संपूर्ण इतिहास"),
        SubjectEntity(2, "Ancient History", "प्राचीन इतिहास", "History", "temple", 0xFF0369A1, "Indus Valley, Vedic Age, Buddhism, Jainism, Maurya & Gupta Empires | सिंधु घाटी, वैदिक काल, मौर्य एवं गुप्त साम्राज्य"),
        SubjectEntity(3, "Medieval History", "मध्यकालीन इतिहास", "History", "castle", 0xFF1E40AF, "Delhi Sultanate, Mughal Empire, Bhakti & Sufi Movements | दिल्ली सल्तनत, मुगल साम्राज्य, भक्ति एवं सूफी आंदोलन"),
        SubjectEntity(4, "Modern History", "आधुनिक इतिहास", "History", "flag", 0xFF1D4ED8, "1857 Revolt, Indian National Congress, Gandhian Era & Freedom Struggle | 1857 की क्रांति, गांधी युग एवं स्वतंत्रता संग्राम"),
        SubjectEntity(5, "World History", "विश्व इतिहास", "History", "public", 0xFF0F766E, "Renaissance, Industrial Revolution, World Wars & Cold War | पुनर्जागरण, औद्योगिक क्रांति, विश्व युद्ध"),
        SubjectEntity(6, "Indian Geography", "भारत का भूगोल", "Geography", "terrain", 0xFF047857, "Physiography, Himalayan & Peninsular Rivers, Monsoon, Soils & Crops | भौतिक भूगोल, नदियाँ, मानसून, मिट्टी एवं कृषि"),
        SubjectEntity(7, "World Geography", "विश्व का भूगोल", "Geography", "globe", 0xFF0E7490, "Continents, Oceans, Atmosphere, Volcanoes & Earthquakes | महाद्वीप, महासागर, वायुमंडल, ज्वालामुखी"),
        SubjectEntity(8, "Indian Polity", "भारतीय राजव्यवस्था", "Polity & Economy", "balance", 0xFF4338CA, "Parliament, President, Judiciary, Federalism & Panchayati Raj | संसद, राष्ट्रपति, न्यायपालिका, पंचायती राज"),
        SubjectEntity(9, "Indian Constitution", "भारतीय संविधान", "Polity & Economy", "gavel", 0xFF3730A3, "Preamble, Fundamental Rights, DPSP, Amendments & Schedules | प्रस्तावना, मौलिक अधिकार, नीति निदेशक तत्व, अनुसूचियाँ"),
        SubjectEntity(10, "Indian Economy", "भारतीय अर्थव्यवस्था", "Polity & Economy", "trending", 0xFFB45309, "Five-Year Plans, RBI Monetary Policy, GST, Budget & Poverty | पंचवर्षीय योजनाएँ, आरबीआई नीति, जीएसटी, बजट"),
        SubjectEntity(11, "General Science", "सामान्य विज्ञान", "Science & Tech", "science", 0xFF0284C7, "Everyday science principles, SI units, scientific instruments & inventions | दैनिक विज्ञान, SI मात्रक, वैज्ञानिक उपकरण"),
        SubjectEntity(12, "Physics", "भौतिक विज्ञान", "Science & Tech", "bolt", 0xFF2563EB, "Laws of Motion, Light, Optics, Electricity, Magnetism & Nuclear Physics | गति के नियम, प्रकाश, विद्युत, चुंबकत्व"),
        SubjectEntity(13, "Chemistry", "रसायन विज्ञान", "Science & Tech", "biotech", 0xFF7C3AED, "Atomic Structure, Periodic Table, Acids-Bases, Metals & Alloys | परमाणु संरचना, आवर्त सारणी, अम्ल-क्षार, धातु"),
        SubjectEntity(14, "Biology", "जीव विज्ञान", "Science & Tech", "eco", 0xFF059669, "Cell Biology, Human Systems, Vitamins, Diseases & Genetics | कोशिका, मानव तंत्र, विटामिन, रोग एवं आनुवंशिकी"),
        SubjectEntity(15, "Environment and Ecology", "पर्यावरण एवं पारिस्थितिकी", "Science & Tech", "park", 0xFF15803D, "Biodiversity, National Parks, Climate Agreements & Pollution Control | जैव विविधता, राष्ट्रीय उद्यान, जलवायु समझौते"),
        SubjectEntity(16, "Computer Knowledge", "कंप्यूटर ज्ञान", "General Knowledge", "computer", 0xFF334155, "Hardware, Software, Networking, DBMS, Cyber Security & Shortcuts | हार्डवेयर, नेटवर्किंग, डेटाबेस, साइबर सुरक्षा"),
        SubjectEntity(17, "Static General Knowledge", "स्टैटिक जीके", "General Knowledge", "menu_book", 0xFFD97706, "First in India/World, Capitals, Currencies, Books, Days & Superlatives | भारत/विश्व में प्रथम, राजधानियाँ, पुस्तकें, दिवस"),
        SubjectEntity(18, "Art and Culture", "कला एवं संस्कृति", "General Knowledge", "palette", 0xFFBE123C, "Classical Dances, Music Gharanas, Temple Architecture, UNESCO Sites | शास्त्रीय नृत्य, संगीत, मंदिर स्थापत्य, यूनेस्को स्थल"),
        SubjectEntity(19, "Sports", "खेलकूद", "General Knowledge", "sports", 0xFF0D9488, "Olympics, Asian Games, Cricket, Hockey, Trophies & Sports Terminology | ओलंपिक, एशियाई खेल, क्रिकेट, ट्रॉफियाँ एवं शब्दावली"),
        SubjectEntity(20, "National & International Organizations", "प्रमुख राष्ट्रीय एवं अंतर्राष्ट्रीय संगठन", "General Knowledge", "groups", 0xFF1E3A8A, "UN, WHO, UNESCO, IMF, World Bank, BRICS, ASEAN, ISRO, DRDO & RBI | संयुक्त राष्ट्र, विश्व बैंक, ब्रिक्स, इसरो, डीआरडीओ")
    )

    fun chapters(): List<ChapterEntity> = listOf(
        // Class 6 - Ancient History
        ChapterEntity(
            id = 1, classId = 1, subjectId = 2,
            titleEn = "Indus Valley Civilization",
            titleHi = "सिंधु घाटी सभ्यता",
            introduction = "English: The Indus Valley Civilization (IVC), also known as the Harappan Civilization, flourished between 2500 BCE and 1750 BCE as one of the world's earliest urban civilizations.\nहिंदी: सिंधु घाटी सभ्यता (हड़प्पा सभ्यता) 2500 ईसा पूर्व से 1750 ईसा पूर्व के बीच विकसित विश्व की प्राचीनतम नगरीय सभ्यताओं में से एक थी।",
            topicNotes = "• Urban Planning: Grid-pattern streets intersecting at 90°, baked brick houses, and underground covered drainage.\n• प्रमुख विशेषता: समकोण (90°) पर काटती सड़कें, पक्की ईंटों के मकान और ढकी हुई जल निकासी प्रणाली।\n• Great Bath & Granary: Found at Mohenjodaro; used for ritual bathing and grain storage.\n• विशाल स्नानागार व अन्नागार: मोहनजोदड़ो से प्राप्त हुए।\n• Lothal (Gujarat): World's earliest known tidal dockyard.\n• लोथल (गुजरात): प्राचीनतम गोदीबाड़ा (बंदरगाह) स्थित था।",
            importantFacts = "1. First site discovered: Harappa (1921) by Daya Ram Sahni.\n2. Mohenjodaro ('Mound of the Dead') discovered in 1922 by R.D. Banerjee.\n3. Bronze dancing girl statue was found at Mohenjodaro.\n4. People did NOT know iron; it was a Bronze Age civilization.\n5. Script was pictographic (boustrophedon) and remains undeciphered.",
            datesAndEvents = "• 2500 BCE – 1750 BCE: Mature Harappan Period (Radiocarbon C-14)\n• 1921: Discovery of Harappa by Daya Ram Sahni\n• 1922: Discovery of Mohenjodaro by Rakhaldas Banerjee\n• 1954: Discovery of Lothal by S.R. Rao",
            definitions = "• Citadel (दुर्ग): Raised western fortified part of a Harappan city.\n• Terracotta (टेराकोटा): Baked clay figurines and seals.\n• Steatite (सेलखड़ी): Soft stone used to carve Harappan seals.",
            tablesAndComparisons = "Site | River | Discoverer | Key Finding\nHarappa (हड़प्पा) | Ravi | Daya Ram Sahni (1921) | 6 Granaries, Stone symbols\nMohenjodaro (मोहनजोदड़ो) | Indus | R.D. Banerjee (1922) | Great Bath, Bronze Dancing Girl, Pashupati Seal\nLothal (लोथल) | Bhogava | S.R. Rao (1954) | Dockyard, Rice Husk, Bead Factory\nKalibangan (कालीबंगन) | Ghaggar | A. Ghosh | Ploughed Field, Fire Altars",
            examples = "Example: Just like modern Chandigarh uses a planned sector grid, Mohenjodaro used north-south and east-west avenues with standardized 4:2:1 brick ratios.",
            examPoints = "★ Most asked in SSC & Railway: Which metal was unknown to Harappans? -> Iron (लोहा).\n★ Which animal is NOT depicted on Pashupati seal? -> Lion/Cow (Tiger, Elephant, Rhino, Buffalo, Deer are depicted).\n★ Dholavira (Gujarat) is the 40th UNESCO World Heritage Site of India (unique 3-tier city & water reservoirs).",
            summary = "Summary: Harappan civilization excelled in urban planning, trade with Mesopotamia (Meluha), standardized weights (multiples of 16), and peaceful commerce.\nसारांश: हड़प्पा सभ्यता नगरीय नियोजन, मेसोपोटामिया के साथ व्यापार और मानकीकृत बाट प्रणाली के लिए प्रसिद्ध थी।",
            isImportantQuestionSet = true,
            pyqExamTag = "SSC CGL / UPSC Prelims"
        ),
        // Class 6 - Indian Geography
        ChapterEntity(
            id = 2, classId = 1, subjectId = 6,
            titleEn = "Solar System & Our Earth",
            titleHi = "सौरमंडल और हमारी पृथ्वी",
            introduction = "English: Our Solar System consists of the Sun, 8 planets, dwarf planets, moons, asteroids, and comets orbiting the Sun.\nहिंदी: हमारा सौरमंडल सूर्य, 8 ग्रहों, बौने ग्रहों, उपग्रहों, क्षुद्रग्रहों और धूमकेतुओं से मिलकर बना है।",
            topicNotes = "• Inner (Terrestrial) Planets: Mercury, Venus, Earth, Mars (rocky).\n• आंतरिक ग्रह: बुध, शुक्र, पृथ्वी, मंगल।\n• Outer (Jovian) Planets: Jupiter, Saturn, Uranus, Neptune (gaseous/ice giants).\n• बाह्य ग्रह: बृहस्पति, शनि, अरुण, वरुण।\n• Earth's Shape: Geoid (पृथ्वी का आकार भू-आभ है); 71% water ('Blue Planet').",
            importantFacts = "1. Nearest planet to Sun: Mercury (88 days revolution).\n2. Hottest & Brightest planet: Venus ('Morning & Evening Star', rotates East to West).\n3. Largest planet: Jupiter (also fastest rotation ~9.9 hrs).\n4. Asteroid belt lies between Mars and Jupiter.\n5. Light from Sun takes ~8 minutes 20 seconds to reach Earth.",
            datesAndEvents = "• 21 March & 23 September: Equinox (विषुव - Equal day and night)\n• 21 June: Summer Solstice (कर्क संक्रांति - Longest day in Northern Hemisphere)\n• 22 December: Winter Solstice (मकर संक्रांति)\n• 3 January: Perihelion (उपसौर) | 4 July: Aphelion (अपसौर)",
            definitions = "• Light Year (प्रकाश वर्ष): Distance travelled by light in one year (Unit of distance, NOT time).\n• Latitude (अक्षांश): Parallel circles from Equator to Poles (0° to 90°).\n• Longitude (देशांतर): Semi-circles running North-South; IST is 82°30'E (+5:30 GMT).",
            tablesAndComparisons = "Planet | Hindi Name | Key Exam Feature\nMercury | बुध | Smallest, no moon, fastest orbit\nVenus | शुक्र | Hottest (CO2), Earth's Twin, clockwise spin\nMars | मंगल | Red Planet (Iron Oxide), Phobos & Deimos moons\nSaturn | शनि | Prominent rings, lowest density (< water)",
            examples = "Example: When it is 12:00 Noon at Greenwich (0°), India at 82.5°E is 5 hours 30 minutes ahead, i.e., 5:30 PM IST.",
            examPoints = "★ Which two planets rotate clockwise (East to West)? -> Venus & Uranus.\n★ IST (82.5°E) passes through 5 states: UP, MP, Chhattisgarh, Odisha, Andhra Pradesh.\n★ Proxima Centauri is the nearest star to Earth after the Sun.",
            summary = "Summary: Understanding planetary order, Earth's rotation (day/night), and revolution (seasons) forms the foundation of physical geography.",
            pyqExamTag = "RRB NTPC / SSC CHSL"
        ),
        // Class 7 - Medieval History
        ChapterEntity(
            id = 3, classId = 2, subjectId = 3,
            titleEn = "Delhi Sultanate (1206–1526)",
            titleHi = "दिल्ली सल्तनत (1206–1526)",
            introduction = "English: Five successive dynasties ruled from Delhi between 1206 and 1526 CE: Slave, Khalji, Tughlaq, Sayyid, and Lodi.\nहिंदी: 1206 से 1526 ई. के बीच दिल्ली पर पाँच राजवंशों ने शासन किया: गुलाम, खिलजी, तुगलक, सैय्यद और लोदी वंश।",
            topicNotes = "• Slave Dynasty (1206–1290): Qutb-ud-din Aibak ('Lakh Baksh'), Iltutmish (real founder, Iqta system, Chahalgani), Razia Sultan (first woman ruler), Balban (Blood & Iron policy).\n• Khalji Dynasty (1290–1320): Alauddin Khalji introduced Market Control (Diwan-i-Riyasat), Dagh (horse branding), and Chehra.\n• Tughlaq Dynasty (1320–1414): Muhammad bin Tughlaq shifted capital to Daulatabad & issued token currency; Firoz Shah Tughlaq built canals & Diwan-i-Khairat.",
            importantFacts = "1. Qutub Minar was started by Aibak and completed by Iltutmish.\n2. Ibn Battuta (Morocco) visited India during Muhammad bin Tughlaq's reign (Book: Rihla).\n3. Sikandar Lodi founded Agra city in 1504.\n4. First Battle of Panipat (1526): Babur defeated Ibrahim Lodi.",
            datesAndEvents = "• 1206: Establishment of Delhi Sultanate by Qutb-ud-din Aibak\n• 1236–1240: Reign of Razia Sultan\n• 1398: Timur's invasion of India\n• 1526: First Battle of Panipat (End of Sultanate)",
            definitions = "• Iqta System (इक्ता प्रणाली): Land revenue assignment given to military officers instead of cash salary.\n• Jizya (जजिया): Tax levied on non-Muslims.\n• Diwan-i-Arz (दीवान-ए-अर्ज़): Military department started by Balban.",
            tablesAndComparisons = "Dynasty | Period | Founder | Last Ruler\nSlave (गुलाम) | 1206–1290 | Qutb-ud-din Aibak | Kaiqubad\nKhalji (खिलजी) | 1290–1320 | Jalaluddin Khalji | Khusrau Khan\nTughlaq (तुगलक) | 1320–1414 | Ghiyasuddin Tughlaq | Nasiruddin Mahmud\nSayyid (सैय्यद) | 1414–1451 | Khizr Khan | Alauddin Alam Shah\nLodi (लोदी) | 1451–1526 | Bahlol Lodi | Ibrahim Lodi",
            examples = "Example: Alauddin Khalji fixed uniform prices for wheat, horses, and cloth in Delhi markets to maintain a large standing army at low pay.",
            examPoints = "★ Shortest ruling dynasty of Delhi Sultanate: Khalji (30 years); Longest: Tughlaq (94 years).\n★ Silver Tanka and Copper Jital coins were introduced by Iltutmish.",
            summary = "Summary: The Delhi Sultanate blended Persian administrative institutions with Indian society and paved the way for Indo-Islamic architecture.",
            isImportantQuestionSet = true,
            pyqExamTag = "SSC CGL / State PCS"
        ),
        // Class 8 - Modern History
        ChapterEntity(
            id = 4, classId = 3, subjectId = 4,
            titleEn = "The Revolt of 1857 & Freedom Struggle",
            titleHi = "1857 की क्रांति एवं स्वतंत्रता संग्राम",
            introduction = "English: The Revolt of 1857 was the First War of Indian Independence against British East India Company rule.\nहिंदी: 1857 का विद्रोह ब्रिटिश ईस्ट इंडिया कंपनी के शासन के विरुद्ध भारत का प्रथम स्वतंत्रता संग्राम था।",
            topicNotes = "• Causes: Doctrine of Lapse (Lord Dalhousie), Subsidiary Alliance, heavy land revenue, and greased cartridges of Enfield rifles.\n• Outbreak: Mangal Pandey (Barrackpore, 29 March 1857), Meerut mutiny (10 May 1857).\n• Leaders: Bahadur Shah Zafar (Delhi), Rani Lakshmibai (Jhansi), Nana Saheb & Tatya Tope (Kanpur), Kunwar Singh (Bihar), Begum Hazrat Mahal (Lucknow).",
            importantFacts = "1. Government of India Act 1858 ended East India Company rule and transferred power to British Crown.\n2. Lord Canning became the first Viceroy of India.\n3. V.D. Savarkar called it 'The First War of Indian Independence'.\n4. Indian National Congress was founded in 1885 by A.O. Hume (First President: W.C. Bonnerjee).",
            datesAndEvents = "• 10 May 1857: Revolt begins at Meerut\n• 1885: Formation of Indian National Congress (Bombay)\n• 1905: Partition of Bengal (Lord Curzon) & Swadeshi Movement\n• 1919: Jallianwala Bagh Massacre (13 April)\n• 1930: Dandi March (12 March – 6 April)\n• 1942: Quit India Movement (8 August, 'Do or Die')",
            definitions = "• Doctrine of Lapse (व्यपगत का सिद्धांत): Annexation of princely states without a natural male heir.\n• Satyagraha (सत्याग्रह): Holding onto truth through non-violent resistance.",
            tablesAndComparisons = "Centre | Indian Leader | British Suppressor\nDelhi | Bahadur Shah Zafar / Bakht Khan | John Nicholson\nKanpur | Nana Saheb / Tatya Tope | Colin Campbell\nLucknow | Begum Hazrat Mahal | Colin Campbell\nJhansi | Rani Lakshmibai | Hugh Rose\nJagdishpur (Bihar) | Kunwar Singh | William Taylor",
            examples = "Example: Satara (1848) was the first state annexed under Dalhousie's Doctrine of Lapse, followed by Sambalpur, Jhansi (1853), and Nagpur.",
            examPoints = "★ Who said 'Here lay the woman who was the only man among the rebels'? -> Hugh Rose about Rani Lakshmibai.\n★ Who was Governor-General during 1857 Revolt? -> Lord Canning.",
            summary = "Summary: Though suppressed by 1858, the 1857 uprising ignited national consciousness that culminated in independence in 1947.",
            isImportantQuestionSet = true,
            pyqExamTag = "UPSC / SSC / Police"
        ),
        // Class 8 - Indian Constitution
        ChapterEntity(
            id = 5, classId = 3, subjectId = 9,
            titleEn = "Preamble, Fundamental Rights & DPSP",
            titleHi = "प्रस्तावना, मौलिक अधिकार और नीति निदेशक तत्व",
            introduction = "English: The Constitution of India (adopted 26 Nov 1949, enforced 26 Jan 1950) is the supreme law of India and the longest written constitution in the world.\nहिंदी: भारत का संविधान (26 नवंबर 1949 को अंगीकृत, 26 जनवरी 1950 को लागू) विश्व का सबसे बड़ा लिखित संविधान है।",
            topicNotes = "• Preamble: Declares India a Sovereign, Socialist, Secular, Democratic Republic. 'Socialist', 'Secular', and 'Integrity' were added by the 42nd Amendment (1976).\n• Fundamental Rights (Part III, Art. 12–35): Borrowed from USA. Six rights: Equality (14–18), Freedom (19–22), Against Exploitation (23–24), Freedom of Religion (25–28), Cultural & Educational (29–30), Constitutional Remedies (Art. 32).\n• DPSP (Part IV, Art. 36–51): Borrowed from Ireland; non-justiciable guidelines for a Welfare State.\n• Fundamental Duties (Part IVA, Art. 51A): Borrowed from USSR; added by 42nd Amendment (1976) on Swaran Singh Committee recommendation (currently 11 duties).",
            importantFacts = "1. Dr. B.R. Ambedkar called Article 32 'Heart and Soul of the Constitution'.\n2. Right to Property was moved from Fundamental Right (Art. 31) to Legal Right (Art. 300A) by 44th Amendment (1978).\n3. Right to Education (Art. 21A) added by 86th Amendment (2002).\n4. Art. 17 abolishes Untouchability; Art. 18 abolishes Titles.\n5. Art. 20 and Art. 21 cannot be suspended even during National Emergency.",
            datesAndEvents = "• 9 Dec 1946: First meeting of Constituent Assembly (Dr. Sachchidananda Sinha)\n• 11 Dec 1946: Dr. Rajendra Prasad elected permanent President\n• 26 Nov 1949: Constitution Adopted (Constitution Day)\n• 26 Jan 1950: Constitution Enforced (Republic Day)\n• 1973: Kesavananda Bharati Case (Basic Structure Doctrine)",
            definitions = "• Habeas Corpus (बंदी प्रत्यक्षीकरण): 'To have the body of' – writ against illegal detention.\n• Mandamus (परमादेश): 'We command' – issued to a public official to perform duty.\n• Secular (पंथनिरपेक्ष): State has no official religion and treats all religions equally.",
            tablesAndComparisons = "Feature | Fundamental Rights | DPSP\nPart | Part III (Art. 12–35) | Part IV (Art. 36–51)\nSource | USA | Ireland\nNature | Justiciable (Enforceable by Courts) | Non-Justiciable\nAim | Political Democracy | Social & Economic Democracy",
            examples = "Example: Under Article 32, a citizen whose Fundamental Right is violated can directly approach the Supreme Court for one of the 5 writs.",
            examPoints = "★ Uniform Civil Code is under Article 44; Village Panchayats under Article 40.\n★ High Court issues writs under Article 226 (broader than SC Art. 32).",
            summary = "Summary: The Preamble reflects constitutional ideals, while Fundamental Rights protect individual liberty and DPSPs guide welfare governance.",
            isImportantQuestionSet = true,
            pyqExamTag = "UPSC / SSC CGL / Railway"
        ),
        // Class 9 - Indian Geography
        ChapterEntity(
            id = 6, classId = 4, subjectId = 6,
            titleEn = "Drainage System & Indian Rivers",
            titleHi = "भारत का अपवाह तंत्र एवं प्रमुख नदियाँ",
            introduction = "English: Indian rivers are broadly divided into Perennial Himalayan Rivers (Indus, Ganga, Brahmaputra) and Seasonal Peninsular Rivers.\nहिंदी: भारतीय नदियों को मुख्यतः दो वर्गों में बाँटा गया है: हिमालयी नदियाँ (सदाबहार) और प्रायद्वीपीय नदियाँ (मौसमी)।",
            topicNotes = "• Indus System: Indus, Jhelum, Chenab, Ravi, Beas, Sutlej (Indus Waters Treaty 1960).\n• Ganga System: Originates as Bhagirathi at Gangotri, meets Alaknanda at Devprayag. Length 2525 km. Major tributaries: Yamuna, Ghaghara, Gandak, Kosi, Son.\n• Brahmaputra: Originates near Mansarovar (Chemayungdung glacier); called Tsangpo in Tibet, Dihang in Arunachal, Jamuna in Bangladesh.\n• Peninsular Rivers: East-flowing (Mahanadi, Godavari, Krishna, Kaveri - form Deltas) & West-flowing (Narmada, Tapi - flow in Rift Valleys and form Estuaries).",
            importantFacts = "1. Longest river of India: Ganga (2525 km).\n2. Longest river of Peninsular India: Godavari ('Dakshin Ganga' / Vridha Ganga).\n3. Majuli (Assam) on Brahmaputra is the world's largest river island.\n4. Narmada & Tapi flow westward into the Arabian Sea without forming a delta.\n5. Kosi is known as 'Sorrow of Bihar'; Damodar as 'Sorrow of Bengal'.",
            datesAndEvents = "• 19 Sep 1960: Indus Waters Treaty signed in Karachi (World Bank mediated)\n• 4 Nov 2008: Ganga declared National River of India",
            definitions = "• Delta (डेल्टा): Triangular alluvial deposit at a river mouth.\n• Estuary (ज्वारनदमुख): Deep funnel-shaped river mouth where fresh and tidal sea water mix.\n• Doab (दोआब): Fertile land between two converging rivers.",
            tablesAndComparisons = "River | Origin | Length | Key Tributaries\nGanga | Gangotri (Uttarakhand) | 2525 km | Yamuna, Son, Gandak, Kosi\nGodavari | Trimbakeshwar (Nashik) | 1465 km | Indravati, Pranhita, Manjira\nNarmada | Amarkantak (MP) | 1312 km | Tawa, Hiran\nKrishna | Mahabaleshwar (MH) | 1400 km | Tungabhadra, Bhima",
            examples = "Example: At Devprayag, Alaknanda meets Bhagirathi to form Ganga; at Rudraprayag, Alaknanda meets Mandakini.",
            examPoints = "★ Which river crosses the Tropic of Cancer twice? -> Mahi River (माही नदी).\n★ Hirakud Dam (world's longest earthen dam) is on Mahanadi in Odisha.",
            summary = "Summary: Himalayan rivers are snow-fed and perennial forming fertile plains, whereas Peninsular rivers flow through older valleys and feed southern agriculture.",
            pyqExamTag = "SSC / RRB / State PCS"
        ),
        // Class 9 - Physics
        ChapterEntity(
            id = 7, classId = 4, subjectId = 12,
            titleEn = "Motion, Force, Work & Energy",
            titleHi = "गति, बल, कार्य एवं ऊर्जा",
            introduction = "English: Classical mechanics explains how objects move under forces, governed by Newton's three laws of motion and conservation of energy.\nहिंदी: यांत्रिकी में न्यूटन के गति के नियम, बल, कार्य और ऊर्जा संरक्षण के सिद्धांतों का अध्ययन किया जाता है।",
            topicNotes = "• Newton's 1st Law (Law of Inertia / जड़त्व का नियम): Defines Force.\n• Newton's 2nd Law: F = m × a (Rate of change of momentum).\n• Newton's 3rd Law: Every action has an equal and opposite reaction (Rocket propulsion, swimming).\n• Work (W = F·d·cosθ): SI unit Joule; Work is zero when displacement is perpendicular (θ = 90°).\n• Power (P = W/t): SI unit Watt (1 Horsepower = 746 Watts).",
            importantFacts = "1. SI unit of Force: Newton (N); CGS unit: Dyne (1 N = 10⁵ dyne).\n2. Escape velocity on Earth: 11.2 km/s.\n3. Value of 'g' on Moon is 1/6th of Earth.\n4. Kinetic Energy = ½mv²; Potential Energy = mgh.\n5. Scalar quantities have magnitude only (Speed, Mass, Energy); Vector has both magnitude and direction (Velocity, Force, Momentum).",
            datesAndEvents = "• 1687: Isaac Newton published 'Principia Mathematica' stating Laws of Motion & Universal Gravitation.",
            definitions = "• Momentum (संवेग): Product of mass and velocity (p = mv), SI unit kg·m/s.\n• Impulse (आवेग): Large force acting for a short time (J = F × Δt).",
            tablesAndComparisons = "Physical Quantity | SI Unit | Type\nForce (बल) | Newton (N) | Vector\nWork / Energy (कार्य/ऊर्जा) | Joule (J) | Scalar\nPower (शक्ति) | Watt (W) | Scalar\nPressure (दाब) | Pascal (Pa) | Scalar",
            examples = "Example: A fielder pulls his hands backward while catching a fast cricket ball to increase time Δt and reduce impact force (Newton's 2nd Law).",
            examPoints = "★ 1 kWh (commercial unit of electrical energy) = 3.6 × 10⁶ Joules.\n★ Value of 'g' is maximum at Poles and minimum at Equator.",
            summary = "Summary: Newton's laws and conservation principles are the highest-weightage Physics topics in SSC, Railway, and Defence exams.",
            pyqExamTag = "RRB Group D / NDA / SSC"
        ),
        // Class 10 - Biology
        ChapterEntity(
            id = 8, classId = 5, subjectId = 14,
            titleEn = "Human Physiology, Vitamins & Diseases",
            titleHi = "मानव शरीर क्रिया विज्ञान, विटामिन एवं रोग",
            introduction = "English: Human biology covers cell structure, blood circulation, nervous system, nutrition, vitamins, and infectious/deficiency diseases.\nहिंदी: जीव विज्ञान में कोशिका, रक्त परिसंचरण, तंत्रिका तंत्र, पोषण, विटामिन और प्रमुख रोगों का अध्ययन किया जाता है।",
            topicNotes = "• Cell: Discovered by Robert Hooke (1665); Mitochondria is 'Powerhouse of the Cell'; Lysosome is 'Suicidal Bag'; Ribosome is protein factory.\n• Blood: pH 7.4 (slightly alkaline); RBC lifespan 120 days (graveyard: Spleen); Universal Donor: O-; Universal Recipient: AB+.\n• Brain: Cerebrum (thinking/memory), Cerebellum (balance), Medulla Oblongata (involuntary actions like breathing/heartbeat).\n• Pituitary Gland: Master gland located at the base of the brain.",
            importantFacts = "1. Largest gland in human body: Liver (यकृत).\n2. Longest bone: Femur (thigh); Smallest bone: Stapes (ear).\n3. Insulin is secreted by Beta cells of Pancreas (Islets of Langerhans).\n4. Photosynthesis occurs in Chloroplast (requires Mg in chlorophyll).\n5. Xylem transports water; Phloem transports food in plants.",
            datesAndEvents = "• 1628: William Harvey discovered blood circulation\n• 1665: Robert Hooke discovered dead cells; 1674: Leeuwenhoek saw living cells\n• 1928: Alexander Fleming discovered Penicillin (first antibiotic)",
            definitions = "• Antigen & Antibody: Antigens trigger immune response; Antibodies neutralize pathogens.\n• Enzyme: Biological catalyst (mostly proteins) speeding up digestion.",
            tablesAndComparisons = "Vitamin | Chemical Name | Deficiency Disease\nVitamin A | Retinol | Night Blindness (रतौंधी)\nVitamin B1 | Thiamine | Beriberi (बेरी-बेरी)\nVitamin C | Ascorbic Acid | Scurvy (स्कर्वी)\nVitamin D | Calciferol | Rickets (सूखा रोग)\nVitamin K | Phylloquinone | Failure of Blood Clotting",
            examples = "Example: Fat-soluble vitamins are A, D, E, K (stored in liver), whereas Water-soluble vitamins are B-complex and C (excreted in urine).",
            examPoints = "★ Malaria is caused by Protozoa (Plasmodium), spread by female Anopheles mosquito.\n★ ELISA test is used to detect HIV/AIDS; Widal test for Typhoid.",
            summary = "Summary: Cell organelles, blood groups, glands, and vitamin deficiency tables yield 4–6 direct questions in every GS paper.",
            isImportantQuestionSet = true,
            pyqExamTag = "SSC CGL / RRB NTPC / CDS"
        ),
        // Class 10 - Chemistry
        ChapterEntity(
            id = 9, classId = 5, subjectId = 13,
            titleEn = "Acids, Bases, Metals & Periodic Table",
            titleHi = "अम्ल, क्षार, धातु एवं आवर्त सारणी",
            introduction = "English: Chemistry explains atomic structure, the Modern Periodic Table, pH scale, common chemical compounds, and alloys.\nहिंदी: रसायन विज्ञान में परमाणु संरचना, आधुनिक आवर्त सारणी, pH पैमाना, प्रमुख यौगिक और मिश्रधातुओं का अध्ययन होता है।",
            topicNotes = "• pH Scale (Sorensen): 0–14. pH < 7 Acidic, pH = 7 Neutral, pH > 7 Basic.\n• Modern Periodic Table (Henry Moseley): Based on Atomic Number; 18 Groups, 7 Periods.\n• Common Acids: Acetic (Vinegar), Citric (Lemon), Tartaric (Tamarind), Lactic (Curd), Formic (Ant sting), Oxalic (Tomato).\n• Metals & Non-metals: Mercury is liquid metal; Bromine is liquid non-metal; Sodium/Potassium kept in kerosene.",
            importantFacts = "1. Aqua Regia (अम्लराज): 3 parts HCl + 1 part HNO₃ (dissolves gold & platinum).\n2. Plaster of Paris: CaSO₄·½H₂O; Gypsum: CaSO₄·2H₂O.\n3. Baking Soda: NaHCO₃; Washing Soda: Na₂CO₃·10H₂O.\n4. Bleaching Powder: CaOCl₂.\n5. Diamond is hardest natural substance; Graphite conducts electricity.",
            datesAndEvents = "• 1869: Mendeleev proposed Periodic Table (Atomic Mass)\n• 1913: Henry Moseley gave Modern Periodic Table (Atomic Number)",
            definitions = "• Isotopes (समस्थानिक): Same atomic number, different mass number (e.g., ¹H, ²H, ³H).\n• Isobars (समभारिक): Same mass number, different atomic number.",
            tablesAndComparisons = "Alloy (मिश्रधातु) | Composition | Use\nBrass (पीतल) | Cu + Zn | Utensils, hardware\nBronze (कांसा) | Cu + Sn (Tin) | Statues, medals\nSolder (टाँका) | Pb + Sn | Electrical soldering\nStainless Steel | Fe + Cr + Ni + C | Rust-free utensils",
            examples = "Example: Antacid like Milk of Magnesia [Mg(OH)₂] neutralizes excess HCl acid in the stomach.",
            examPoints = "★ Laughing gas: Nitrous Oxide (N₂O); Marsh gas: Methane (CH₄).\n★ Galvanization is coating iron with Zinc (Zn) to prevent rusting.",
            summary = "Summary: Memorizing common chemical formulas, natural acid sources, pH values, and alloy compositions guarantees quick Chemistry marks.",
            pyqExamTag = "SSC / Railway"
        ),
        // Class 11 - Indian Polity
        ChapterEntity(
            id = 10, classId = 6, subjectId = 8,
            titleEn = "Parliament, President & Judiciary",
            titleHi = "संसद, राष्ट्रपति एवं न्यायपालिका",
            introduction = "English: India follows a Parliamentary System of Government where the Union Legislature (Parliament) consists of the President, Lok Sabha, and Rajya Sabha.\nहिंदी: भारत में संसदीय शासन प्रणाली है। भारतीय संसद राष्ट्रपति, लोकसभा और राज्यसभा से मिलकर बनती है (अनुच्छेद 79)।",
            topicNotes = "• President (Art. 52–62): Head of State, Supreme Commander of Armed Forces, elected indirectly by Electoral College (elected MPs + elected MLAs). Min age 35 yrs.\n• Rajya Sabha (Art. 80): Upper House, permanent body (1/3rd retire every 2 yrs), max 250 seats, 12 nominated, min age 30 yrs, Chairman = Vice President.\n• Lok Sabha (Art. 81): Lower House, term 5 yrs, min age 25 yrs, Money Bill (Art. 110) can only be introduced here.\n• Supreme Court (Art. 124): Guardian of Constitution; Judges retire at 65 yrs (High Court at 62 yrs).",
            importantFacts = "1. Joint Sitting of Parliament (Art. 108) is summoned by President and presided over by Lok Sabha Speaker.\n2. President's Ordinance power is under Article 123 (Governor: Art. 213).\n3. Emergency Provisions: National (Art. 352), President's Rule (Art. 356), Financial (Art. 360 - never imposed).\n4. Panchayati Raj was constitutionalized by 73rd Amendment (1992, 11th Schedule); Municipalities by 74th Amendment (12th Schedule).",
            datesAndEvents = "• 2 Oct 1959: First Panchayati Raj inaugurated at Nagaur (Rajasthan)\n• 24 April 1993: 73rd Amendment came into force (Panchayati Raj Day)",
            definitions = "• Quorum (गणपूर्ति): Minimum 1/10th members required to conduct Parliamentary proceedings.\n• Zero Hour (शून्य काल): Indian parliamentary innovation starting immediately after Question Hour.",
            tablesAndComparisons = "Office | Minimum Age | Term | Oath Given By\nPresident | 35 years | 5 years | Chief Justice of India\nVice President | 35 years | 5 years | President\nLok Sabha MP | 25 years | 5 years | Pro-tem Speaker / President\nRajya Sabha MP | 30 years | 6 years | Chairman / President",
            examples = "Example: If Lok Sabha and Rajya Sabha disagree on an ordinary bill for over 6 months, the President may call a Joint Sitting under Art. 108.",
            examPoints = "★ Speaker certifies whether a bill is a Money Bill (Art. 110).\n★ Attorney General of India (Art. 76) is the highest law officer; CAG is under Art. 148.",
            summary = "Summary: Checks and balances between Executive, Legislature, and Independent Judiciary sustain Indian democracy.",
            pyqExamTag = "UPSC / State PCS / SSC"
        ),
        // Class 11 - Indian Economy
        ChapterEntity(
            id = 11, classId = 6, subjectId = 10,
            titleEn = "Indian Economy, RBI, GST & NITI Aayog",
            titleHi = "भारतीय अर्थव्यवस्था, आरबीआई, जीएसटी और नीति आयोग",
            introduction = "English: India is a mixed developing economy transitioning from Five-Year Plans to NITI Aayog, guided by RBI's monetary policy and unified GST taxation.\nहिंदी: भारत एक मिश्रित अर्थव्यवस्था है जो पंचवर्षीय योजनाओं से नीति आयोग, आरबीआई की मौद्रिक नीति और जीएसटी प्रणाली से संचालित है।",
            topicNotes = "• Sectors of Economy: Primary (Agriculture/Mining), Secondary (Manufacturing), Tertiary (Services - largest share in India's GDP).\n• RBI: Central bank established 1 April 1935 (Hilton Young Commission), nationalized 1 Jan 1949. Monetary Policy Tools: Repo Rate, Reverse Repo, CRR, SLR.\n• NITI Aayog: Replaced Planning Commission on 1 Jan 2015; Chairperson = Prime Minister ('Think Tank').\n• GST (101st Constitutional Amendment): Implemented 1 July 2017 ('One Nation, One Tax').",
            importantFacts = "1. Father of Green Revolution in India: M.S. Swaminathan; White Revolution (Milk): Dr. Verghese Kurien.\n2. Mahalanobis Model was the basis of the 2nd Five-Year Plan (Heavy Industry).\n3. SEBI regulates capital markets (established 1988, statutory 1992).\n4. Fiscal Policy is managed by Ministry of Finance; Monetary Policy by RBI MPC (6 members).",
            datesAndEvents = "• 1935 (1 April): Establishment of RBI\n• 1951–1956: First Five-Year Plan (Harrod-Domar Model)\n• 1969 (19 July): Nationalization of 14 major banks\n• 1991: LPG Reforms (Liberalization, Privatization, Globalization)\n• 2015 (1 Jan): NITI Aayog formed\n• 2017 (1 July): GST launched",
            definitions = "• Repo Rate: Rate at which RBI lends short-term funds to commercial banks.\n• Inflation (मुद्रास्फीति): Sustained rise in general price level reducing purchasing power.\n• GDP: Total market value of all final goods & services produced within domestic territory in a year.",
            tablesAndComparisons = "Tool | Meaning | Effect on Inflation\nRepo Rate Increase | Borrowing becomes costlier | Reduces money supply & controls inflation\nCRR (Cash Reserve Ratio) | % of deposits kept as cash with RBI | Higher CRR lowers bank lending\nSLR | % kept in liquid assets by bank itself | Controls credit expansion",
            examples = "Example: When inflation rises above RBI's 2–6% tolerance band, the Monetary Policy Committee raises the Repo Rate.",
            examPoints = "★ GST Council is a constitutional body under Article 279A chaired by Union Finance Minister.\n★ First state to ratify GST Bill: Assam.",
            summary = "Summary: Understanding RBI policy instruments, GDP calculation, and tax reforms is crucial for SSC, Banking, and UPSC Prelims.",
            pyqExamTag = "UPSC / SSC / RBI"
        ),
        // Class 12 - Environment & Ecology
        ChapterEntity(
            id = 12, classId = 7, subjectId = 15,
            titleEn = "Biodiversity, National Parks & Climate Treaties",
            titleHi = "जैव विविधता, राष्ट्रीय उद्यान एवं जलवायु संधियाँ",
            introduction = "English: Ecology studies interactions between organisms and their environment. Conservation protects India's mega-biodiversity hotspots and wetlands.\nहिंदी: पारिस्थितिकी जीवों और उनके पर्यावरण के अंतर्संबंधों का अध्ययन है। भारत विश्व के प्रमुख जैव विविधता वाले देशों में शामिल है।",
            topicNotes = "• 10% Energy Law (Lindeman): Only 10% energy transfers from one trophic level to the next.\n• Biodiversity Hotspots in India (4): Himalayas, Western Ghats, Indo-Burma, Sundaland (Nicobar).\n• In-situ Conservation: National Parks, Wildlife Sanctuaries, Biosphere Reserves.\n• Ex-situ Conservation: Zoos, Botanical Gardens, Seed Banks.\n• Global Treaties: Ramsar Convention (1971 - Wetlands), Montreal Protocol (1987 - Ozone/CFCs), Kyoto Protocol (1997 - Greenhouse gases), Paris Agreement (2015).",
            importantFacts = "1. First National Park in India: Jim Corbett National Park (Uttarakhand, 1936 - originally Hailey).\n2. Largest National Park: Hemis (Ladakh); Smallest: South Button (Andaman).\n3. Project Tiger launched in 1973; Project Elephant in 1992.\n4. Keibul Lamjao (Manipur) is the world's only floating National Park.\n5. Ozone layer is found in Stratosphere (measured in Dobson Units).",
            datesAndEvents = "• 2 Feb 1971: Ramsar Convention (World Wetlands Day)\n• 1972: Wildlife Protection Act & Stockholm Conference\n• 1973: Project Tiger launched\n• 16 Sep 1987: Montreal Protocol (Ozone Day)\n• 5 June: World Environment Day",
            definitions = "• Eutrophication (सुपोषण): Excessive nutrient enrichment in water causing algal bloom & oxygen depletion.\n• Biomagnification: Increase in toxin (like DDT) concentration up the food chain.",
            tablesAndComparisons = "National Park | State | Famous For\nKaziranga | Assam | One-horned Rhinoceros\nGir | Gujarat | Asiatic Lion\nSundarbans | West Bengal | Royal Bengal Tiger, Mangroves\nDachigam | Jammu & Kashmir | Hangul (Kashmir Stag)",
            examples = "Example: Bharatpur (Keoladeo) and Chilika Lake were India's first two Ramsar Wetlands (1981).",
            examPoints = "★ Montreal Protocol -> Ozone depletion; Kyoto Protocol -> Greenhouse gas reduction.\n★ Silent Valley National Park is located in Kerala.",
            summary = "Summary: Environmental treaties, Ramsar sites, and Biosphere Reserves represent a rapidly growing segment in UPSC and SSC exams.",
            pyqExamTag = "UPSC Prelims / SSC"
        ),
        // Remaining GS Subjects Coverage (Class 7–12 mapped cleanly so ALL 20 subjects have rich chapters)
        ChapterEntity(
            id = 13, classId = 5, subjectId = 1,
            titleEn = "Complete Indian History Master Chronology",
            titleHi = "संपूर्ण भारतीय इतिहास: मास्टर समयरेखा",
            introduction = "English: A unified bird's-eye revision of Indian History from Stone Age to 1947 for rapid competitive exam recall.\nहिंदी: प्रतियोगी परीक्षाओं के त्वरित पुनरीक्षण हेतु पाषाण काल से 1947 तक भारतीय इतिहास की संपूर्ण समयरेखा।",
            topicNotes = "• Ancient: Indus Valley -> Vedic -> Mahajanapadas -> Mauryas -> Guptas -> Vardhanas.\n• Medieval: Rajputs -> Cholas -> Delhi Sultanate -> Vijayanagara -> Mughals -> Marathas.\n• Modern: Europeans Arrival -> British Conquest -> 1857 -> Social Reforms -> INC & Gandhian Mass Movements -> 1947.",
            importantFacts = "1. Battle of Hydaspes (326 BCE): Alexander defeated Porus.\n2. Kalinga War (261 BCE): Ashoka embraced Dhamma.\n3. Three Battles of Panipat: 1526 (Babur), 1556 (Akbar), 1761 (Ahmad Shah Abdali).\n4. Battle of Plassey (1757) & Buxar (1764) established British supremacy.",
            datesAndEvents = "• 322 BCE: Maurya Empire founded\n• 78 CE: Saka Era started by Kanishka\n• 319 CE: Gupta Era (Chandragupta I)\n• 1191 & 1192: First & Second Battles of Tarain\n• 1947 (15 Aug): Indian Independence",
            definitions = "• Epigraphy: Study of inscriptions.\n• Numismatics: Study of coins.",
            tablesAndComparisons = "Era / Battle | Year | Key Outcome\nKalinga War | 261 BCE | Ashoka adopted Buddhism\n2nd Battle of Tarain | 1192 | Muhammad Ghori defeated Prithviraj Chauhan\nBattle of Buxar | 1764 | Diwani rights of Bengal to British",
            examples = "Example: Remember the 3 Panipat years 1526–1556–1761 to instantly solve chronological ordering questions.",
            examPoints = "★ Who is called 'Napoleon of India'? -> Samudragupta (by V.A. Smith).\n★ Golden Age of Indian Architecture & Literature -> Gupta Period.",
            summary = "Summary: Connects all eras of Indian History into one coherent revision framework.",
            isImportantQuestionSet = true
        ),
        ChapterEntity(
            id = 14, classId = 6, subjectId = 5,
            titleEn = "World History: Renaissance to World Wars",
            titleHi = "विश्व इतिहास: पुनर्जागरण से विश्व युद्ध तक",
            introduction = "English: Covers major global turning points: Renaissance, American & French Revolutions, Industrial Revolution, WWI & WWII.\nहिंदी: पुनर्जागरण, अमेरिकी एवं फ्रांसीसी क्रांति, औद्योगिक क्रांति तथा प्रथम एवं द्वितीय विश्व युद्ध।",
            topicNotes = "• Renaissance (14th–17th C): Began in Florence, Italy; Da Vinci, Michelangelo, Gutenberg's Printing Press.\n• French Revolution (1789): Storming of Bastille; Liberty, Equality, Fraternity.\n• Russian Revolution (1917): Bolsheviks led by Lenin.\n• WWI (1914–1918) -> Treaty of Versailles -> League of Nations.\n• WWII (1939–1945) -> Hiroshima/Nagasaki -> United Nations (24 Oct 1945).",
            importantFacts = "1. 'Boston Tea Party' (1773) sparked the American War of Independence (4 July 1776).\n2. Industrial Revolution began in Britain (Textile & Steam Engine).\n3. Immediate cause of WWI: Assassination of Archduke Franz Ferdinand (1914).",
            datesAndEvents = "• 1776: US Declaration of Independence\n• 1789: French Revolution\n• 1917: Russian Revolution\n• 1914–1918: World War I | 1939–1945: World War II",
            definitions = "• Cold War: Ideological rivalry between USA (Capitalist) and USSR (Communist) from 1947–1991.",
            tablesAndComparisons = "Revolution | Year | Slogan / Leader\nAmerican | 1776 | No Taxation without Representation (George Washington)\nFrench | 1789 | Liberty, Equality, Fraternity\nRussian | 1917 | Peace, Land, Bread (Vladimir Lenin)",
            examples = "Example: India borrowed the ideals of 'Liberty, Equality, and Fraternity' in the Preamble from the French Revolution.",
            examPoints = "★ Magna Carta (1215, England) is the first written charter of fundamental rights.",
            summary = "Summary: World revolutions shaped modern democracy, constitutionalism, and international institutions.",
            pyqExamTag = "NDA / CDS / UPSC"
        ),
        ChapterEntity(
            id = 15, classId = 4, subjectId = 7,
            titleEn = "World Geography: Continents, Oceans & Winds",
            titleHi = "विश्व भूगोल: महाद्वीप, महासागर और पवनें",
            introduction = "English: Explores Earth's atmosphere layers, ocean currents, major deserts, mountain ranges, and global straits.\nहिंदी: पृथ्वी के वायुमंडल की परतें, महासागरीय धाराएँ, मरुस्थल, पर्वत श्रृंखलाएँ एवं प्रमुख जलसंधियाँ।",
            topicNotes = "• Atmosphere Layers (Bottom to Top): Troposphere (weather), Stratosphere (ozone, jets), Mesosphere (coldest, meteors burn), Thermosphere/Ionosphere (radio waves), Exosphere.\n• Continents by Area: Asia > Africa > North America > South America > Antarctica > Europe > Australia.\n• Major Straits: Palk Strait (India–Sri Lanka), Strait of Gibraltar (Mediterranean–Atlantic), Malacca Strait.",
            importantFacts = "1. Deepest point on Earth: Mariana Trench (Pacific Ocean, ~11,034 m).\n2. Longest mountain range: Andes (South America); Highest peak: Mt. Everest (8848.86 m).\n3. Largest desert: Sahara (Hot); Largest freshwater lake: Lake Superior.\n4. Ring of Fire (Pacific) has 75% of world's active volcanoes.",
            datesAndEvents = "• 1912: Alfred Wegener proposed Continental Drift Theory (Pangaea & Panthalassa).",
            definitions = "• Isotherm: Line joining places of equal temperature.\n• Isobar: Line joining places of equal atmospheric pressure.",
            tablesAndComparisons = "Local Wind | Region | Nature\nChinook | Rockies (USA) | Warm ('Snow eater')\nLoo | North India | Hot & dry summer wind\nMistral | France / Alps | Cold wind\nFoehn | Alps (Europe) | Warm wind",
            examples = "Example: All weather phenomena like clouds, rain, and thunderstorms occur strictly in the Troposphere (क्षोभमंडल).",
            examPoints = "★ Which continent has all 3 lines (Equator, Tropic of Cancer, Tropic of Capricorn) passing through it? -> Africa.\n★ Nile is the longest river; Amazon has the largest water volume.",
            summary = "Summary: Atmosphere layers, local winds, and strait locations are staples of SSC & Railway Geography.",
            pyqExamTag = "SSC / RRB NTPC"
        ),
        ChapterEntity(
            id = 16, classId = 5, subjectId = 11,
            titleEn = "General Science: SI Units & Scientific Instruments",
            titleHi = "सामान्य विज्ञान: SI मात्रक एवं प्रमुख वैज्ञानिक यंत्र",
            introduction = "English: A high-yield General Science guide covering measurement units, everyday physics/chemistry phenomena, and instruments.\nहिंदी: सामान्य विज्ञान के अंतर्गत SI मात्रक, दैनिक जीवन में विज्ञान और प्रमुख वैज्ञानिक यंत्रों का संकलन।",
            topicNotes = "• 7 Base SI Units: Length (metre), Mass (kg), Time (second), Electric Current (Ampere), Temperature (Kelvin), Amount of substance (mole), Luminous intensity (candela).\n• Everyday Phenomena: Blue sky (Rayleigh scattering), Twinkling of stars (Atmospheric refraction), Mirage (Total Internal Reflection), Soap bubbles (Interference).",
            importantFacts = "1. Speed of light in vacuum: 3 × 10⁸ m/s.\n2. Speed of sound in air: ~343 m/s (Sound cannot travel in vacuum).\n3. Normal human body temp: 37°C = 98.6°F = 310 K.\n4. -40°C = -40°F (same reading on both scales).",
            datesAndEvents = "• 1960: International System of Units (SI) officially adopted.",
            definitions = "• Decibel (dB): Unit of sound intensity.\n• Dioptre (D): Unit of power of a lens (P = 1/f in metres).",
            tablesAndComparisons = "Instrument | Measures / Use\nBarometer (बैरोमीटर) | Atmospheric pressure (Sudden fall = Storm)\nHygrometer (हाइग्रोमीटर) | Relative humidity\nLactometer (लैक्टोमीटर) | Purity of milk\nSphygmomanometer | Blood Pressure (Normal: 120/80 mmHg)\nAnemometer | Wind speed",
            examples = "Example: Concave mirror is used in vehicle headlights & dentist mirrors; Convex mirror is used as rear-view mirror.",
            examPoints = "★ Myopia (short-sightedness) corrected by Concave lens; Hypermetropia by Convex lens.\n★ Fuse wire has high resistance and low melting point (Tin + Lead alloy).",
            summary = "Summary: Direct scoring section for Railway ALP/NTPC, SSC GD, and Police exams.",
            isImportantQuestionSet = true
        ),
        ChapterEntity(
            id = 17, classId = 6, subjectId = 16,
            titleEn = "Computer Knowledge: Architecture, Networking & Cyber Security",
            titleHi = "कंप्यूटर ज्ञान: संरचना, नेटवर्किंग और साइबर सुरक्षा",
            introduction = "English: Covers computer generations, CPU architecture, memory hierarchy, OSI model, MS Office shortcuts, and cyber security.\nहिंदी: कंप्यूटर पीढ़ियाँ, मेमोरी, नेटवर्किंग, OSI मॉडल, शॉर्टकट कुंजियाँ और साइबर सुरक्षा।",
            topicNotes = "• Generations: 1st (Vacuum Tubes), 2nd (Transistors), 3rd (IC Chips), 4th (Microprocessors), 5th (AI & ULSI).\n• Memory Hierarchy (Fastest to Slowest): Registers -> Cache -> RAM (Volatile) -> ROM (Non-volatile) -> SSD/HDD.\n• 1 Byte = 8 Bits; 1 Nibble = 4 Bits; 1 KB = 1024 Bytes.\n• Protocols: HTTP (80), HTTPS (443), FTP (21), SMTP (Email sending).",
            importantFacts = "1. Father of Computer: Charles Babbage; First Programmer: Lady Ada Lovelace.\n2. BIOS (Basic Input Output System) is stored in ROM.\n3. Phishing is fraudulent stealing of credentials via fake emails/links.\n4. Shortcut Ctrl+Shift+Esc opens Task Manager; F2 renames file; Ctrl+Z undoes.",
            datesAndEvents = "• 1969: ARPANET (precursor to Internet)\n• 1989: Tim Berners-Lee invented World Wide Web (WWW)",
            definitions = "• Firewall: Network security system monitoring incoming and outgoing traffic.\n• Malware: Malicious software including Virus, Worm, Trojan, Ransomware.",
            tablesAndComparisons = "Memory | Volatility | Speed | Purpose\nRAM | Volatile | Very Fast | Active running programs\nROM | Non-volatile | Moderate | Bootloader / Firmware (BIOS)\nCache | Volatile | Ultra Fast | Bridges CPU and RAM",
            examples = "Example: IPv4 addresses are 32-bit (e.g. 192.168.1.1), while IPv6 addresses are 128-bit.",
            examPoints = "★ In SSC CGL Mains & Delhi Police, 10–20 questions come directly from MS Excel formulas, shortcuts, and networking.",
            summary = "Summary: Computer literacy is mandatory across SSC, Banking, and Police CBT exams.",
            pyqExamTag = "SSC CGL Tier-2 / Police"
        ),
        ChapterEntity(
            id = 18, classId = 5, subjectId = 17,
            titleEn = "Static GK: Books, Important Days & Superlatives",
            titleHi = "स्टैटिक जीके: पुस्तकें, प्रमुख दिवस एवं भारत में प्रथम",
            introduction = "English: Essential static facts covering classical books, national symbols, important dates, and 'First in India' records.\nहिंदी: प्रमुख पुस्तकें व लेखक, राष्ट्रीय प्रतीक, महत्वपूर्ण दिवस और भारत में प्रथम व्यक्तियों का संग्रह।",
            topicNotes = "• National Symbols: Flag adopted 22 July 1947 (Pingali Venkayya); Anthem 'Jana Gana Mana' adopted 24 Jan 1950.\n• Classic Books: Arthashastra (Kautilya), Indica (Megasthenes), Rajatarangini (Kalhana), Ain-i-Akbari (Abul Fazl), Discovery of India (J.L. Nehru), Wings of Fire (A.P.J. Abdul Kalam).",
            importantFacts = "1. First President of India: Dr. Rajendra Prasad; First Woman PM: Indira Gandhi.\n2. First Indian Nobel Laureate: Rabindranath Tagore (1913, Gitanjali).\n3. First Indian in Space: Rakesh Sharma (1984); First Woman in Space (Indian origin): Kalpana Chawla.\n4. Highest Civilian Award: Bharat Ratna (instituted 1954).",
            datesAndEvents = "• 12 Jan: National Youth Day | 15 Jan: Army Day\n• 28 Feb: National Science Day (Raman Effect)\n• 22 April: Earth Day | 21 June: International Yoga Day\n• 26 Nov: Constitution Day | 10 Dec: Human Rights Day",
            definitions = "• Classical Language Status: Granted to Tamil, Sanskrit, Kannada, Telugu, Malayalam, Odia, Marathi, Pali, Prakrit, Assamese, Bengali.",
            tablesAndComparisons = "Award | Field | First Recipient\nBharat Ratna (1954) | Highest Civilian | C. Rajagopalachari, S. Radhakrishnan, C.V. Raman\nJnanpith Award (1965) | Literature | G. Sankara Kurup\nDadasaheb Phalke (1969) | Cinema | Devika Rani",
            examples = "Example: National Science Day (28 Feb) commemorates C.V. Raman's discovery of the Raman Effect in 1928 (Nobel Prize 1930).",
            examPoints = "★ First Bharat Ratna awarded to a non-Indian: Khan Abdul Ghaffar Khan (1987) & Nelson Mandela (1990).",
            summary = "Summary: High-frequency factual bank for one-day competitive exams.",
            isImportantQuestionSet = true
        ),
        ChapterEntity(
            id = 19, classId = 6, subjectId = 18,
            titleEn = "Indian Art, Culture, Dances & Temple Architecture",
            titleHi = "भारतीय कला, संस्कृति, शास्त्रीय नृत्य एवं मंदिर स्थापत्य",
            introduction = "English: Explores India's 8 classical dances, Hindustani & Carnatic music, temple styles (Nagara, Dravida, Vesara), and UNESCO heritage.\nहिंदी: भारत के शास्त्रीय नृत्य, संगीत घराने, मंदिर निर्माण शैलियाँ और यूनेस्को विश्व धरोहर स्थल।",
            topicNotes = "• 8 Classical Dances (Sangeet Natak Akademi): Bharatanatyam (TN), Kathak (North India), Kathakali & Mohiniyattam (Kerala), Kuchipudi (AP), Odissi (Odisha), Manipuri (Manipur), Sattriya (Assam).\n• Temple Styles: Nagara (North - curved Shikhara), Dravida (South - Gopuram & Vimana), Vesara (Deccan - hybrid).\n• Paintings: Ajanta (Buddhist), Madhubani (Bihar), Warli (Maharashtra), Pattachitra (Odisha).",
            importantFacts = "1. Sattriya (Assam, Srimanta Sankardev) was the latest added classical dance (2000).\n2. Konark Sun Temple (Odisha) is known as 'Black Pagoda'; built by Narasimhadeva I.\n3. Brihadisvara Temple (Thanjavur) built by Rajaraja Chola I.\n4. Khajuraho Temples (MP) were built by Chandela rulers.",
            datesAndEvents = "• 1983: First Indian sites added to UNESCO list (Ajanta, Ellora, Agra Fort, Taj Mahal)",
            definitions = "• Garbhagriha (गर्भगृह): Sanctum sanctorum housing the main deity.\n• Gopuram (गोपुरम): Towering entrance gateway of Dravidian temples.",
            tablesAndComparisons = "Classical Dance | State | Notable Exponent\nBharatanatyam | Tamil Nadu | Rukmini Devi Arundale, Yamini Krishnamurthy\nKathak | Uttar Pradesh | Pandit Birju Maharaj\nOdissi | Odisha | Kelucharan Mohapatra\nKuchipudi | Andhra Pradesh | Raja & Radha Reddy",
            examples = "Example: Tansen was associated with Gwalior Gharana and served in Akbar's court as one of the Navratnas.",
            examPoints = "★ Hornbill Festival is celebrated in Nagaland; Pongal in Tamil Nadu; Bihu in Assam.",
            summary = "Summary: Art and Culture carries significant weight in SSC, UPSC Prelims, and State PCS.",
            pyqExamTag = "UPSC / SSC"
        ),
        ChapterEntity(
            id = 20, classId = 5, subjectId = 19,
            titleEn = "Sports: Olympics, Trophies & Terminology",
            titleHi = "खेलकूद: ओलंपिक, प्रमुख ट्रॉफियाँ एवं शब्दावली",
            introduction = "English: Covers Olympic history, major national/international tournaments, prestigious trophies, and sports terminology.\nहिंदी: ओलंपिक इतिहास, प्रमुख राष्ट्रीय/अंतर्राष्ट्रीय खेल ट्रॉफियाँ एवं खेल शब्दावली।",
            topicNotes = "• Modern Olympics started in 1896 (Athens, Greece) by Pierre de Coubertin. Five rings represent 5 continents.\n• Major Indian Honours: Major Dhyan Chand Khel Ratna (highest sporting honour), Arjuna Award, Dronacharya Award (for coaches).\n• National Sports Day: 29 August (Major Dhyan Chand's birthday).",
            importantFacts = "1. First Indian individual Olympic Gold: Abhinav Bindra (2008 Beijing, Shooting).\n2. First Indian Track & Field Olympic Gold: Neeraj Chopra (2020 Tokyo, Javelin Throw 87.58m).\n3. First Indian woman to win two Olympic medals: P.V. Sindhu (Rio 2016 Silver, Tokyo 2020 Bronze); Manu Bhaker won 2 Bronze in Paris 2024.\n4. Santosh Trophy & Durand Cup -> Football; Ranji & Deodhar Trophy -> Cricket; Thomas & Uber Cup -> Badminton.",
            datesAndEvents = "• 1896: First Modern Olympics (Athens)\n• 1951: First Asian Games held in New Delhi\n• 2024: Paris Summer Olympics (India won 6 medals: 1 Silver, 5 Bronze)",
            definitions = "• Duckworth-Lewis-Stern (DLS): Weather-adjusted target method in limited-overs cricket.\n• Grand Slam (Tennis): Australian Open, French Open, Wimbledon, US Open.",
            tablesAndComparisons = "Sport | Famous Cup / Trophy | Key Terms\nFootball | Durand Cup, Santosh Trophy, FIFA | Offside, Hat-trick, Penalty Kick\nHockey | Sultan Azlan Shah, Aga Khan Cup | Bully, Penalty Corner, Scoop\nBadminton | Thomas Cup (Men), Uber Cup (Women) | Shuttle, Smash, Deuce\nCricket | Ranji, Irani, Ashes | LBW, Googly, Chinaman",
            examples = "Example: Wimbledon is the oldest Grand Slam tournament (1877) and the only one played on grass courts.",
            examPoints = "★ Thomas Cup is for Men's Badminton; Uber Cup is for Women's Badminton.\n★ 'Gambit' and 'Checkmate' belong to Chess.",
            summary = "Summary: Trophies, Olympic milestones, and sport terms are quick-win questions in SSC & Railway exams.",
            pyqExamTag = "SSC / Railway / Police"
        ),
        ChapterEntity(
            id = 21, classId = 7, subjectId = 20,
            titleEn = "National & International Organizations & Headquarters",
            titleHi = "प्रमुख राष्ट्रीय एवं अंतर्राष्ट्रीय संगठन और मुख्यालय",
            introduction = "English: Quick reference for UN agencies, multilateral banks, regional blocs, and premier Indian scientific/regulatory institutions.\nहिंदी: संयुक्त राष्ट्र की एजेंसियाँ, अंतर्राष्ट्रीय बैंक, क्षेत्रीय समूह एवं भारत के प्रमुख संस्थान।",
            topicNotes = "• United Nations (UN): Founded 24 Oct 1945, HQ New York; 6 official languages; 5 Permanent Security Council members (USA, UK, France, Russia, China).\n• Geneva Hub: WHO, WTO, ILO, WIPO, WEF (Cologny).\n• Bretton Woods Twins (1944, HQ Washington D.C.): IMF & World Bank.\n• Indian Organizations: ISRO (15 Aug 1969, Bengaluru), DRDO (1958, New Delhi), SEBI (Mumbai), NABARD (1982, Mumbai).",
            importantFacts = "1. UNESCO HQ: Paris; UNICEF HQ: New York; UNEP HQ: Nairobi (Kenya).\n2. International Court of Justice (ICJ) HQ: The Hague (Netherlands).\n3. BRICS originally Brazil, Russia, India, China, South Africa (now expanded with Egypt, Ethiopia, Iran, UAE, Indonesia).\n4. SAARC HQ: Kathmandu (Nepal); ASEAN HQ: Jakarta (Indonesia).",
            datesAndEvents = "• 1944: Bretton Woods Conference\n• 24 Oct 1945: UN Founded\n• 1969 (15 Aug): ISRO Founded\n• 1995 (1 Jan): WTO replaced GATT",
            definitions = "• Veto Power: Special power of the 5 permanent UNSC members to block any substantive resolution.",
            tablesAndComparisons = "Organization | Headquarters | Founded\nUN | New York | 1945\nWHO / WTO / ILO | Geneva | 1948 / 1995 / 1919\nUNESCO | Paris | 1945\nADB | Manila (Philippines) | 1966\nISRO | Bengaluru | 1969",
            examples = "Example: Both IMF and World Bank are headquartered in Washington D.C. and are called the Bretton Woods Twins.",
            examPoints = "★ UNEP (United Nations Environment Programme) HQ is in Nairobi, Kenya.\n★ Interpol HQ is in Lyon, France.",
            summary = "Summary: Headquarters and founding years are among the most frequently tested Static GK topics.",
            isImportantQuestionSet = true,
            pyqExamTag = "SSC / RRB / UPSC"
        )
    )
}
