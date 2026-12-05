package com.example.data.seed

import com.example.data.local.CurrentAffairsEntity
import com.example.data.local.McqEntity

object QuizAndCurrentAffairsSeedData {

    fun currentAffairs(): List<CurrentAffairsEntity> = listOf(
        CurrentAffairsEntity(
            titleEn = "India Expands Semiconductor Fabrication & AI Compute Mission",
            titleHi = "भारत ने सेमीकंडक्टर निर्माण और AI कंप्यूट मिशन का विस्तार किया",
            summaryBilingual = "English: The Union Government approved new domestic semiconductor packaging units and additional GPU compute clusters under the IndiaAI Mission to accelerate indigenous AI models and digital public infrastructure.\nहिंदी: केंद्र सरकार ने स्वदेशी AI मॉडल और डिजिटल पब्लिक इंफ्रास्ट्रक्चर को बढ़ावा देने के लिए इंडिया-एआई मिशन के तहत नए सेमीकंडक्टर और GPU क्लस्टर को मंजूरी दी।",
            category = "NATIONAL",
            publishedDate = "2026-12-05",
            verifiedSource = "PIB India (Press Information Bureau)",
            isMonthlyDigestFeatured = true
        ),
        CurrentAffairsEntity(
            titleEn = "RBI Monetary Policy Maintains Growth-Supportive Stance",
            titleHi = "आरबीआई मौद्रिक नीति ने विकास-समर्थक रुख बनाए रखा",
            summaryBilingual = "English: Reserve Bank of India's Monetary Policy Committee (MPC) highlighted resilient domestic demand, digital UPI volume milestones, and stable inflation projections within the 2–6% band.\nहिंदी: भारतीय रिज़र्व बैंक की मौद्रिक नीति समिति (MPC) ने मजबूत घरेलू मांग, रिकॉर्ड UPI लेनदेन और 2–6% के दायरे में स्थिर मुद्रास्फीति पर प्रकाश डाला।",
            category = "NATIONAL",
            publishedDate = "2026-12-04",
            verifiedSource = "Reserve Bank of India Bulletin",
            isMonthlyDigestFeatured = true
        ),
        CurrentAffairsEntity(
            titleEn = "COP Climate Finance & Renewable Grid Corridor Pact",
            titleHi = "जलवायु वित्त और नवीकरणीय ग्रिड कॉरिडोर पर अंतर्राष्ट्रीय समझौता",
            summaryBilingual = "English: Global energy ministers under the International Solar Alliance (ISA) framework committed to cross-border green grid corridors and solar microgrids across Asia and Africa.\nहिंदी: अंतर्राष्ट्रीय सौर गठबंधन (ISA) के अंतर्गत वैश्विक ऊर्जा मंत्रियों ने एशिया और अफ्रीका में ग्रीन ग्रिड कॉरिडोर और सौर माइक्रोग्रिड के विस्तार की प्रतिबद्धता जताई।",
            category = "INTERNATIONAL",
            publishedDate = "2026-12-03",
            verifiedSource = "Ministry of External Affairs / ISA",
            isMonthlyDigestFeatured = true
        ),
        CurrentAffairsEntity(
            titleEn = "PM Surya Ghar Muft Bijli Yojana Crosses Milestone Installations",
            titleHi = "पीएम सूर्य घर मुफ्त बिजली योजना ने रिकॉर्ड रूफटॉप सोलर स्थापना पार की",
            summaryBilingual = "English: The flagship rooftop solar scheme provides up to 300 units of free electricity per month and direct capital subsidy to households across India.\nहिंदी: इस प्रमुख योजना के तहत देश भर के परिवारों को प्रति माह 300 यूनिट तक मुफ्त बिजली और सीधी सब्सिडी प्रदान की जा रही है।",
            category = "SCHEMES",
            publishedDate = "2026-12-02",
            verifiedSource = "Ministry of New & Renewable Energy",
            isMonthlyDigestFeatured = true
        ),
        CurrentAffairsEntity(
            titleEn = "National Science & Innovation Honours Announced",
            titleHi = "राष्ट्रीय विज्ञान एवं नवाचार पुरस्कारों (राष्ट्रीय विज्ञान पुरस्कार) की घोषणा",
            summaryBilingual = "English: Rashtriya Vigyan Puraskar honours distinguished Indian scientists across Vigyan Ratna, Vigyan Shri, and Vigyan Yuva categories for breakthroughs in space, biotech, and quantum physics.\nहिंदी: अंतरिक्ष, जैव प्रौद्योगिकी और क्वांटम भौतिकी में उत्कृष्ट योगदान के लिए वैज्ञानिकों को विज्ञान रत्न, विज्ञान श्री और विज्ञान युवा सम्मान प्रदान किए गए।",
            category = "AWARDS",
            publishedDate = "2026-12-01",
            verifiedSource = "Department of Science & Technology",
            isMonthlyDigestFeatured = true
        ),
        CurrentAffairsEntity(
            titleEn = "Key Leadership Appointments in Constitutional & Defence Bodies",
            titleHi = "संवैधानिक एवं रक्षा संस्थानों में प्रमुख नियुक्तियाँ",
            summaryBilingual = "English: Remember key constitutional offices for exams: Chief Election Commissioner, CAG (Art. 148), Attorney General (Art. 76), and Chief Justice of India (Art. 124) play pivotal governance roles.\nहिंदी: परीक्षा हेतु संवैधानिक पद: मुख्य चुनाव आयुक्त, नियंत्रक एवं महालेखा परीक्षक (अनु. 148), महान्यायवादी (अनु. 76) तथा भारत के मुख्य न्यायाधीश (अनु. 124)।",
            category = "APPOINTMENTS",
            publishedDate = "2026-11-30",
            verifiedSource = "Rashtrapati Bhavan / PIB",
            isMonthlyDigestFeatured = true
        ),
        CurrentAffairsEntity(
            titleEn = "India Shines in International Chess & Shooting World Cup",
            titleHi = "अंतर्राष्ट्रीय शतरंज और शूटिंग विश्व कप में भारत का शानदार प्रदर्शन",
            summaryBilingual = "English: Indian grandmasters and rifle-pistol shooters secured top podium finishes, strengthening India's preparation cycle toward upcoming Asian Games and Olympic qualifiers.\nहिंदी: भारतीय ग्रैंडमास्टर्स और निशानेबाजों ने स्वर्ण एवं रजत पदक जीतकर आगामी एशियाई खेलों और ओलंपिक क्वालीफायर्स के लिए मजबूत दावेदारी पेश की।",
            category = "SPORTS",
            publishedDate = "2026-11-29",
            verifiedSource = "Sports Authority of India (SAI)",
            isMonthlyDigestFeatured = true
        ),
        CurrentAffairsEntity(
            titleEn = "PM-KISAN & Digital Agriculture Mission Updates",
            titleHi = "पीएम-किसान और डिजिटल कृषि मिशन के नवीनतम अपडेट",
            summaryBilingual = "English: AgriStack farmer registries and e-NAM digital mandi integration aim to boost direct income support and transparent crop pricing for smallholders.\nहिंदी: एग्रीस्टैक किसान रजिस्ट्री और ई-नाम डिजिटल मंडी एकीकरण से छोटे किसानों को प्रत्यक्ष आय सहायता और पारदर्शी मूल्य मिल रहा है।",
            category = "SCHEMES",
            publishedDate = "2026-11-28",
            verifiedSource = "Ministry of Agriculture & Farmers Welfare",
            isMonthlyDigestFeatured = true
        )
    )

    fun mcqs(): List<McqEntity> = listOf(
        // 20 MCQs for Chapter 1 (Indus Valley) + Daily Quiz / History / SSC / PYQ!
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Which metal was NOT known to the people of the Indus Valley Civilization?",
            questionHi = "सिंधु घाटी सभ्यता के लोगों को किस धातु का ज्ञान नहीं था?",
            optionA = "Copper (ताँबा)", optionB = "Bronze (कांसा)", optionC = "Iron (लोहा)", optionD = "Gold (सोना)",
            correctIndex = 2,
            explanationBilingual = "Indus Valley was a Bronze Age civilization; Iron came later during the Later Vedic Age (~1000 BCE). | सिंधु सभ्यता कांस्य युगीन थी; लोहे की खोज उत्तर वैदिक काल में हुई।",
            examTag = "SSC CGL PYQ"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "The famous Great Bath was discovered at which Harappan site?",
            questionHi = "प्रसिद्ध 'विशाल स्नानागार' किस हड़प्पा स्थल से प्राप्त हुआ था?",
            optionA = "Harappa", optionB = "Mohenjodaro", optionC = "Lothal", optionD = "Kalibangan",
            correctIndex = 1,
            explanationBilingual = "The Great Bath (विशाल स्नानागार) was excavated at Mohenjodaro by R.D. Banerjee in 1922.",
            examTag = "RRB NTPC"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Which Harappan city is famous for its ancient tidal dockyard?",
            questionHi = "कौन-सा हड़प्पा नगर अपने प्राचीन गोदीबाड़ा (बंदरगाह) के लिए प्रसिद्ध है?",
            optionA = "Banawali", optionB = "Ropar", optionC = "Lothal", optionD = "Alamgirpur",
            correctIndex = 2,
            explanationBilingual = "Lothal, situated on the Bhogava river in Gujarat, had the world's earliest known brick-built dockyard.",
            examTag = "UPSC Prelims"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Who discovered the Harappa site in 1921?",
            questionHi = "1921 में हड़प्पा स्थल की खोज किसने की थी?",
            optionA = "R.D. Banerjee", optionB = "Daya Ram Sahni", optionC = "John Marshall", optionD = "S.R. Rao",
            correctIndex = 1,
            explanationBilingual = "Daya Ram Sahni excavated Harappa on the banks of river Ravi in 1921 under John Marshall.",
            examTag = "SSC CHSL"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Evidences of ploughed agricultural fields were found at:",
            questionHi = "जुते हुए खेत के साक्ष्य किस हड़प्पा स्थल से मिले हैं?",
            optionA = "Kalibangan", optionB = "Dholavira", optionC = "Chanhudaro", optionD = "Rangpur",
            correctIndex = 0,
            explanationBilingual = "Kalibangan (Rajasthan, on Ghaggar river) yielded ploughed fields and fire altars.",
            examTag = "State PCS"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Which Harappan site is divided into three parts (Citadel, Middle Town, Lower Town)?",
            questionHi = "कौन-सा हड़प्पा स्थल तीन भागों (दुर्ग, मध्य नगर, निचला नगर) में विभाजित था?",
            optionA = "Harappa", optionB = "Lothal", optionC = "Dholavira", optionD = "Surkotada",
            correctIndex = 2,
            explanationBilingual = "Dholavira in Rann of Kutch (Gujarat) is a UNESCO World Heritage site known for its 3-tier planning and water reservoirs.",
            examTag = "UPSC / SSC"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Harappan seals were predominantly made of which material?",
            questionHi = "हड़प्पा की मुहरें मुख्य रूप से किस पदार्थ की बनी होती थीं?",
            optionA = "Iron", optionB = "Steatite (सेलखड़ी)", optionC = "Marble", optionD = "Granite",
            correctIndex = 1,
            explanationBilingual = "Most Harappan seals were carved from soft steatite stone (सेलखड़ी) and depicted animals like the unicorn bull.",
            examTag = "SSC CGL"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "The bronze statue of the 'Dancing Girl' was found at:",
            questionHi = "कांस्य की 'नर्तकी की मूर्ति' कहाँ से प्राप्त हुई थी?",
            optionA = "Harappa", optionB = "Mohenjodaro", optionC = "Lothal", optionD = "Rakhigarhi",
            correctIndex = 1,
            explanationBilingual = "Made using the lost-wax casting technique, the Bronze Dancing Girl was found at Mohenjodaro.",
            examTag = "Police / Defence"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "In Mesopotamian records, the Indus region was referred to as:",
            questionHi = "मेसोपोटामिया के अभिलेखों में सिंधु क्षेत्र को क्या कहा गया है?",
            optionA = "Dilmun", optionB = "Magan", optionC = "Meluha", optionD = "Ur",
            correctIndex = 2,
            explanationBilingual = "Mesopotamian cuneiform tablets mention trade with Meluha (Indus region) via Dilmun (Bahrain).",
            examTag = "UPSC Prelims"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Which of the following sites was without a fortified citadel?",
            questionHi = "निम्नलिखित में से किस हड़प्पा नगर में कोई दुर्ग (किलाबंदी) नहीं था?",
            optionA = "Chanhudaro", optionB = "Harappa", optionC = "Kalibangan", optionD = "Mohenjodaro",
            correctIndex = 0,
            explanationBilingual = "Chanhudaro (Sindh) was an industrial bead-making town and is the only major Harappan city without a citadel.",
            examTag = "SSC CGL"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "The Harappan script was:",
            questionHi = "हड़प्पा की लिपि किस प्रकार की थी?",
            optionA = "Alphabetic", optionB = "Cuneiform", optionC = "Pictographic (चित्रात्मक)", optionD = "Brahmi",
            correctIndex = 2,
            explanationBilingual = "Harappan script is pictographic, written boustrophedon (right-to-left then left-to-right), and remains undeciphered.",
            examTag = "RRB NTPC"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Horse remains (bones) in the Indus Valley were notably found at:",
            questionHi = "सिंधु घाटी में घोड़े की अस्थियों के साक्ष्य विशेष रूप से कहाँ मिले हैं?",
            optionA = "Surkotada", optionB = "Banawali", optionC = "Ropar", optionD = "Kot Diji",
            correctIndex = 0,
            explanationBilingual = "Surkotada in Gujarat yielded skeletal remains of a horse from the late Harappan phase.",
            examTag = "State PCS"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Which is the largest Indus Valley site located in India?",
            questionHi = "भारत में स्थित सबसे बड़ा सिंधु घाटी स्थल कौन-सा है?",
            optionA = "Lothal", optionB = "Rakhigarhi", optionC = "Dholavira", optionD = "Kalibangan",
            correctIndex = 1,
            explanationBilingual = "Rakhigarhi in Hisar district, Haryana, is the largest IVC site in India (and overall larger than Mohenjodaro).",
            examTag = "SSC / HSSC"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "What was the standard ratio of Harappan baked bricks (L:B:H)?",
            questionHi = "हड़प्पा की पक्की ईंटों का मानक अनुपात (लंबाई:चौड़ाई:ऊँचाई) क्या था?",
            optionA = "2:1:1", optionB = "4:2:1", optionC = "3:2:1", optionD = "5:3:1",
            correctIndex = 1,
            explanationBilingual = "Standardized bricks followed the uniform 4:2:1 ratio across the entire Indus Valley civilization.",
            examTag = "UPSC / PCS"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Pashupati Mahadeva seal does NOT depict which animal?",
            questionHi = "पशुपति महादेव की मुहर पर इनमें से कौन-सा पशु अंकित नहीं है?",
            optionA = "Elephant (हाथी)", optionB = "Tiger (बाघ)", optionC = "Rhinoceros (गैंडा)", optionD = "Lion (सिंह)",
            correctIndex = 3,
            explanationBilingual = "The Pashupati seal shows Elephant, Tiger, Rhinoceros, Buffalo, and two Deer — Lion and Cow are absent.",
            examTag = "UPSC Prelims"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Harappan weights were mostly cubical and made of:",
            questionHi = "हड़प्पा के बाट मुख्यतः घनाकार थे और किस पत्थर से बने थे?",
            optionA = "Chert (चर्ट)", optionB = "Sandstone", optionC = "Obsidian", optionD = "Limestone",
            correctIndex = 0,
            explanationBilingual = "Cubical weights made of chert followed binary multiples (1, 2, 4, 8, 16, 32, 64...).",
            examTag = "NCERT Class 6/12"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Which crop was the first to be cultivated by Harappans, earning Greeks' name 'Sindon'?",
            questionHi = "हड़प्पावासियों द्वारा सर्वप्रथम किस फसल की खेती की गई जिसे यूनानियों ने 'सिंडन' कहा?",
            optionA = "Wheat", optionB = "Barley", optionC = "Cotton (कपास)", optionD = "Rice",
            correctIndex = 2,
            explanationBilingual = "Harappans were the earliest people to produce cotton; Greeks called cotton 'Sindon' derived from Sindh.",
            examTag = "SSC CGL"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Harappa is located on the banks of which river?",
            questionHi = "हड़प्पा किस नदी के तट पर स्थित है?",
            optionA = "Indus", optionB = "Ravi", optionC = "Sutlej", optionD = "Ghaggar",
            correctIndex = 1,
            explanationBilingual = "Harappa lies on the left bank of river Ravi (Punjab, Pakistan), while Mohenjodaro lies on the Indus.",
            examTag = "RRB Group D"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Evidence of rice husk in the Harappan period was found at:",
            questionHi = "हड़प्पा काल में धान की भूसी के साक्ष्य कहाँ से प्राप्त हुए?",
            optionA = "Lothal & Rangpur", optionB = "Harappa & Banawali", optionC = "Ropar & Alamgirpur", optionD = "Sutkagendor",
            correctIndex = 0,
            explanationBilingual = "Both Lothal and Rangpur in Gujarat yielded evidence of rice cultivation/husks.",
            examTag = "State PCS"
        ),
        McqEntity(
            chapterId = 1, subjectId = 2, testType = "CHAPTER_TEST",
            questionEn = "Which archaeologist was Director-General of ASI when Indus Valley was announced in 1924?",
            questionHi = "1924 में सिंधु घाटी सभ्यता की घोषणा के समय ASI के महानिदेशक कौन थे?",
            optionA = "Alexander Cunningham", optionB = "Sir John Marshall", optionC = "Mortimer Wheeler", optionD = "James Prinsep",
            correctIndex = 1,
            explanationBilingual = "Sir John Marshall formally announced the discovery of the Indus Valley Civilization to the world in 1924.",
            examTag = "SSC / UPSC"
        ),

        // Cross-Subject Questions for Daily 20-Q Quiz, Weekly GS, Monthly Mock, SSC, Railway, PYQ & Subject Tests!
        McqEntity(
            chapterId = 2, subjectId = 6, testType = "DAILY_QUIZ",
            questionEn = "Which planet is known as 'Earth's Twin' and rotates from East to West?",
            questionHi = "किस ग्रह को 'पृथ्वी की जुड़वां बहन' कहा जाता है जो पूर्व से पश्चिम की ओर घूमता है?",
            optionA = "Mars (मंगल)", optionB = "Venus (शुक्र)", optionC = "Mercury (बुध)", optionD = "Saturn (शनि)",
            correctIndex = 1,
            explanationBilingual = "Venus is similar in size to Earth and rotates clockwise (East to West). | शुक्र का आकार पृथ्वी के समान है और यह दक्षिणावर्त घूमता है।",
            examTag = "SSC / Railway"
        ),
        McqEntity(
            chapterId = 2, subjectId = 6, testType = "DAILY_QUIZ",
            questionEn = "Indian Standard Time (82°30' E) is ahead of Greenwich Mean Time by:",
            questionHi = "भारतीय मानक समय (82°30' पूर्व) ग्रीनविच माध्य समय से कितना आगे है?",
            optionA = "4 hours 30 minutes", optionB = "5 hours", optionC = "5 hours 30 minutes", optionD = "6 hours",
            correctIndex = 2,
            explanationBilingual = "Each 15° longitude equals 1 hour; 82.5° / 15° = 5.5 hours (5 hrs 30 mins ahead).",
            examTag = "RRB NTPC"
        ),
        McqEntity(
            chapterId = 3, subjectId = 3, testType = "DAILY_QUIZ",
            questionEn = "Who introduced the Market Control system and 'Dagh' & 'Chehra' in Delhi Sultanate?",
            questionHi = "दिल्ली सल्तनत में बाजार नियंत्रण प्रणाली तथा 'दाग' व 'चेहरा' प्रथा किसने शुरू की?",
            optionA = "Iltutmish", optionB = "Balban", optionC = "Alauddin Khalji", optionD = "Firoz Shah Tughlaq",
            correctIndex = 2,
            explanationBilingual = "Alauddin Khalji introduced strict market price regulation and military reforms (horse branding 'Dagh' & descriptive roll 'Chehra').",
            examTag = "SSC CGL PYQ"
        ),
        McqEntity(
            chapterId = 3, subjectId = 3, testType = "DAILY_QUIZ",
            questionEn = "Moroccan traveller Ibn Battuta visited India during the reign of:",
            questionHi = "मोरक्को का यात्री इब्नबतूता किस शासक के समय भारत आया था?",
            optionA = "Qutb-ud-din Aibak", optionB = "Muhammad bin Tughlaq", optionC = "Sikandar Lodi", optionD = "Akbar",
            correctIndex = 1,
            explanationBilingual = "Ibn Battuta arrived in 1333 CE during Muhammad bin Tughlaq's reign and wrote 'Rihla'.",
            examTag = "UPSC / State PCS"
        ),
        McqEntity(
            chapterId = 4, subjectId = 4, testType = "DAILY_QUIZ",
            questionEn = "Who led the Revolt of 1857 in Bihar (Jagdishpur)?",
            questionHi = "बिहार (जगदीशपुर) में 1857 की क्रांति का नेतृत्व किसने किया था?",
            optionA = "Nana Saheb", optionB = "Kunwar Singh", optionC = "Tatya Tope", optionD = "Mangal Pandey",
            correctIndex = 1,
            explanationBilingual = "Babu Kunwar Singh, the 80-year-old Zamindar of Jagdishpur, led the 1857 uprising in Bihar.",
            examTag = "BPSC / SSC"
        ),
        McqEntity(
            chapterId = 4, subjectId = 4, testType = "DAILY_QUIZ",
            questionEn = "In which year was the Quit India Movement ('Do or Die') launched?",
            questionHi = "'भारत छोड़ो आंदोलन' (करो या मरो) किस वर्ष प्रारंभ हुआ था?",
            optionA = "1930", optionB = "1935", optionC = "1942", optionD = "1946",
            correctIndex = 2,
            explanationBilingual = "Mahatma Gandhi launched the Quit India Movement on 8 August 1942 at Gowalia Tank Maidan, Bombay.",
            examTag = "SSC / Police"
        ),
        McqEntity(
            chapterId = 5, subjectId = 9, testType = "DAILY_QUIZ",
            questionEn = "Which Article was called the 'Heart and Soul of the Constitution' by Dr. B.R. Ambedkar?",
            questionHi = "डॉ. बी.आर. अम्बेडकर ने किस अनुच्छेद को 'संविधान की हृदय और आत्मा' कहा था?",
            optionA = "Article 14", optionB = "Article 19", optionC = "Article 21", optionD = "Article 32",
            correctIndex = 3,
            explanationBilingual = "Article 32 (Right to Constitutional Remedies) empowers citizens to move Supreme Court directly via 5 writs.",
            examTag = "UPSC / SSC PYQ"
        ),
        McqEntity(
            chapterId = 5, subjectId = 9, testType = "DAILY_QUIZ",
            questionEn = "Which Constitutional Amendment added the words 'Socialist', 'Secular', and 'Integrity' to the Preamble?",
            questionHi = "किस संविधान संशोधन द्वारा प्रस्तावना में 'समाजवादी', 'पंथनिरपेक्ष' और 'अखंडता' शब्द जोड़े गए?",
            optionA = "42nd Amendment (1976)", optionB = "44th Amendment (1978)", optionC = "73rd Amendment (1992)", optionD = "86th Amendment (2002)",
            correctIndex = 0,
            explanationBilingual = "The 42nd Amendment Act 1976 ('Mini Constitution') amended the Preamble once.",
            examTag = "SSC CGL"
        ),
        McqEntity(
            chapterId = 6, subjectId = 6, testType = "DAILY_QUIZ",
            questionEn = "Which river is known as 'Dakshin Ganga' (Ganga of the South)?",
            questionHi = "किस नदी को 'दक्षिण गंगा' के नाम से जाना जाता है?",
            optionA = "Krishna", optionB = "Kaveri", optionC = "Godavari", optionD = "Mahanadi",
            correctIndex = 2,
            explanationBilingual = "Godavari (1465 km), originating at Trimbakeshwar in Maharashtra, is the longest Peninsular river.",
            examTag = "RRB NTPC"
        ),
        McqEntity(
            chapterId = 6, subjectId = 6, testType = "DAILY_QUIZ",
            questionEn = "Which Indian river crosses the Tropic of Cancer twice?",
            questionHi = "भारत की कौन-सी नदी कर्क रेखा को दो बार काटती है?",
            optionA = "Narmada", optionB = "Mahi", optionC = "Chambal", optionD = "Luni",
            correctIndex = 1,
            explanationBilingual = "Mahi river originates in MP, flows north into Rajasthan, and turns south into Gujarat, crossing Tropic of Cancer twice.",
            examTag = "SSC / State PCS"
        ),
        McqEntity(
            chapterId = 7, subjectId = 12, testType = "DAILY_QUIZ",
            questionEn = "1 Horsepower (HP) is equal to how many Watts?",
            questionHi = "1 हॉर्सपावर (अश्वशक्ति) कितने वाट के बराबर होता है?",
            optionA = "500 W", optionB = "746 W", optionC = "1000 W", optionD = "786 W",
            correctIndex = 1,
            explanationBilingual = "1 mechanical Horsepower = 746 Watts (Joule/second).",
            examTag = "RRB ALP / Group D"
        ),
        McqEntity(
            chapterId = 7, subjectId = 12, testType = "DAILY_QUIZ",
            questionEn = "What is the escape velocity on the surface of the Earth?",
            questionHi = "पृथ्वी की सतह से पलायन वेग (Escape Velocity) कितना होता है?",
            optionA = "7.9 km/s", optionB = "9.8 km/s", optionC = "11.2 km/s", optionD = "15.4 km/s",
            correctIndex = 2,
            explanationBilingual = "An object needs 11.2 km/s velocity to escape Earth's gravitational pull.",
            examTag = "NDA / SSC"
        ),
        McqEntity(
            chapterId = 8, subjectId = 14, testType = "DAILY_QUIZ",
            questionEn = "Deficiency of Vitamin C causes which disease?",
            questionHi = "विटामिन C की कमी से कौन-सा रोग होता है?",
            optionA = "Rickets", optionB = "Beriberi", optionC = "Scurvy", optionD = "Night Blindness",
            correctIndex = 2,
            explanationBilingual = "Vitamin C (Ascorbic Acid) deficiency causes Scurvy (bleeding gums).",
            examTag = "SSC GD / Railway"
        ),
        McqEntity(
            chapterId = 8, subjectId = 14, testType = "DAILY_QUIZ",
            questionEn = "Which organelle is called the 'Powerhouse of the Cell'?",
            questionHi = "किस कोशिकांग को 'कोशिका का ऊर्जा गृह' (Powerhouse) कहा जाता है?",
            optionA = "Ribosome", optionB = "Mitochondria", optionC = "Lysosome", optionD = "Golgi Body",
            correctIndex = 1,
            explanationBilingual = "Mitochondria generates ATP energy through cellular respiration.",
            examTag = "RRB / SSC"
        ),
        McqEntity(
            chapterId = 9, subjectId = 13, testType = "DAILY_QUIZ",
            questionEn = "What is the chemical formula of Baking Soda?",
            questionHi = "बेकिंग सोडा (खाने का सोडा) का रासायनिक सूत्र क्या है?",
            optionA = "Na₂CO₃", optionB = "NaHCO₃", optionC = "NaOH", optionD = "CaOCl₂",
            correctIndex = 1,
            explanationBilingual = "Sodium Bicarbonate (NaHCO₃) is Baking Soda; Na₂CO₃·10H₂O is Washing Soda.",
            examTag = "RRB Group D PYQ"
        ),
        McqEntity(
            chapterId = 10, subjectId = 8, testType = "DAILY_QUIZ",
            questionEn = "Who presides over the Joint Sitting of both Houses of Parliament (Art. 108)?",
            questionHi = "संसद के दोनों सदनों की संयुक्त बैठक (अनुच्छेद 108) की अध्यक्षता कौन करता है?",
            optionA = "President", optionB = "Vice President", optionC = "Speaker of Lok Sabha", optionD = "Prime Minister",
            correctIndex = 2,
            explanationBilingual = "The President summons the joint sitting, while the Speaker of Lok Sabha presides over it.",
            examTag = "UPSC / SSC"
        ),
        McqEntity(
            chapterId = 11, subjectId = 10, testType = "DAILY_QUIZ",
            questionEn = "On which date was the Goods and Services Tax (GST) implemented in India?",
            questionHi = "भारत में वस्तु एवं सेवा कर (GST) किस तिथि को लागू किया गया था?",
            optionA = "1 April 2017", optionB = "1 July 2017", optionC = "8 Nov 2016", optionD = "1 Jan 2015",
            correctIndex = 1,
            explanationBilingual = "GST was implemented across India on 1 July 2017 via the 101st Constitutional Amendment.",
            examTag = "SSC / State PCS"
        ),
        McqEntity(
            chapterId = 12, subjectId = 15, testType = "DAILY_QUIZ",
            questionEn = "The world's only floating National Park 'Keibul Lamjao' is located in:",
            questionHi = "विश्व का एकमात्र तैरता हुआ राष्ट्रीय उद्यान 'कीबुल लामजाओ' कहाँ स्थित है?",
            optionA = "Assam", optionB = "Manipur", optionC = "Kerala", optionD = "Odisha",
            correctIndex = 1,
            explanationBilingual = "Keibul Lamjao National Park floats on Loktak Lake in Manipur and is home to the Sangai deer.",
            examTag = "UPSC Prelims PYQ"
        ),
        McqEntity(
            chapterId = 17, subjectId = 16, testType = "DAILY_QUIZ",
            questionEn = "Which protocol uses port 443 for secure web communication?",
            questionHi = "सुरक्षित वेब संचार के लिए कौन-सा प्रोटोकॉल पोर्ट 443 का उपयोग करता है?",
            optionA = "HTTP", optionB = "FTP", optionC = "HTTPS", optionD = "SMTP",
            correctIndex = 2,
            explanationBilingual = "HTTPS encrypts web traffic via TLS/SSL and operates on TCP port 443.",
            examTag = "SSC CGL Tier-2"
        ),
        McqEntity(
            chapterId = 21, subjectId = 20, testType = "DAILY_QUIZ",
            questionEn = "Where is the headquarters of the United Nations Environment Programme (UNEP) located?",
            questionHi = "संयुक्त राष्ट्र पर्यावरण कार्यक्रम (UNEP) का मुख्यालय कहाँ स्थित है?",
            optionA = "Geneva", optionB = "Nairobi", optionC = "Paris", optionD = "Vienna",
            correctIndex = 1,
            explanationBilingual = "UNEP headquarters is in Nairobi, Kenya (established 1972).",
            examTag = "UPSC / SSC"
        ),

        // Additional SSC, Railway, PYQ, Important, Art & Culture, Sports, Economy, World Geo MCQs
        McqEntity(
            chapterId = 19, subjectId = 18, testType = "SSC_PATTERN",
            questionEn = "Sattriya classical dance belongs to which Indian state?",
            questionHi = "सत्त्रिया शास्त्रीय नृत्य भारत के किस राज्य से संबंधित है?",
            optionA = "Manipur", optionB = "Assam", optionC = "Odisha", optionD = "Kerala",
            correctIndex = 1,
            explanationBilingual = "Sattriya was introduced by Vaishnava saint Srimanta Sankardev in 15th-century Assam.",
            examTag = "SSC CGL PYQ"
        ),
        McqEntity(
            chapterId = 20, subjectId = 19, testType = "RAILWAY_PATTERN",
            questionEn = "Thomas Cup and Uber Cup are associated with which sport?",
            questionHi = "थॉमस कप और उबेर कप किस खेल से संबंधित हैं?",
            optionA = "Tennis", optionB = "Badminton", optionC = "Hockey", optionD = "Table Tennis",
            correctIndex = 1,
            explanationBilingual = "Thomas Cup (Men) and Uber Cup (Women) are premier international team Badminton tournaments.",
            examTag = "RRB NTPC PYQ"
        ),
        McqEntity(
            chapterId = 15, subjectId = 7, testType = "PYQ_TEST",
            questionEn = "In which atmospheric layer does the Ozone layer lie?",
            questionHi = "ओजोन परत वायुमंडल की किस परत में पाई जाती है?",
            optionA = "Troposphere", optionB = "Stratosphere", optionC = "Mesosphere", optionD = "Thermosphere",
            correctIndex = 1,
            explanationBilingual = "Stratosphere (समताप मंडल) contains the ozone layer that absorbs harmful UV radiation.",
            examTag = "NDA / SSC PYQ"
        ),
        McqEntity(
            chapterId = 16, subjectId = 11, testType = "RAILWAY_PATTERN",
            questionEn = "Which mirror is used as a rear-view mirror in vehicles?",
            questionHi = "वाहनों में पश्च-दृश्य दर्पण (Rear-view mirror) के रूप में किस दर्पण का उपयोग होता है?",
            optionA = "Concave Mirror", optionB = "Convex Mirror", optionC = "Plane Mirror", optionD = "Parabolic Mirror",
            correctIndex = 1,
            explanationBilingual = "Convex mirror (उत्तल दर्पण) always forms an erect, diminished image with a wide field of view.",
            examTag = "RRB Group D PYQ"
        ),
        McqEntity(
            chapterId = 18, subjectId = 17, testType = "IMPORTANT_TEST",
            questionEn = "Who was the first Indian to win the Nobel Prize?",
            questionHi = "नोबेल पुरस्कार जीतने वाले प्रथम भारतीय कौन थे?",
            optionA = "C.V. Raman", optionB = "Rabindranath Tagore", optionC = "Amartya Sen", optionD = "Mother Teresa",
            correctIndex = 1,
            explanationBilingual = "Rabindranath Tagore won the Nobel Prize in Literature in 1913 for 'Gitanjali'.",
            examTag = "Static GK Important"
        ),
        McqEntity(
            chapterId = 13, subjectId = 1, testType = "WEEKLY_TEST",
            questionEn = "Who is known as the 'Napoleon of India'?",
            questionHi = "किसे 'भारत का नेपोलियन' कहा जाता है?",
            optionA = "Chandragupta Maurya", optionB = "Samudragupta", optionC = "Ashoka", optionD = "Harshavardhana",
            correctIndex = 1,
            explanationBilingual = "Historian V.A. Smith called Samudragupta (Gupta Dynasty) the Napoleon of India for his undefeated military campaigns.",
            examTag = "SSC / State PCS"
        ),
        McqEntity(
            chapterId = 14, subjectId = 5, testType = "MONTHLY_MOCK",
            questionEn = "The slogan 'Liberty, Equality, Fraternity' is associated with which revolution?",
            questionHi = "'स्वतंत्रता, समानता और बंधुत्व' का नारा किस क्रांति से संबंधित है?",
            optionA = "Russian Revolution", optionB = "French Revolution", optionC = "American Revolution", optionD = "Industrial Revolution",
            correctIndex = 1,
            explanationBilingual = "French Revolution (1789) popularized Liberty, Equality, and Fraternity.",
            examTag = "UPSC / NDA"
        ),
        McqEntity(
            chapterId = 11, subjectId = 10, testType = "WEEKLY_TEST",
            questionEn = "When was NITI Aayog established, replacing the Planning Commission?",
            questionHi = "योजना आयोग के स्थान पर नीति आयोग की स्थापना कब की गई थी?",
            optionA = "1 January 2014", optionB = "1 January 2015", optionC = "1 April 2016", optionD = "15 August 2015",
            correctIndex = 1,
            explanationBilingual = "NITI Aayog (National Institution for Transforming India) was formed on 1 January 2015.",
            examTag = "SSC / RRB PYQ"
        ),
        McqEntity(
            chapterId = 10, subjectId = 8, testType = "PYQ_TEST",
            questionEn = "Which Constitutional Amendment gave constitutional status to Panchayati Raj?",
            questionHi = "किस संविधान संशोधन ने पंचायती राज को संवैधानिक दर्जा प्रदान किया?",
            optionA = "42nd Amendment", optionB = "61st Amendment", optionC = "73rd Amendment", optionD = "86th Amendment",
            correctIndex = 2,
            explanationBilingual = "73rd Amendment Act 1992 added Part IX and the 11th Schedule (29 subjects) for Panchayats.",
            examTag = "UPSC / State PCS PYQ"
        ),
        McqEntity(
            chapterId = 9, subjectId = 13, testType = "IMPORTANT_TEST",
            questionEn = "Brass (पीतल) is an alloy of which two metals?",
            questionHi = "पीतल (Brass) किन दो धातुओं की मिश्रधातु है?",
            optionA = "Copper and Tin", optionB = "Copper and Zinc", optionC = "Lead and Tin", optionD = "Iron and Carbon",
            correctIndex = 1,
            explanationBilingual = "Brass = Copper (Cu) + Zinc (Zn); Bronze = Copper (Cu) + Tin (Sn).",
            examTag = "SSC / Railway Important"
        )
    )
}
