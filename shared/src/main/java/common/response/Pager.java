package common.response;

import java.util.List;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Generic Pager class for pagination results
 */
public class Pager<T> {

    private List<T> data;
    private Meta meta;

    private Pager() {}

    private Pager(List<T> data, int pageNo, int size, long totalElements) {
        this.data = data != null ? data : new ArrayList<>();
        this.meta = new Meta(
                pageNo,
                size,
                totalElements,
                size > 0 ? (int) Math.ceil((double) totalElements / size) : 0,
                pageNo < (size > 0 ? (int) Math.ceil((double) totalElements / size) : 0),
                pageNo > 1,
                pageNo == 1,
                pageNo >= (size > 0 ? (int) Math.ceil((double) totalElements / size) : 0) || totalElements == 0
        );
    }

    // Getters
    public List<T> getData() { return data; }
    public Meta getMeta() { return meta; }

    // Builder
    public static <T> PagerBuilder<T> builder() {
        return new PagerBuilder<>();
    }

    /**
     * Meta-info class for pagination
     */
    public static class Meta {
        private int pageNo;
        private int size;
        private long totalElements;
        private int totalPages;
        private boolean hasNext;
        private boolean hasPrevious;
        private boolean first;
        private boolean last;

        public Meta() {}

        public Meta(int pageNo, int size, long totalElements, int totalPages,
                    boolean hasNext, boolean hasPrevious, boolean first, boolean last) {
            this.pageNo = pageNo;
            this.size = size;
            this.totalElements = totalElements;
            this.totalPages = totalPages;
            this.hasNext = hasNext;
            this.hasPrevious = hasPrevious;
            this.first = first;
            this.last = last;
        }

        // Getters
        public int getPageNo() { return pageNo; }
        public int getSize() { return size; }
        public long getTotalElements() { return totalElements; }
        public int getTotalPages() { return totalPages; }
        public boolean isHasNext() { return hasNext; }
        public boolean isHasPrevious() { return hasPrevious; }
        public boolean isFirst() { return first; }
        public boolean isLast() { return last; }
    }

    /**
     * PagerBuilder class
     */
    public static class PagerBuilder<T> {
        private List<T> data;
        private int pageNo = 1;
        private int size = 10;
        private long totalElements = 0;

        public PagerBuilder<T> data(List<T> data) {
            this.data = data;
            return this;
        }

        public PagerBuilder<T> pageNo(int pageNo) {
            this.pageNo = Math.max(1, pageNo);
            return this;
        }

        public PagerBuilder<T> size(int size) {
            this.size = Math.max(1, Math.min(100, size));
            return this;
        }

        public PagerBuilder<T> totalElements(long totalElements) {
            this.totalElements = Math.max(0, totalElements);
            return this;
        }

        public <E> PagerBuilder<T> fromEntities(List<E> entities, Function<E, T> mapper) {
            this.data = entities != null ? entities.stream().map(mapper).collect(Collectors.toList()) : new ArrayList<>();
            return this;
        }

        public PagerBuilder<T> empty() {
            this.data = new ArrayList<>();
            this.totalElements = 0;
            return this;
        }

        public Pager<T> build() {
            return new Pager<>(data, pageNo, size, totalElements);
        }
    }
}