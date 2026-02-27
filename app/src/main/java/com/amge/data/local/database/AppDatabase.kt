package com.amge.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.amge.data.local.dao.ItemEstoqueDAO
import com.amge.data.local.entity.ItemEstoqueEntity

/**
 * Definição do banco de dados Room para a aplicação AMGE.
 * Centraliza todas as entities e DAOs.
 */
@Database(
    entities = [ItemEstoqueEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    
    /**
     * Retorna o DAO de ItemEstoque para acesso aos dados.
     */
    abstract fun itemEstoqueDAO(): ItemEstoqueDAO
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        /**
         * Obtém uma instância do banco de dados usando padrão Singleton.
         * Thread-safe com double-checked locking.
         * @param context Contexto da aplicação
         * @return Instância única do AppDatabase
         */
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = createDatabase(context)
                INSTANCE = instance
                instance
            }
        }
        
        /**
         * Cria a instância do banco de dados.
         */
        private fun createDatabase(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "amge_database"
            )
                .fallbackToDestructiveMigration()
                .build()
        }
    }
}
