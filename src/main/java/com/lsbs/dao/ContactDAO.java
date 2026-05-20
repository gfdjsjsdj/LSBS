package com.lsbs.dao;

import com.lsbs.model.Contact;
import java.util.List;

public interface ContactDAO {
    boolean save(Contact contact);
    List<Contact> findAll();
    boolean delete(int id);
}
