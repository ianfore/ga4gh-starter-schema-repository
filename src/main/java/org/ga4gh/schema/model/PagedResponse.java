package org.ga4gh.schema.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Value;

import java.util.List;

/**
 * A paginated response containing a list of items of a certain type.
 */
@AllArgsConstructor
@Getter
public class PagedResponse<T> {
    private final List<T> results;
    private final Pagination pagination;
}
