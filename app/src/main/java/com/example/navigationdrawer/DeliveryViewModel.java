package com.example.navigationdrawer;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.navigationdrawer.entity.Delivery;

import java.util.List;

public class DeliveryViewModel extends AndroidViewModel {
    private DeliveryRepository repository;

    public DeliveryViewModel(@NonNull Application application) {
        super(application);
        repository = new DeliveryRepository(application);
    }

    public LiveData<List<Delivery>> getAllDeliveries() {
        return repository.getAllDeliveries();
    }

    public LiveData<List<Delivery>> getDeliveriesByStatus(String status) {
        return repository.getDeliveriesByStatus(status);
    }

    public LiveData<Integer> getTotalCount() { return repository.getTotalCount(); }
    public LiveData<Integer> getPendingCount() { return repository.getPendingCount(); }
    public LiveData<Integer> getInProgressCount() { return repository.getInProgressCount(); }
    public LiveData<Integer> getCompletedCount() { return repository.getCompletedCount(); }

    public void insert(Delivery delivery) { repository.insert(delivery); }
    public void update(Delivery delivery) { repository.update(delivery); }
    public void delete(Delivery delivery) { repository.delete(delivery); }
}
