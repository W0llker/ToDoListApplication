package org.example.entity.dto;

import org.example.entity.Record;

import java.util.List;

public class RecordContainerDto {
    private final List<Record> records;
    private final int countActiveRecords;
    private final int countNotActiveRecords;

    public RecordContainerDto(List<Record> records, int countActiveRecords, int countNotActiveRecords) {
        this.countActiveRecords = countActiveRecords;
        this.records = records;
        this.countNotActiveRecords = countNotActiveRecords;
    }

    public int getCountActiveRecords() {
        return countActiveRecords;
    }

    public int getCountNotActiveRecords() {
        return countNotActiveRecords;
    }

    public List<Record> getRecords() {
        return records;
    }
}
