package com.lsbs.dao;

import com.lsbs.model.Wishlist;
import java.util.List;

public interface WishlistDAO {
    boolean save(int userId, int serviceId);
    boolean delete(int userId, int serviceId);
    List<Wishlist> findByUserId(int userId);
    boolean isWishlisted(int userId, int serviceId);
}
