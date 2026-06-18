package com.ace_brn.JJLCLogisticBackend.common;

import java.util.List;

public record PageResponse<T> (
        List<T> contents,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
}
