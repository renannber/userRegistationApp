package com.nan.userregistrationapp;

import android.content.Context; //classe que representa o contexto da aplicação necessario para acessar recursos

import androidx.room.Database; //Anotações para marcar a classe como um banco de dados room
import androidx.room.Room;
import androidx.room.RoomDatabase; //Classe base de representa BD


@Database(entities = {User.class}, version = 1)
public abstract class UserDataBase extends RoomDatabase {
    //instancia unica (singleton) do bd
    private static UserDataBase instance;
    public abstract UserDao userDao();

    //metodo que retorna a instancia do BD
    //O uso do "synchronized" garante que apenas que thread possa acessar este metodo por vez, evitando que duas instancias do bd sejam criadas acidentalmente
public static synchronized UserDataBase getInstance(Context context) {
    //Verificar se já não existe uma instancia de banco de dados criada
    if (instance == null) {
        //Cria a intancia do banco de dados usando room
        //Usa o contexto da aplicação para evitar vazamento de memoria
        //fallbackToDestructive Migration - se houver mudanças de versão e não houver migração o bd sera recriado do zero
        instance = Room.databaseBuilder(
                        context.getApplicationContext(),
                        UserDataBase.class,
                        "user-database"
                )
                .fallbackToDestructiveMigration()
                .build(); // ← isso faltava!
    }
    //retorna a instancia criada
    return instance;
}
}
