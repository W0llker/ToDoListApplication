package org.example.entity.dto;

import org.example.entity.Record;

import java.util.List;

public class RecordContainerDto {
    private final List<Record> records;
    private final int countActiveRecords;
    private final int countNotActiveRecords;
    private final String userName;

    public RecordContainerDto(int countActiveRecords, List<Record> records, int countNotActiveRecords, String userName) {
        this.countActiveRecords = countActiveRecords;
        this.records = records;
        this.countNotActiveRecords = countNotActiveRecords;
        this.userName = userName;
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

    public String getUserName() {
        return userName;
    }
}
