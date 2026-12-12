package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)

class DataBaseInsertServiceTest {

    @Mock
    private Connection connection;

    @Mock
    private PreparedStatement preparedStatement;

    @InjectMocks
    private DataBaseInsertService dataBaseInsertService;

    @Test
    void DataBaseInsertServiceAccomodationTest() throws SQLException {
        Accommodation accommodation = new Accommodation(1,"Single","Single Bed",2,"Single Room");
        when(connection.prepareStatement("INSERT INTO accommodation (id,type,bed_type,max_guests,description) VALUES (?,?,?,?,?)")).thenReturn(preparedStatement);

        dataBaseInsertService.insertAccommodation(accommodation);

        verify(preparedStatement).setInt(1,1);
        verify(preparedStatement).setString(2,"Single");
        verify(preparedStatement).setString(3,"Single Bed");
        verify(preparedStatement).setInt(4,2);
        verify(preparedStatement).setString(5,"Single Room");
        verify(preparedStatement).executeUpdate();
    }

    @Test
    void DataBaseInsertServiceRoomFairTest() throws SQLException {
        RoomFair roomFair = new RoomFair(1,250,"Summer");
        when(connection.prepareStatement("INSERT INTO room_fair (id,value,season) VALUES (?,?,?)")).thenReturn(preparedStatement);

        dataBaseInsertService.insertRoomFair(roomFair);

        verify(preparedStatement).setInt(1,1);
        verify(preparedStatement).setDouble(2,250);
        verify(preparedStatement).setString(3,"Summer");
        verify(preparedStatement).executeUpdate();
    }

    @Test
    void DataBaseInsertServiceAccommodationRoomFairRelationTest() throws SQLException {
            AccommodationRoomFairRelation accommodationRoomFairRelation = new AccommodationRoomFairRelation(1,1,1);
            when(connection.prepareStatement("INSERT INTO accommodation_room_fair_relation (id,accommodation_id,room_fair_id) VALUES (?,?,?)")).thenReturn(preparedStatement);

            dataBaseInsertService.insertAccommodationRoomFairRelation(accommodationRoomFairRelation);

            verify(preparedStatement).setInt(1,1);
            verify(preparedStatement).setInt(2,1);
            verify(preparedStatement).setInt(3,1);
            verify(preparedStatement).executeUpdate();
    }

}