package com.itxinfei.edu.manage_media_process.dao;

import com.itxinfei.edu.framework.domain.media.MediaFile;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MediaFileRepository extends MongoRepository<MediaFile,String> {
}
