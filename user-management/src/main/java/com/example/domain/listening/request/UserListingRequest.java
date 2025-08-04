package com.example.domain.listening.request;

import com.example.domain.listening.enums.SortDirection;
import com.example.domain.listening.enums.UserSortBy;

public record UserListingRequest(
    String search,
    Integer page,
    Integer size,
    UserSortBy sortBy,
    SortDirection sortDirection
) implements ListingRequest {
}
