package com.example.navigationdrawer.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.navigationdrawer.entity.Delivery;

import java.util.List;

@Dao
public interface DeliveryDao {
//    @Insert
//    void insertDelivery(Delivery delivery);
//
//    @Update
//    void updateDelivery(Delivery delivery);
//
//    @Delete
//    void deleteDelivery(Delivery delivery);
//
//    @Query("SELECT * FROM delivery_table")
//    LiveData<List<Delivery>> getAllDeliveries();
//
//    @Query("SELECT * FROM delivery_table WHERE status = :status")
//    LiveData<List<Delivery>> getDeliveriesByStatus(String status);

    @Insert
    void insertDelivery(Delivery delivery);

    @Update
    void updateDelivery(Delivery delivery);

    @Delete
    void deleteDelivery(Delivery delivery);

    @Query("SELECT * FROM deliveries ORDER BY id DESC")
    LiveData<List<Delivery>> getAllDeliveries();

    @Query("SELECT * FROM deliveries WHERE status = :status ORDER BY id DESC")
    LiveData<List<Delivery>> getDeliveriesByStatus(String status);

    @Query("SELECT COUNT(*) FROM deliveries")
    LiveData<Integer> getTotalCount();

    @Query("SELECT COUNT(*) FROM deliveries WHERE status = 'Pending'")
    LiveData<Integer> getPendingCount();

    @Query("SELECT COUNT(*) FROM deliveries WHERE status = 'In Progress'")
    LiveData<Integer> getInProgressCount();

    @Query("SELECT COUNT(*) FROM deliveries WHERE status = 'Completed'")
    LiveData<Integer> getCompletedCount();
}
