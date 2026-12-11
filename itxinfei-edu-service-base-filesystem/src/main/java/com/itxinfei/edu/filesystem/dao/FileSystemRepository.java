package com.itxinfei.edu.filesystem.dao;

import com.itxinfei.edu.framework.domain.filesystem.FileSystem;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FileSystemRepository extends MongoRepository<FileSystem,String> {
}
