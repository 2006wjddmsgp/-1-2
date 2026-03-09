package com.example.todo.mapper;

import com.example.todo.Todo;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TodoMapper {

    @Select("""
        SELECT id, title, completed, created_at AS createdAt
        FROM todo
        ORDER BY completed ASC, id DESC
    """)
    List<Todo> findAll();

    @Insert("""
        INSERT INTO todo (title, completed)
        VALUES (#{title}, #{completed})
    """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Todo todo);

    @Update("""
        UPDATE todo
        SET title = #{title},
            completed = #{completed}
        WHERE id = #{id}
    """)
    void update(Todo todo);

    @Delete("""
        DELETE FROM todo
        WHERE id = #{id}
    """)
    void delete(Long id);

    @Select("""
        SELECT id, title, completed, created_at AS createdAt
        FROM todo
        WHERE id = #{id}
    """)
    Todo findById(Long id);
}