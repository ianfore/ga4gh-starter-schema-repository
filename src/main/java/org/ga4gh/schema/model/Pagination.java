package org.ga4gh.schema.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Pagination information for GA4GH Schema Registry paged responses.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Pagination {

    /** The current page number in the result set. Numbering starts at 0. */
    private int page;

    /** The specified number of records to return in a payload. Servers MAY return less than the page_size, even if it is not the last page. */
    private int pageSize;

    /** The total number of results available in the result set. */
    private Integer total;

    /** The total number of pages available. */
    private Integer totalPages;

    public static final Pagination SINGLE_PAGE = new Pagination(0, Integer.MAX_VALUE, 1, 1);
}
