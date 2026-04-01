package com.fabiha.ems.service;

import java.util.List;

public interface BaseService<T, ID> {

    T create(T dto);

    T getById(ID id);

    List<T> getAll();

    T update(ID id, T dto);

    void delete(ID id);
}