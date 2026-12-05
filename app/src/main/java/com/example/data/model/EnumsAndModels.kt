package com.example.data.model

enum class StudyLanguage(val labelEn: String, val labelHi: String) {
    BILINGUAL("Bilingual (HI + EN)", "द्विभाषी (हिंदी + अंग्रेजी)"),
    HINDI("Hindi Only", "केवल हिंदी"),
    ENGLISH("English Only", "केवल अंग्रेजी")
}

enum class ExamTarget(val label: String) {
    SSC("SSC (CGL / CHSL / GD)"),
    RAILWAY("Railway (RRB NTPC / Group D)"),
    UPSC("UPSC CSE"),
    STATE_PCS("State PCS"),
    POLICE("Police Constable / SI"),
    DEFENCE("NDA / CDS / Agniveer"),
    SCHOOL("Class 6–12 Foundation")
}

enum class TestSeriesType(val titleEn: String, val titleHi: String, val durationMinutes: Int) {
    DAILY_QUIZ("Daily 20-Q Quiz", "दैनिक 20 प्रश्न क्विज़", 15),
    WEEKLY_TEST("Weekly GS Test", "साप्ताहिक GS टेस्ट", 25),
    MONTHLY_MOCK("Monthly Mock Test", "मासिक मॉक टेस्ट", 30),
    SUBJECT_TEST("Subject-wise Test", "विषयवार टेस्ट", 20),
    CHAPTER_TEST("Chapter-wise Test", "अध्यायवार टेस्ट", 15),
    SSC_PATTERN("SSC Pattern Test", "SSC पैटर्न टेस्ट", 20),
    RAILWAY_PATTERN("Railway Pattern Test", "रेलवे पैटर्न टेस्ट", 20),
    PYQ_TEST("Previous Year Questions", "पिछले वर्षों के प्रश्न (PYQ)", 20),
    IMPORTANT_TEST("Important Questions", "महत्वपूर्ण प्रश्न संग्रह", 15)
}

enum class CurrentAffairsCategory(val labelEn: String, val labelHi: String) {
    NATIONAL("National", "राष्ट्रीय"),
    INTERNATIONAL("International", "अंतर्राष्ट्रीय"),
    SCHEMES("Govt Schemes", "सरकारी योजनाएँ"),
    AWARDS("Awards & Honours", "पुरस्कार एवं सम्मान"),
    APPOINTMENTS("Appointments", "प्रमुख नियुक्तियाँ"),
    SPORTS("Sports", "खेलकूद")
}

enum class UserRole {
    STUDENT,
    ADMIN
}

enum class AiMode(val labelEn: String, val labelHi: String) {
    ASK_DOUBT("Ask Doubt", "संदेह पूछें"),
    SHORT_NOTES("Short Notes", "संक्षिप्त नोट्स"),
    GENERATE_MCQS("Generate MCQs", "MCQ बनाएँ"),
    STEP_BY_STEP("Step-by-Step", "चरण-दर-चरण समझें")
}
