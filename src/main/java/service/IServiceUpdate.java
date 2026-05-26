package service;

public interface IServiceUpdate {
    <T> void insert(T entity);
    <T> void update(T entity);
    <T> void delete(T entity);
}
