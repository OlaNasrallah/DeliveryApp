package com.example.navigationdrawer;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.navigationdrawer.dao.DeliveryDao;
import com.example.navigationdrawer.entity.Delivery;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Delivery.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static final String DB_NAME = "database";
    private static volatile AppDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);



    public abstract DeliveryDao deliveryDao();

    public static AppDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, DB_NAME)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }


    private static RoomDatabase.Callback roomCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            new Thread(() -> {
                DeliveryDao dao = INSTANCE.deliveryDao();
                dao.insertDelivery(new Delivery("Ola Emad", "Ramallah", "Pending", "Fragile","0597599490","5/8/2004"));
                dao.insertDelivery(new Delivery("Ali Ahmad", "Nablus", "In Progress", "Urgent","0597599490","5/8/2004"));
                dao.insertDelivery(new Delivery("Sara Yaser", "Hebron", "Completed", "","0597599490","5/8/2004"));
                dao.insertDelivery(new Delivery("Lina Omar", "Jenin", "Pending", "Call before delivery","0597599490","5/8/2004"));
                dao.insertDelivery(new Delivery("Khaled Hani", "Bethlehem", "Completed", "","0597599490","5/8/2004"));
            }).start();
        }
    };
}
