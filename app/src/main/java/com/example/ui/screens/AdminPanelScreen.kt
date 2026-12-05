package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.ChapterEntity
import com.example.data.local.CurrentAffairsEntity
import com.example.data.local.McqEntity
import com.example.data.model.CurrentAffairsCategory
import com.example.data.model.TestSeriesType
import com.example.ui.theme.ErrorCrimson
import com.example.ui.viewmodel.MainDashboardState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminPanelScreen(
    state: MainDashboardState,
    onAddClass: (String, String, Int) -> Unit,
    onAddSubject: (String, String, String, String) -> Unit,
    onSaveChapter: (ChapterEntity) -> Unit,
    onDeleteChapter: (Int) -> Unit,
    onAddMcq: (McqEntity) -> Unit,
    onDeleteMcq: (Int) -> Unit,
    onSaveCurrentAffairs: (CurrentAffairsEntity) -> Unit,
    onDeleteCurrentAffairs: (Int) -> Unit,
    onDeleteStudent: (Int) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    var selectedTab by remember { mutableIntStateOf(0) }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Panel • कंटेंट प्रबंधन") },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("admin_back_button")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize()
            ) {
                ScrollableTabRow(selectedTabIndex = selectedTab) {
                    Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Classes & Subjects") })
                    Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Chapters & PDFs") })
                    Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("MCQs & Tests") })
                    Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text("Current Affairs") })
                    Tab(selected = selectedTab == 4, onClick = { selectedTab = 4 }, text = { Text("Students (${state.allStudents.size})") })
                }

                when (selectedTab) {
                    0 -> AdminClassesSubjectsTab(state, onAddClass, onAddSubject)
                    1 -> AdminChaptersTab(state, context, onSaveChapter, onDeleteChapter)
                    2 -> AdminMcqsTab(state, onAddMcq, onDeleteMcq)
                    3 -> AdminCurrentAffairsTab(state, onSaveCurrentAffairs, onDeleteCurrentAffairs)
                    4 -> AdminStudentsTab(state, onDeleteStudent)
                }
            }
        }
    }
}

@Composable
private fun AdminClassesSubjectsTab(
    state: MainDashboardState,
    onAddClass: (String, String, Int) -> Unit,
    onAddSubject: (String, String, String, String) -> Unit
) {
    var classEn by remember { mutableStateOf("") }
    var classHi by remember { mutableStateOf("") }
    var classOrder by remember { mutableStateOf("13") }
    var subjEn by remember { mutableStateOf("") }
    var subjHi by remember { mutableStateOf("") }
    var subjCategory by remember { mutableStateOf("General Knowledge") }
    var subjDesc by remember { mutableStateOf("") }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Add New Class / Course", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    OutlinedTextField(value = classEn, onValueChange = { classEn = it }, label = { Text("Class Name (English)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = classHi, onValueChange = { classHi = it }, label = { Text("Class Name (Hindi)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = classOrder, onValueChange = { classOrder = it }, label = { Text("Order Index") }, modifier = Modifier.fillMaxWidth())
                    Button(
                        onClick = {
                            if (classEn.isNotBlank()) {
                                onAddClass(classEn, classHi.ifBlank { classEn }, classOrder.toIntOrNull() ?: 13)
                                classEn = ""; classHi = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("admin_add_class_btn")
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Add Class")
                    }
                }
            }
        }

        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Add New GS Subject", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    OutlinedTextField(value = subjEn, onValueChange = { subjEn = it }, label = { Text("Subject Name (English)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = subjHi, onValueChange = { subjHi = it }, label = { Text("Subject Name (Hindi)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = subjCategory, onValueChange = { subjCategory = it }, label = { Text("Category") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = subjDesc, onValueChange = { subjDesc = it }, label = { Text("Bilingual Description") }, modifier = Modifier.fillMaxWidth())
                    Button(
                        onClick = {
                            if (subjEn.isNotBlank()) {
                                onAddSubject(subjEn, subjHi.ifBlank { subjEn }, subjCategory, subjDesc.ifBlank { subjEn })
                                subjEn = ""; subjHi = ""; subjDesc = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("admin_add_subject_btn")
                    ) {
                        Icon(Icons.Filled.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Add Subject")
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminChaptersTab(
    state: MainDashboardState,
    context: android.content.Context,
    onSaveChapter: (ChapterEntity) -> Unit,
    onDeleteChapter: (Int) -> Unit
) {
    var editingId by remember { mutableIntStateOf(0) }
    var selectedClassId by remember(state.classes) { mutableIntStateOf(state.classes.firstOrNull()?.id ?: 1) }
    var selectedSubjectId by remember(state.subjects) { mutableIntStateOf(state.subjects.firstOrNull()?.id ?: 1) }
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var intro by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var facts by remember { mutableStateOf("") }
    var pdfUri by remember { mutableStateOf<String?>(null) }
    var pdfTitle by remember { mutableStateOf<String?>(null) }

    val pdfPicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            pdfUri = uri.toString()
            pdfTitle = uri.lastPathSegment ?: "Uploaded_Notes.pdf"
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (editingId == 0) "Add New Chapter & Upload PDF" else "Editing Chapter #$editingId",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(state.classes, key = { it.id }) { cls ->
                            FilterChip(selected = selectedClassId == cls.id, onClick = { selectedClassId = cls.id }, label = { Text(cls.nameEn) })
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(state.subjects, key = { it.id }) { sub ->
                            FilterChip(selected = selectedSubjectId == sub.id, onClick = { selectedSubjectId = sub.id }, label = { Text(sub.nameEn) })
                        }
                    }
                    OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Chapter Title (English)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = titleHi, onValueChange = { titleHi = it }, label = { Text("Chapter Title (Hindi)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = intro, onValueChange = { intro = it }, label = { Text("Introduction (Bilingual)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Topic-wise Notes") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = facts, onValueChange = { facts = it }, label = { Text("Important Facts & Exam Points") }, modifier = Modifier.fillMaxWidth())

                    OutlinedButton(
                        onClick = { pdfPicker.launch(arrayOf("application/pdf")) },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(pdfTitle ?: "Attach PDF Notes (Optional)")
                    }

                    Button(
                        onClick = {
                            if (titleEn.isNotBlank() && notes.isNotBlank()) {
                                onSaveChapter(
                                    ChapterEntity(
                                        id = editingId,
                                        classId = selectedClassId,
                                        subjectId = selectedSubjectId,
                                        titleEn = titleEn.trim(),
                                        titleHi = titleHi.ifBlank { titleEn }.trim(),
                                        introduction = intro.ifBlank { titleEn }.trim(),
                                        topicNotes = notes.trim(),
                                        importantFacts = facts.ifBlank { "Key exam points included in notes." }.trim(),
                                        datesAndEvents = "Refer topic chronology.",
                                        definitions = "Core terms summarized in notes.",
                                        tablesAndComparisons = "Compare main concepts systematically.",
                                        examples = "NCERT & competitive exam illustrations.",
                                        examPoints = facts.ifBlank { "Important for SSC, Railway, UPSC & PCS." }.trim(),
                                        summary = intro.ifBlank { notes.take(160) }.trim(),
                                        pdfUri = pdfUri,
                                        pdfTitle = pdfTitle
                                    )
                                )
                                editingId = 0; titleEn = ""; titleHi = ""; intro = ""; notes = ""; facts = ""; pdfUri = null; pdfTitle = null
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("admin_save_chapter_btn")
                    ) {
                        Text(if (editingId == 0) "Publish Chapter" else "Update Chapter")
                    }
                }
            }
        }

        items(state.chapters, key = { it.id }) { ch ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(ch.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Text(ch.titleHi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Row {
                        IconButton(onClick = {
                            editingId = ch.id
                            selectedClassId = ch.classId
                            selectedSubjectId = ch.subjectId
                            titleEn = ch.titleEn
                            titleHi = ch.titleHi
                            intro = ch.introduction
                            notes = ch.topicNotes
                            facts = ch.importantFacts
                            pdfUri = ch.pdfUri
                            pdfTitle = ch.pdfTitle
                        }) {
                            Icon(Icons.Filled.Edit, contentDescription = "Edit chapter")
                        }
                        IconButton(onClick = { onDeleteChapter(ch.id) }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete chapter", tint = ErrorCrimson)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminMcqsTab(
    state: MainDashboardState,
    onAddMcq: (McqEntity) -> Unit,
    onDeleteMcq: (Int) -> Unit
) {
    var qEn by remember { mutableStateOf("") }
    var qHi by remember { mutableStateOf("") }
    var optA by remember { mutableStateOf("") }
    var optB by remember { mutableStateOf("") }
    var optC by remember { mutableStateOf("") }
    var optD by remember { mutableStateOf("") }
    var correctIdx by remember { mutableIntStateOf(0) }
    var explanation by remember { mutableStateOf("") }
    var testType by remember { mutableStateOf(TestSeriesType.DAILY_QUIZ) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Add MCQ Question", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(TestSeriesType.entries) { type ->
                            FilterChip(selected = testType == type, onClick = { testType = type }, label = { Text(type.titleEn) })
                        }
                    }
                    OutlinedTextField(value = qEn, onValueChange = { qEn = it }, label = { Text("Question (English)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = qHi, onValueChange = { qHi = it }, label = { Text("Question (Hindi)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = optA, onValueChange = { optA = it }, label = { Text("Option A") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = optB, onValueChange = { optB = it }, label = { Text("Option B") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = optC, onValueChange = { optC = it }, label = { Text("Option C") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = optD, onValueChange = { optD = it }, label = { Text("Option D") }, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("A", "B", "C", "D").forEachIndexed { idx, label ->
                            FilterChip(selected = correctIdx == idx, onClick = { correctIdx = idx }, label = { Text("Ans: $label") })
                        }
                    }
                    OutlinedTextField(value = explanation, onValueChange = { explanation = it }, label = { Text("Explanation (Bilingual)") }, modifier = Modifier.fillMaxWidth())
                    Button(
                        onClick = {
                            if (qEn.isNotBlank() && optA.isNotBlank() && optB.isNotBlank()) {
                                onAddMcq(
                                    McqEntity(
                                        testType = testType.name,
                                        questionEn = qEn.trim(),
                                        questionHi = qHi.ifBlank { qEn }.trim(),
                                        optionA = optA.trim(),
                                        optionB = optB.trim(),
                                        optionC = optC.ifBlank { "None" }.trim(),
                                        optionD = optD.ifBlank { "All" }.trim(),
                                        correctIndex = correctIdx,
                                        explanationBilingual = explanation.ifBlank { "Verified answer key." }.trim()
                                    )
                                )
                                qEn = ""; qHi = ""; optA = ""; optB = ""; optC = ""; optD = ""; explanation = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Text("Add MCQ to Test Bank")
                    }
                }
            }
        }

        items(state.mcqs.take(20), key = { it.id }) { mcq ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(mcq.questionEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, maxLines = 2)
                        Text(mcq.testType, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = { onDeleteMcq(mcq.id) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete MCQ", tint = ErrorCrimson)
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminCurrentAffairsTab(
    state: MainDashboardState,
    onSaveCurrentAffairs: (CurrentAffairsEntity) -> Unit,
    onDeleteCurrentAffairs: (Int) -> Unit
) {
    var titleEn by remember { mutableStateOf("") }
    var titleHi by remember { mutableStateOf("") }
    var summary by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("2026-12-05") }
    var source by remember { mutableStateOf("PIB India") }
    var category by remember { mutableStateOf(CurrentAffairsCategory.NATIONAL) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Publish Current Affairs Update", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(CurrentAffairsCategory.entries) { cat ->
                            FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(cat.labelEn) })
                        }
                    }
                    OutlinedTextField(value = titleEn, onValueChange = { titleEn = it }, label = { Text("Headline (English)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = titleHi, onValueChange = { titleHi = it }, label = { Text("Headline (Hindi)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = summary, onValueChange = { summary = it }, label = { Text("Bilingual Summary") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Date (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = source, onValueChange = { source = it }, label = { Text("Verified Source") }, modifier = Modifier.fillMaxWidth())
                    Button(
                        onClick = {
                            if (titleEn.isNotBlank() && summary.isNotBlank()) {
                                onSaveCurrentAffairs(
                                    CurrentAffairsEntity(
                                        titleEn = titleEn.trim(),
                                        titleHi = titleHi.ifBlank { titleEn }.trim(),
                                        summaryBilingual = summary.trim(),
                                        category = category.name,
                                        publishedDate = date.trim(),
                                        verifiedSource = source.trim()
                                    )
                                )
                                titleEn = ""; titleHi = ""; summary = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Text("Publish Update")
                    }
                }
            }
        }

        items(state.currentAffairs, key = { it.id }) { ca ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(ca.titleEn, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                        Text("${ca.publishedDate} • ${ca.category}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = { onDeleteCurrentAffairs(ca.id) }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Delete news", tint = ErrorCrimson)
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminStudentsTab(
    state: MainDashboardState,
    onDeleteStudent: (Int) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(state.allStudents, key = { it.id }) { student ->
            Card(
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(student.fullName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Text("${student.email} • ${student.targetExam} • ${student.role}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (student.id != state.currentStudent?.id) {
                        IconButton(onClick = { onDeleteStudent(student.id) }) {
                            Icon(Icons.Filled.Delete, contentDescription = "Remove student", tint = ErrorCrimson)
                        }
                    }
                }
            }
        }
    }
}
