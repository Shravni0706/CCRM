package edu.ccrm.util;

@FunctionalInterface
public interface Searchable<T> {
    boolean matches(T t, String q);
    default String info() { return "Searchable"; }
}
