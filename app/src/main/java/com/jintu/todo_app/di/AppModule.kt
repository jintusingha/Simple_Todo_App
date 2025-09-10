package com.jintu.todo_app.di

import kotlin.jvm.java



import android.app.Application
import androidx.room.Room
import com.jintu.todo_app.data.local.TodoDao
import com.jintu.todo_app.data.local.TodoDatabase
import com.jintu.todo_app.data.repository.TodoRepositoryImpl
import com.jintu.todo_app.domain.repository.TodoRepository
import com.jintu.todo_app.domain.usecase.AddTodo
import com.jintu.todo_app.domain.usecase.DeleteTodo
import com.jintu.todo_app.domain.usecase.GetTodos
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideTodoDatabase(app: Application): TodoDatabase {
        return Room.databaseBuilder(
            app,
            TodoDatabase::class.java,
            "todo_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideTodoDao(db: TodoDatabase): TodoDao {
        return db.todoDao
    }

    @Provides
    @Singleton
    fun provideTodoRepository(dao: TodoDao): TodoRepository {
        return TodoRepositoryImpl(dao)
    }

    @Provides
    @Singleton
    fun provideAddTodoUseCase(repository: TodoRepository): AddTodo {
        return AddTodo(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteTodoUseCase(repository: TodoRepository): DeleteTodo {
        return DeleteTodo(repository)
    }

    @Provides
    @Singleton
    fun provideGetTodosUseCase(repository: TodoRepository): GetTodos {
        return GetTodos(repository)
    }
}