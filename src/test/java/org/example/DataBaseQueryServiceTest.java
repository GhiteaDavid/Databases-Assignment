package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
class DataBaseQueryServiceTest {

    @Mock
    PreparedStatement preparedStatement;

    @Mock
    Connection connection;

    @Mock
    ResultSet resultSet;

    @InjectMocks
    private DataBaseQueryService dataBaseQueryService;

    private final PrintStream out = System.out;
    private ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        byteArrayOutputStream= new ByteArrayOutputStream();
        System.setOut(new PrintStream(byteArrayOutputStream));
    }

    @AfterEach
    void restoreSystemOut() {
        System.setOut(out);
    }

    @Test
    void DataBaseQueryServiceGetAllRoomsTest() {

        try {
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true).thenReturn(false);
            when(resultSet.getString("type")).thenReturn("Single");
            when(resultSet.getDouble("value")).thenReturn(100.0);

            dataBaseQueryService.getAllRoomsAndPrices();
            String expected = "Room Type:Single Price:100.0" + System.lineSeparator();
            assertEquals(expected, byteArrayOutputStream.toString());
            verify(preparedStatement).executeQuery();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

}