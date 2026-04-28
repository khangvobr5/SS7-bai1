package com.re.rikkeifood.service;

import com.re.rikkeifood.model.RestaurantProfile;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private List<RestaurantProfile> list = new ArrayList<>();
    private AtomicLong idGen = new AtomicLong(1);

    public List<RestaurantProfile> findAll() {
        return list;
    }

    public void save(RestaurantProfile s) {
        if (s.getId() == null) {
            s.setId(idGen.getAndIncrement());
            list.add(s);
        } else {
            update(s);
        }
    }

    public void update(RestaurantProfile s) {
        list = list.stream().map(st -> st.getId().equals(s.getId()) ? s : st).collect(Collectors.toList());
    }

    public void delete(Long id) {
        list.removeIf(s -> s.getId().equals(id));
    }

    public RestaurantProfile findById(Long id) {
        return list.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }
}