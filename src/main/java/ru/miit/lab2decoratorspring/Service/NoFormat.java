package ru.miit.lab2decoratorspring.Service;

import org.springframework.stereotype.Service;

@Service("NoFormat")
public class NoFormat implements IFormatter {
    @Override
    public String format(String text) {
        return text;
    }
}
