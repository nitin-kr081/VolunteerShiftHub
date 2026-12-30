
package edu.sst.volunteershifthub.dto;

import java.util.List;

import org.springframework.data.domain.Page;

import edu.sst.volunteershifthub.dto.VolunteerShift.VolunteerShiftResponse;

public class VolunteerShiftPageResponse {

    private List<VolunteerShiftResponse> content;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
    private boolean first;
    private boolean last;

    private VolunteerShiftPageResponse() {
    }

    public static VolunteerShiftPageResponse of(Page<VolunteerShiftResponse> page) {
        VolunteerShiftPageResponse response = new VolunteerShiftPageResponse();

        response.setContent(page.getContent());
        response.setPage(page.getNumber());
        response.setSize(page.getSize());
        response.setTotalElements(page.getTotalElements());
        response.setTotalPages(page.getTotalPages());
        response.setFirst(page.isFirst());
        response.setLast(page.isLast());

        return response;
    }

    public List<VolunteerShiftResponse> getContent() {
        return content;
    }

    public void setContent(List<VolunteerShiftResponse> content) {
        this.content = content;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(long totalElements) {
        this.totalElements = totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public boolean isFirst() {
        return first;
    }

    public void setFirst(boolean first) {
        this.first = first;
    }

    public boolean isLast() {
        return last;
    }

    public void setLast(boolean last) {
        this.last = last;
    }
}
