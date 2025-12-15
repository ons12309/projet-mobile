package com.example.greenlifecrud;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CentreDao {

    // CREATE - Insert new centre
    @Insert
    long insert(Centre centre);

    // READ - Get all centres
    @Query("SELECT * FROM centres ORDER BY nom ASC")
    LiveData<List<Centre>> getAllCentres();

    // READ - Get centre by ID
    @Query("SELECT * FROM centres WHERE id = :id")
    Centre getCentreById(long id);

    // UPDATE - Update existing centre
    @Update
    void update(Centre centre);

    // DELETE - Delete a centre
    @Delete
    void delete(Centre centre);

    // DELETE - Delete all centres
    @Query("DELETE FROM centres")
    void deleteAll();

    // Search by name
    @Query("SELECT * FROM centres WHERE nom LIKE :searchQuery OR adresse LIKE :searchQuery")
    LiveData<List<Centre>> searchCentres(String searchQuery);

    // Get count
    @Query("SELECT COUNT(*) FROM centres")
    int getCount();
}