package org.example;

import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@RequiredArgsConstructor
public class DataBaseInsertService {

    private final Connection connection;

    public void insertAccommodation(final Accommodation accommodation){
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO accommodation (id,type,bed_type,max_guests,description) VALUES (?,?,?,?,?)"
            );
            preparedStatement.setInt(1, accommodation.getId());
            preparedStatement.setString(2, accommodation.getType());
            preparedStatement.setString(3, accommodation.getBedType());
            preparedStatement.setInt(4, accommodation.getMaxGuests());
            preparedStatement.setString(5, accommodation.getDescription());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void insertRoomFair(RoomFair roomFair){
        PreparedStatement preparedStatement;
        try {
            preparedStatement = connection.prepareStatement(
                    "INSERT INTO room_fair (id,value,season) VALUES (?,?,?)"
            );
            preparedStatement.setInt(1,roomFair.getId());
            preparedStatement.setDouble(2,roomFair.getValue());
            preparedStatement.setString(3,roomFair.getSeason());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertAccommodationRoomFairRelation(AccommodationRoomFairRelation accommodationRoomFairRelation){
        PreparedStatement preparedStatement;
        try {
            preparedStatement = connection.prepareStatement(
              "INSERT INTO accommodation_room_fair_relation (id,accommodation_id,room_fair_id) VALUES (?,?,?)"
            );
            preparedStatement.setInt(1,accommodationRoomFairRelation.getId());
            preparedStatement.setInt(2,accommodationRoomFairRelation.getAccommodationId());
            preparedStatement.setInt(3,accommodationRoomFairRelation.getRoomFairId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
