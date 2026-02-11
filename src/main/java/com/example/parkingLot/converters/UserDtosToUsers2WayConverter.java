package com.example.parkingLot.converters;

import com.example.parkingLot.dtos.UserDto;
import com.example.parkingLot.enums.UserType;
import com.example.parkingLot.models.Admin;
import com.example.parkingLot.models.ParkingAttendant;
import com.example.parkingLot.models.ParkingLot;
import com.example.parkingLot.models.User;
import com.example.parkingLot.services.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserDtosToUsers2WayConverter {

    @Autowired
    private ParkingLotService parkingLotService;

    public List<User> toUsers(List<UserDto> userDtos, ParkingLot parkingLot) {
        return userDtos.stream().map(userDto -> {
            switch (userDto.getUserType()) {
                case ADMIN:
                    return Admin.builder()
                            .name(userDto.getName())
                            .createdBy(userDto.getCreatedBy())
                            .email(userDto.getEmail())
                            .parkingLot(parkingLot)
                            .build();
                case PARKING_ATTENDANT:
                    return ParkingAttendant.builder()
                            .name(userDto.getName())
                            .createdBy(userDto.getCreatedBy())
                            .email(userDto.getEmail())
                            .parkingLot(parkingLot)
                            .build();
            }
            //should ideally throw exception
            return null;
        }).toList();
    }

    public List<UserDto> toUserDtos(List<User> users) {
        return (List<UserDto>) users.stream().map(user ->
                UserDto.builder()
                        .userType(user instanceof Admin? UserType.ADMIN: UserType.PARKING_ATTENDANT)
                        .name(user.getName())
                        .email(user.getEmail())
                        .createdBy(user.getCreatedBy())
                        .build()).toList();

    }
}
