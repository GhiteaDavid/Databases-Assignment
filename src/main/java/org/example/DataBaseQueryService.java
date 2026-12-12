package org.example;

import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@RequiredArgsConstructor
public class DataBaseQueryService {

    private final Connection connection;

    public void getAllRoomsAndPrices(){

        try {
            String selectStatement = "SELECT * FROM accommodation_room_fair_relation INNER JOIN accommodation ON accommodation_room_fair_relation.accommodation_id=accommodation.id INNER JOIN room_fair ON accommodation_room_fair_relation.room_fair_id=room_fair.id ";
            PreparedStatement preparedStatement=connection.prepareStatement(selectStatement);
            ResultSet resultSet=preparedStatement.executeQuery();
            while(resultSet.next()){
                System.out.println("Room Type:"+ resultSet.getString("type") + " Price:" + resultSet.getDouble("value"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
