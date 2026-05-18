package com.edtech.EdutechApp.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.edtech.EdutechApp.Models.Rule;

@Repository
public interface RuleRepo extends JpaRepository<Rule,Long>
{

}
