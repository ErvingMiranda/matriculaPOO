package service;

import java.util.List;
import java.util.UUID;

public interface IServiceQuery {
    <T> List<T> findAll(String nameQuery, Class<T> clazz);
    <T> T findById(UUID id, Class<T> clazz);
}
