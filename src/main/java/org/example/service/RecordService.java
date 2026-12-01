package org.example.service;

import org.example.dao.RecordDao;
import org.example.dao.RecordDataJPARepository;
import org.example.entity.dto.RecordContainerDto;
import org.example.entity.Record;
import org.example.entity.RecordStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.stream.Collectors;

@Service
@Transactional
public class RecordService {

    private final RecordDao recordDao;

    private final RecordDataJPARepository recordDataJPARepository;

    @Autowired
    public RecordService(RecordDao recordDao, RecordDataJPARepository recordDataJPARepository) {
        this.recordDao = recordDao;
        this.recordDataJPARepository = recordDataJPARepository;
    }


    public RecordContainerDto findAllRecords(String filterMode) {
        var records = recordDao.findAllRecords();
        var countActiveRecord = (int) records.stream().filter(record -> record.getStatus() == RecordStatus.ACTIVE).count();
        var countNotActiveRecord = (int) records.stream().filter(record -> record.getStatus() == RecordStatus.DONE).count();
        if (filterMode == null || filterMode.isBlank())
            return new RecordContainerDto(records, countActiveRecord, countNotActiveRecord);

        var enumValues = Arrays.stream(RecordStatus.values())
                .map(Enum::name)
                .toList();

        var filterUpperCase = filterMode.toUpperCase();
        if (enumValues.contains(filterUpperCase)) {
            var filterRecords = records.stream()
                    .filter(record -> record.getStatus() == RecordStatus.valueOf(filterUpperCase))
                    .collect(Collectors.toList());
            return new RecordContainerDto(filterRecords, countActiveRecord, countNotActiveRecord);
        } else
            return new RecordContainerDto(records, countActiveRecord, countNotActiveRecord);
    }

    public void saveRecord(String title) {
        if (title != null && !title.isBlank())
            recordDataJPARepository.save(new Record(title));

    }


    public void updateRecordStatus(int id, RecordStatus newStatus) {
        recordDao.updateRecord(id, newStatus);
    }

    public void deleteRecord(int id) {
        recordDao.deleteRecord(id);
    }
}
