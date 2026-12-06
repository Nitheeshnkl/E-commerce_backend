package com.codewithmosh.store.repositories;


import com.codewithmosh.store.practiceEntities.Teacher;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public class TeacherRepository extends JPARepository<Teacher,Integer> {

}
