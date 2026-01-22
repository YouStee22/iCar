package com.example.icar.dao;

import com.example.icar.models.code.Code;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.Optional;

@RegisterBeanMapper(Code.class)
public interface CodeDao {

    @SqlUpdate("""
        INSERT INTO verification_codes (user_id, code, expires_at, used)
        VALUES (:userId, :code, :expiresAt, :used)
    """)
    void insert(@BindBean Code code);

    @SqlQuery("""
        SELECT *
        FROM verification_codes
        WHERE  code = :code
          AND used = false
    """)
    Optional<Code> findValidCode(@Bind("code") String code);

    @SqlUpdate("""
        DELETE FROM verification_codes
        WHERE id = :id
    """)
    void deleteById(@Bind("id") int id);

//    @SqlQuery("""
//        SELECT *
//        FROM verification_codes
//        WHERE  code = :code
//          AND used = false
//          AND expires_at > NOW()
//    """)
}
