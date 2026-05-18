package com.edtech.EdutechApp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edtech.EdutechApp.Models.ExternalLink;
import java.util.List;


@Repository
public interface ExternalLinkRepo extends JpaRepository<ExternalLink,Long>
{
    List<ExternalLink> findByStudentId(Long studentId);
}
