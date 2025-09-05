package com.project.HotelMajesticIn.service.interfaces;

import com.project.HotelMajesticIn.dto.LoginRequest;
import com.project.HotelMajesticIn.dto.Response;
import com.project.HotelMajesticIn.entity.User;

public interface UserService {
    Response register(User user);

    Response login(LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById(String userId);

    Response getMyInfo(String email);
}
