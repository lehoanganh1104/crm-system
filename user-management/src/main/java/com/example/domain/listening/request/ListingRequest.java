package com.example.domain.listening.request;

import com.example.domain.listening.enums.SortDirection;

public interface ListingRequest {
    Integer page();
    Integer size();
    Enum<?> sortBy();
    SortDirection sortDirection();
}
