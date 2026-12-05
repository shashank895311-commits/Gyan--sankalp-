package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        SchoolClassEntity::class,
        SubjectEntity::class,
        ChapterEntity::class,
        McqEntity::class,
        CurrentAffairsEntity::class,
        StudentEntity::class,
        BookmarkEntity::class,
        ProgressEntity::class,
        TestAttemptEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class GyanSankalpDatabase : RoomDatabase() {
    abstract fun schoolClassDao(): SchoolClassDao
    abstract fun subjectDao(): SubjectDao
    abstract fun chapterDao(): ChapterDao
    abstract fun mcqDao(): McqDao
    abstract fun currentAffairsDao(): CurrentAffairsDao
    abstract fun studentDao(): StudentDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun progressDao(): ProgressDao
    abstract fun testAttemptDao(): TestAttemptDao

    companion object {
        @Volatile
        private var INSTANCE: GyanSankalpDatabase? = null

        fun getInstance(context: Context): GyanSankalpDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    GyanSankalpDatabase::class.java,
                    "gyan_sankalp.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
