package com.marvellous.MarvellousFullStack.Service;

import com.marvellous.MarvellousFullStack.Entity.BatchEntry;
import com.marvellous.MarvellousFullStack.Repository.BatchEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Component
public class BatchEntryService
{
    @Autowired
    private BatchEntryRepository batchEntryRepository;

    //C : Create        :POST
    public void saveEntry(BatchEntry batchEntry)
    {
        batchEntryRepository.save(batchEntry);
    }

    //R : Read          :GET
    public List<BatchEntry> getAll()
    {
        return batchEntryRepository.findAll();
    }

    //R : Read(Specific):GET
    public Optional<BatchEntry> findByID(ObjectId id)
    {
        return batchEntryRepository.findById(id);
    }

    //D : Delete        :DELETE
    public void deleteByID(ObjectId id)
    {
        batchEntryRepository.deleteById(id);
    }
}