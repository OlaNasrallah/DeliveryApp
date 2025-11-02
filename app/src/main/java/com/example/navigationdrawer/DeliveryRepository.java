package com.example.navigationdrawer;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.navigationdrawer.dao.DeliveryDao;
import com.example.navigationdrawer.entity.Delivery;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DeliveryRepository {
    private DeliveryDao deliveryDao;
    private ExecutorService executorService;

    public DeliveryRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        deliveryDao = db.deliveryDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<List<Delivery>> getAllDeliveries() {
        return deliveryDao.getAllDeliveries();
    }

    public LiveData<List<Delivery>> getDeliveriesByStatus(String status) {
        return deliveryDao.getDeliveriesByStatus(status);
    }

    public LiveData<Integer> getTotalCount() { return deliveryDao.getTotalCount(); }
    public LiveData<Integer> getPendingCount() { return deliveryDao.getPendingCount(); }
    public LiveData<Integer> getInProgressCount() { return deliveryDao.getInProgressCount(); }
    public LiveData<Integer> getCompletedCount() { return deliveryDao.getCompletedCount(); }

    public void insert(Delivery delivery) {
        executorService.execute(() -> deliveryDao.insertDelivery(delivery));
    }

    public void update(Delivery delivery) {
        executorService.execute(() -> deliveryDao.updateDelivery(delivery));
    }

    public void delete(Delivery delivery) {
        executorService.execute(() -> deliveryDao.deleteDelivery(delivery));
    }
}
