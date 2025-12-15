package com.example.greenlifecrud;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CentreViewModel extends AndroidViewModel {

    private CentreDao centreDao;
    private LiveData<List<Centre>> allCentres;
    private ExecutorService executorService;

    public CentreViewModel(@NonNull Application application) {
        super(application);
        AppDatabase database = AppDatabase.getDatabase(application);
        centreDao = database.centreDao();
        allCentres = centreDao.getAllCentres();
        executorService = Executors.newSingleThreadExecutor();
    }

    // LiveData observer will update UI automatically
    public LiveData<List<Centre>> getAllCentres() {
        return allCentres;
    }

    // Insert operation
    public void insert(Centre centre) {
        executorService.execute(() -> {
            try {
                centreDao.insert(centre);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // Update operation
    public void update(Centre centre) {
        executorService.execute(() -> {
            try {
                centreDao.update(centre);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // Delete operation
    public void delete(Centre centre) {
        executorService.execute(() -> {
            try {
                centreDao.delete(centre);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // Delete all centres
    public void deleteAll() {
        executorService.execute(() -> {
            try {
                centreDao.deleteAll();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        if (executorService != null && !executorService.isShutdown()) {
            executorService.shutdown();
        }
    }
}