package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SchoolClassDao {
    @Query("SELECT * FROM school_classes ORDER BY orderIndex ASC")
    fun observeAll(): Flow<List<SchoolClassEntity>>

    @Query("SELECT COUNT(*) FROM school_classes")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<SchoolClassEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SchoolClassEntity): Long

    @Delete
    suspend fun delete(item: SchoolClassEntity)
}

@Dao
interface SubjectDao {
    @Query("SELECT * FROM subjects ORDER BY id ASC")
    fun observeAll(): Flow<List<SubjectEntity>>

    @Query("SELECT COUNT(*) FROM subjects")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<SubjectEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SubjectEntity): Long

    @Delete
    suspend fun delete(item: SubjectEntity)
}

@Dao
interface ChapterDao {
    @Query("SELECT * FROM chapters ORDER BY classId ASC, subjectId ASC, id ASC")
    fun observeAll(): Flow<List<ChapterEntity>>

    @Query("SELECT COUNT(*) FROM chapters")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ChapterEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: ChapterEntity): Long

    @Update
    suspend fun update(item: ChapterEntity)

    @Delete
    suspend fun delete(item: ChapterEntity)

    @Query("DELETE FROM chapters WHERE id = :id")
    suspend fun deleteById(id: Int)
}

@Dao
interface McqDao {
    @Query("SELECT * FROM mcqs ORDER BY id ASC")
    fun observeAll(): Flow<List<McqEntity>>

    @Query("SELECT COUNT(*) FROM mcqs")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<McqEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: McqEntity): Long

    @Query("DELETE FROM mcqs WHERE id = :id")
    suspend fun deleteById(id: Int)
}

@Dao
interface CurrentAffairsDao {
    @Query("SELECT * FROM current_affairs ORDER BY id DESC")
    fun observeAll(): Flow<List<CurrentAffairsEntity>>

    @Query("SELECT COUNT(*) FROM current_affairs")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<CurrentAffairsEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CurrentAffairsEntity): Long

    @Update
    suspend fun update(item: CurrentAffairsEntity)

    @Query("DELETE FROM current_affairs WHERE id = :id")
    suspend fun deleteById(id: Int)
}

@Dao
interface StudentDao {
    @Query("SELECT * FROM students ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<StudentEntity>>

    @Query("SELECT * FROM students WHERE id = :id LIMIT 1")
    fun observeById(id: Int): Flow<StudentEntity?>

    @Query("SELECT * FROM students WHERE LOWER(email) = LOWER(:email) LIMIT 1")
    suspend fun findByEmail(email: String): StudentEntity?

    @Query("SELECT COUNT(*) FROM students")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(student: StudentEntity): Long

    @Update
    suspend fun update(student: StudentEntity)

    @Query("DELETE FROM students WHERE id = :id")
    suspend fun deleteById(id: Int)
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks WHERE studentId = :studentId ORDER BY savedAt DESC")
    fun observeForStudent(studentId: Int): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE studentId = :studentId AND chapterId = :chapterId")
    suspend fun remove(studentId: Int, chapterId: Int)
}

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress WHERE studentId = :studentId")
    fun observeForStudent(studentId: Int): Flow<List<ProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(progress: ProgressEntity)

    @Query("DELETE FROM progress WHERE studentId = :studentId AND chapterId = :chapterId")
    suspend fun remove(studentId: Int, chapterId: Int)
}

@Dao
interface TestAttemptDao {
    @Query("SELECT * FROM test_attempts WHERE studentId = :studentId ORDER BY attemptedAt DESC")
    fun observeForStudent(studentId: Int): Flow<List<TestAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(attempt: TestAttemptEntity): Long
}
