package ru.miit.lab2decoratorspring.Service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service("indent")
public class FirstLineIndentDecorator implements IFormatter {
    private final IFormatter formatter;
    @Value("${indentSize}")
    private int indentSize;

    public FirstLineIndentDecorator(@Qualifier("NoFormat") IFormatter formatter) {
        this.formatter = formatter;
    }

    public void setIndentSize(int indentSize) { this.indentSize = indentSize; }

    @Override
    public String format(String text) {
        String s = formatter.format(text);
        String[] paragraphs = s.split("\n\n");
        StringBuilder out = new StringBuilder();
        for (int p = 0; p < paragraphs.length; p++) {
            String para = paragraphs[p];
            String[] lines = para.split("\n");
            if (lines.length > 0) {
                StringBuilder first = new StringBuilder();
                for (int i = 0; i < indentSize; i++) first.append(' ');
                first.append(lines[0]);
                out.append(first.toString()).append('\n');
                for (int i = 1; i < lines.length; i++) out.append(lines[i]).append('\n');
            } else {
                out.append('\n');
            }
            if (p != paragraphs.length - 1) out.append('\n');
        }
        return out.toString();
    }
}
