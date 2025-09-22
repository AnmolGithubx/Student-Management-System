package com.studentworks.StudentWorks.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.studentworks.StudentWorks.model.Admin;

import jakarta.transaction.Transactional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, String>
{
    @Query("select a from Admin a where a.username=?1 and a.password=?2")
    public Admin checkadminlogin(String uname, String pwd);

    @Query("delete from Faculty f where email=?1")
    @Modifying //Tells Spring Data JPA that this query changes data in the database (INSERT, UPDATE, DELETE).
//    By default, @Query is for SELECT queries only.
//    Without @Modifying, Spring will try to read results, which causes errors when using DELETE/UPDATE.
    @Transactional
//    Wraps the query in a database transaction., A transaction ensures all changes succeed or fail together.
//    For DELETE/UPDATE operations, a transaction is required to safely modify data.
    public int deletefacByEmail(String email);

    @Query("delete from Student s where email=?1")
    @Modifying
    @Transactional
    public int deletestuByEmail(String email);

//    Custom query: Delete a Faculty by email.
//    Modifying: It changes the database.
//    Transactional: Ensures the delete happens safely in a transaction.

}