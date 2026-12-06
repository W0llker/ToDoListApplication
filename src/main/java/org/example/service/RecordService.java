package org.example.service;

import org.example.entity.User;
import org.example.repository.RecordRepository;
import org.example.entity.dto.RecordContainerDto;
import org.example.entity.RecordStatus;
import org.example.entity.Record;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RecordService {
    private final UserService userService;
    private final RecordRepository recordRepository;

    @Autowired
    public RecordService(RecordRepository recordRepository, UserService userService) {
        this.userService = userService;
        this.recordRepository = recordRepository;
    }


    public RecordContainerDto findAllRecords(String filterMode) {
        User user = userService.getCurrentUser();

        List<Record> records = user.getRecords().stream()
                .sorted(Comparator.comparingInt(Record::getId))
                .toList();
        var countActiveRecord = (int) records.stream().filter(record -> record.getStatus() == RecordStatus.ACTIVE).count();
        var countNotActiveRecord = (int) records.stream().filter(record -> record.getStatus() == RecordStatus.DONE).count();
        if (filterMode == null || filterMode.isBlank())
            return new RecordContainerDto(countActiveRecord, records, countNotActiveRecord, user.getName());

        var enumValues = Arrays.stream(RecordStatus.values())
                .map(Enum::name)
                .toList();

        var filterUpperCase = filterMode.toUpperCase();
        if (enumValues.contains(filterUpperCase)) {
            var filterRecords = records.stream()
                    .filter(record -> record.getStatus() == RecordStatus.valueOf(filterUpperCase))
                    .collect(Collectors.toList());
            return new RecordContainerDto(countActiveRecord, filterRecords, countNotActiveRecord, user.getName());
        } else
            return new RecordContainerDto(countActiveRecord, records, countNotActiveRecord, user.getName());
    }

    public void saveRecord(String title) {
        if (title != null && !title.isBlank())
            recordRepository.save(new Record(title, userService.getCurrentUser()));

    }


    public void updateRecordStatus(int id, RecordStatus newStatus) {
        recordRepository.updateStatus(id, newStatus);
    }

    public void deleteRecord(int id) {
        recordRepository.deleteById(id);
    }
}
