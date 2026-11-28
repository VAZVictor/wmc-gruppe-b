package at.htl.lending.dao;

public interface Entity<T> {
    Long id();
    T withId(long newId);
}