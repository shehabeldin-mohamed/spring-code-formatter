package com.spring.tpo08.Model;

import com.google.googlejavaformat.java.Formatter;
import com.google.googlejavaformat.java.FormatterException;
import org.springframework.stereotype.Service;

@Service
public class FormatService {
    private Formatter formatter;

    public String format(String code) throws FormatterException{
        formatter = new Formatter();
        return formatter.formatSource(code);
    }
}
