package com.asprojects.myjournalapp.repository;

import com.asprojects.myjournalapp.entity.JournalEntry;
import com.asprojects.myjournalapp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String username);

    void deleteByUserName(String name);
}
