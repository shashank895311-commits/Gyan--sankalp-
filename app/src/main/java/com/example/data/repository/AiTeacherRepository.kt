package com.example.data.repository

import com.example.data.model.AiMode
import com.example.data.model.StudyLanguage
import kotlinx.coroutines.delay

interface AiTeacherRepository {
    val requiresFirebaseNotice: String
    suspend fun askAiTeacher(
        query: String,
        mode: AiMode,
        language: StudyLanguage,
        topicContext: String? = null
    ): Result<String>
}

class PlaceholderAiTeacherRepository : AiTeacherRepository {
    override val requiresFirebaseNotice: String =
        "Sample AI Mode: Live Gemini AI Teacher requires Firebase setup. Responses shown below are offline sample explanations."

    override suspend fun askAiTeacher(
        query: String,
        mode: AiMode,
        language: StudyLanguage,
        topicContext: String?
    ): Result<String> {
        delay(550) // Simulate network/thinking feedback
        val cleanQuery = query.trim()
        if (cleanQuery.isBlank()) {
            return Result.failure(IllegalArgumentException("Please enter a topic or question."))
        }
        val lower = cleanQuery.lowercase()
        val contextNote = topicContext?.let { "\nContext Topic: $it\n" } ?: ""

        val responseBody = when (mode) {
            AiMode.ASK_DOUBT -> buildDoubtResponse(cleanQuery, lower, language)
            AiMode.SHORT_NOTES -> buildShortNotesResponse(cleanQuery, lower, language)
            AiMode.GENERATE_MCQS -> buildMcqResponse(cleanQuery, lower, language)
            AiMode.STEP_BY_STEP -> buildStepByStepResponse(cleanQuery, lower, language)
        }

        val header = "[Sample AI Response — Firebase Required]$contextNote\n"
        return Result.success(header + responseBody)
    }

    private fun buildDoubtResponse(query: String, lower: String, language: StudyLanguage): String {
        val topicMatch = matchKnowledgeSnippet(lower)
        return when (language) {
            StudyLanguage.HINDI -> """
                प्रश्न: $query
                
                सरल व्याख्या (हिंदी):
                ${topicMatch.first}
                
                परीक्षा उपयोगी मुख्य बिंदु:
                • SSC, Railway और UPSC में इस विषय से तथ्यात्मक व अवधारणात्मक दोनों प्रश्न पूछे जाते हैं।
                • मुख्य तिथियों, अनुच्छेदों या वैज्ञानिक नियमों को संक्षिप्त तालिका में दोहराएँ।
            """.trimIndent()
            StudyLanguage.ENGLISH -> """
                Question: $query
                
                Clear Explanation:
                ${topicMatch.second}
                
                Exam Tip:
                • Focus on dates, constitutional articles, SI units, or cause-effect links for SSC, Railway, and UPSC Prelims.
            """.trimIndent()
            StudyLanguage.BILINGUAL -> """
                Topic / प्रश्न: $query
                
                English Explanation:
                ${topicMatch.second}
                
                हिंदी व्याख्या:
                ${topicMatch.first}
                
                Exam Focus (परीक्षा टिप):
                • Revise definitions + comparative tables and solve 10 chapter MCQs after reading.
            """.trimIndent()
        }
    }

    private fun buildShortNotesResponse(query: String, lower: String, language: StudyLanguage): String {
        val snippet = matchKnowledgeSnippet(lower)
        return when (language) {
            StudyLanguage.HINDI -> """
                संक्षिप्त नोट्स: $query
                1. परिचय: ${snippet.first}
                2. मुख्य बिंदु: परीक्षा में सीधे पूछे जाने वाले तथ्य, प्रमुख वर्ष एवं परिभाषाएँ।
                3. त्वरित रिवीजन: संबंधित अध्याय के कम से कम 20 MCQ अवश्य हल करें।
            """.trimIndent()
            else -> """
                Quick Revision Notes — $query
                • Core Concept (EN): ${snippet.second}
                • मुख्य अवधारणा (HI): ${snippet.first}
                • Key Exam Checklist:
                  1. Memorize foundational dates / articles / formulas.
                  2. Compare exceptions (e.g., West-flowing rivers, Art. 20 & 21).
                  3. Practice PYQs from SSC CGL, RRB NTPC & UPSC Prelims.
            """.trimIndent()
        }
    }

    private fun buildMcqResponse(query: String, lower: String, language: StudyLanguage): String {
        val isPolity = "article" in lower || "constitution" in lower || "polity" in lower || "संविधान" in lower || "अधिकार" in lower
        val isScience = "science" in lower || "physics" in lower || "vitamin" in lower || "cell" in lower || "विज्ञान" in lower
        return if (isPolity) {
            """
                Sample Practice MCQs on "$query":
                
                Q1. Which Article empowers the Supreme Court to issue writs for Fundamental Rights?
                (किस अनुच्छेद के तहत सर्वोच्च न्यायालय मौलिक अधिकारों हेतु रिट जारी करता है?)
                A) Article 14  B) Article 21  C) Article 32  D) Article 226
                Answer: C) Article 32 — Called the 'Heart & Soul' by Dr. B.R. Ambedkar (High Court: Art. 226).
                
                Q2. Which Amendment added 'Secular' and 'Socialist' to the Preamble?
                A) 42nd Amendment (1976)  B) 44th Amendment (1978)  C) 73rd Amendment  D) 86th Amendment
                Answer: A) 42nd Amendment Act, 1976.
            """.trimIndent()
        } else if (isScience) {
            """
                Sample Practice MCQs on "$query":
                
                Q1. Which organelle is known as the 'Powerhouse of the Cell'?
                (कोशिका का ऊर्जा गृह किसे कहा जाता है?)
                A) Ribosome  B) Mitochondria  C) Lysosome  D) Nucleus
                Answer: B) Mitochondria — Produces ATP via cellular respiration.
                
                Q2. What is the SI unit of Power?
                A) Joule  B) Newton  C) Watt  D) Pascal
                Answer: C) Watt (1 Horsepower = 746 Watts).
            """.trimIndent()
        } else {
            """
                Sample Practice MCQs on "$query":
                
                Q1. Which metal was unknown to the Indus Valley Civilization?
                (सिंधु घाटी सभ्यता को किस धातु का ज्ञान नहीं था?)
                A) Copper  B) Bronze  C) Iron  D) Gold
                Answer: C) Iron (लोहा) — Iron appeared later in the Vedic Age.
                
                Q2. Which river is called 'Dakshin Ganga'?
                A) Krishna  B) Kaveri  C) Godavari  D) Narmada
                Answer: C) Godavari — Longest Peninsular river (1465 km).
            """.trimIndent()
        }
    }

    private fun buildStepByStepResponse(query: String, lower: String, language: StudyLanguage): String {
        val snippet = matchKnowledgeSnippet(lower)
        return """
            Step-by-Step Breakdown for "$query":
            
            Step 1 — Foundation (आधार):
            Understand the core definition and historical/scientific context.
            • EN: ${snippet.second}
            • HI: ${snippet.first}
            
            Step 2 — Mechanism & Structure (संरचना और कार्यप्रणाली):
            Break the topic into 3 sub-parts: Causes/Principles, Key Figures/Articles/Formulas, and Exceptions.
            
            Step 3 — Exam Application (परीक्षा में प्रयोग):
            Link facts with PYQs from SSC, Railway, and State PCS so you recognize elimination traps quickly.
        """.trimIndent()
    }

    private fun matchKnowledgeSnippet(lower: String): Pair<String, String> = when {
        "article" in lower || "constitution" in lower || "polity" in lower || "fundamental" in lower || "संविधान" in lower ->
            "भारतीय संविधान विश्व का सबसे बड़ा लिखित संविधान है (26 जनवरी 1950 को लागू)। भाग III (अनुच्छेद 12–35) में मौलिक अधिकार और भाग IV में नीति निदेशक तत्व हैं।" to
                "The Indian Constitution (enforced 26 Jan 1950) balances Fundamental Rights (Part III, Art. 12–35, justiciable) with Directive Principles (Part IV, Art. 36–51, welfare guidelines)."
        "indus" in lower || "harappa" in lower || "history" in lower || "1857" in lower || "सिंधु" in lower || "इतिहास" in lower ->
            "इतिहास के प्रमुख चरण—हड़प्पा की नगरीय योजना, दिल्ली सल्तनत के प्रशासनिक सुधार और 1857 की क्रांति—तिथियों और प्रमुख केंद्रों के साथ याद रखने योग्य हैं।" to
                "Focus on chronology, primary sites/centers, and administrative reforms—such as Harappan urban grids (4:2:1 bricks), Alauddin Khalji's market controls, and 1857 Revolt leadership."
        "river" in lower || "ganga" in lower || "geography" in lower || "solar" in lower || "भूगोल" in lower || "नदी" in lower ->
            "भूगोल में हिमालयी (सदाबहार) व प्रायद्वीपीय नदियों का अंतर, 82°30'E भारतीय मानक समय और वायुमंडल की परतें अत्यंत महत्वपूर्ण हैं।" to
                "Compare Perennial Himalayan rivers (Ganga, Indus, Brahmaputra) with Peninsular rivers (East-flowing deltas like Godavari vs West-flowing estuaries like Narmada/Tapi)."
        "rbi" in lower || "gst" in lower || "economy" in lower || "gdp" in lower || "अर्थव्यवस्था" in lower ->
            "आरबीआई (स्थापना 1935) रेपो दर, CRR और SLR द्वारा मुद्रास्फीति नियंत्रित करता है, जबकि GST (1 जुलाई 2017) अप्रत्यक्ष कर प्रणाली है।" to
                "RBI manages Monetary Policy (Repo Rate, CRR, SLR) to keep inflation within 2–6%, while Fiscal Policy and GST (Art. 279A) govern taxation and public expenditure."
        "science" in lower || "vitamin" in lower || "newton" in lower || "acid" in lower || "physics" in lower || "biology" in lower || "विज्ञान" in lower ->
            "सामान्य विज्ञान में न्यूटन के गति के नियम, SI मात्रक, विटामिन की कमी से होने वाले रोग (A-रतौंधी, C-स्कर्वी, D-रिकेट्स) और pH मान सर्वाधिक पूछे जाते हैं।" to
                "Master high-yield science pillars: Newton's Laws, SI units (Watt, Newton, Joule), Vitamin deficiencies, pH scale (<7 Acidic, >7 Basic), and human organ systems."
        else ->
            "यह विषय कक्षा 6–12 की NCERT और SSC/रेलवे/UPSC सामान्य अध्ययन पाठ्यक्रम का महत्वपूर्ण भाग है। इसे परिचय, प्रमुख तथ्यों और तुलनात्मक तालिका के रूप में तैयार करें।" to
                "This topic is a key component of the Class 6–12 NCERT & Competitive GS syllabus. Study its definition, timeline, tabular comparisons, and practice chapter-wise MCQs."
    }
}
