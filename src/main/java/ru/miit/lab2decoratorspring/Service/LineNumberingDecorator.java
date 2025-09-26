package ru.miit.lab2decoratorspring.Service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service("numbering")
public class LineNumberingDecorator implements IFormatter {
    private final IFormatter formatter;
    @Value("${startNumber}")
    private int startNumber;

    public LineNumberingDecorator(@Qualifier("NoFormat") IFormatter formatter) {
        this.formatter = formatter;
    }

    public void setStartNumber(int startNumber) { this.startNumber = startNumber; }

    @Override
    public String format(String text) {
        String s = formatter.format(text);
        String[] lines = s.split("\n");
        StringBuilder out = new StringBuilder();
        int num = startNumber;
        int maxDigits = String.valueOf(lines.length + startNumber - 1).length();
        for (int i = 0; i < lines.length; i++) {
            String number = String.format("%" + maxDigits + "d", num++);
            out.append(number).append(". ").append(lines[i]);
            if (i != lines.length - 1) out.append('\n');
        }
        return out.toString();
    }
}
