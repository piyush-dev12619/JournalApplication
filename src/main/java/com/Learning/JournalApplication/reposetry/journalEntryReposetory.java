package com.Learning.JournalApplication.reposetry;

import com.Learning.JournalApplication.Entity.JournalEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface journalEntryReposetory extends MongoRepository<JournalEntry,String> {
}



