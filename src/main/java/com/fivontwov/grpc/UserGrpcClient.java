package com.fivontwov.grpc;

// gRPC disabled - keeping file for reference only
/*
import com.fivontwov.grpc.user.GetUsersRequest;
import com.fivontwov.grpc.user.GetUsersResponse;
import com.fivontwov.grpc.user.User;
import com.fivontwov.grpc.user.UserServiceGrpc;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserGrpcClient {

    private final UserServiceGrpc.UserServiceBlockingStub userBlockingStub;

    public Optional<User> getUserById(long id) {
        try {
            log.info("Fetching user from User Service with id: {}", id);
            GetUsersRequest request = GetUsersRequest.newBuilder()
                    .setId(id)
                    .build();
            
            GetUsersResponse response = userBlockingStub.getUsers(request);
            
            if (response.getUsersCount() == 0) {
                log.warn("No user found with id: {}", id);
                return Optional.empty();
            }
            
            User user = response.getUsersList().stream()
                    .findFirst()
                    .orElse(null);
            
            if (user != null) {
                log.info("Successfully fetched user with id: {} and email: {}", id, user.getEmail());
            }
            
            return Optional.ofNullable(user);
        } catch (StatusRuntimeException e) {
            if (e.getStatus() == Status.NOT_FOUND) {
                log.warn("User not found with id: {}", id);
                return Optional.empty();
            }
            log.error("Error calling User Service for user id: {}, Status: {}, Message: {}", 
                    id, e.getStatus(), e.getMessage(), e);
            throw new RuntimeException("Failed to fetch user with id: " + id, e);
        } catch (Exception e) {
            log.error("Unexpected error while fetching user with id: {}", id, e);
            throw new RuntimeException("Error communicating with User Service", e);
        }
    }
}
*/
