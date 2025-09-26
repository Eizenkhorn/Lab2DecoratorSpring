package ru.miit.lab2decoratorspring.Service;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service("aligner")
public class Aligner implements IFormatter {
    private final IFormatter formatter;
    @Value("${widthline}")
    private int width; // стандартная ширина — можно менять

    public Aligner(@Qualifier("NoFormat") IFormatter formatter) {
        this.formatter = formatter;
    }

    public void setWidth(int width) { this.width = width; }

    @Override
    public String format(String text) {
        String input = formatter.format(text);
        String[] paragraphs = input.split("\\n\\n"); // сохраняем абзацы
        StringBuilder out = new StringBuilder();

        Pattern leadingPattern = Pattern.compile("^(\\s*)");

        for (int p = 0; p < paragraphs.length; p++) {
            String paragraph = paragraphs[p];

            // извлекаем ведущие пробелы (если есть) и убираем их из обработки
            Matcher m = leadingPattern.matcher(paragraph);
            String leadingSpaces = "";
            if (m.find()) {
                leadingSpaces = m.group(1);
            }

            // убираем лидирующие и завершающие пробелы для построения слов/строк
            String coreParagraph = paragraph.trim();

            // если после trim() пусто — просто добавляем оригинальную строку (с отступом)
            if (coreParagraph.isEmpty()) {
                out.append(paragraph).append("\n");
                if (p != paragraphs.length - 1) out.append("\n");
                continue;
            }

            // формируем строки (без учёта ведущих пробелов)
            List<String> lines = makeLines(coreParagraph);

            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);

                // если это первая строка абзаца, нужно учесть ширину, уменьшив её на длину отступа
                if (i == 0 && leadingSpaces.length() > 0) {
                    int availableWidth = Math.max(1, width - leadingSpaces.length());
                    if (line.length() < availableWidth && i != lines.size() - 1) {
                        line = justify(line, availableWidth);
                    }
                    // добавляем отступ обратно перед первой строкой
                    out.append(leadingSpaces).append(line).append("\n");
                } else {
                    // обычная линия: используем полную ширину
                    if (line.length() < width && i != lines.size() - 1) {
                        line = justify(line, width);
                    }
                    out.append(line).append("\n");
                }
            }

            if (p != paragraphs.length - 1) out.append("\n");
        }

        return out.toString();
    }

    private List<String> makeLines(String paragraph) {
        String[] words = paragraph.split("\\s+");
        List<String> lines = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        for (String w : words) {
            if (line.length() == 0) {
                line.append(w);
            } else if (line.length() + 1 + w.length() <= width) {
                line.append(' ').append(w);
            } else {
                lines.add(line.toString());
                line = new StringBuilder(w);
            }
        }
        if (line.length() > 0) lines.add(line.toString());
        return lines;
    }

    // Распределяем дополнительные пробелы между словами (не трогаем последний ряд)
    private String justify(String line, int width) {
        if (!line.contains(" ")) return line; // одно слово — нечего распределять
        String[] parts = line.split(" ");
        int totalLen = 0;
        for (String p : parts) totalLen += p.length();
        int spacesNeeded = width - totalLen;
        int gaps = parts.length - 1;
        if (gaps <= 0) return line; // на всякий случай
        int base = spacesNeeded / gaps;
        int extra = spacesNeeded % gaps;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            sb.append(parts[i]);
            if (i < gaps) {
                int sp = 1 + base + (i < extra ? 1 : 0); // минимум 1 + добавочные
                for (int j = 0; j < sp; j++) sb.append(' ');
            }
        }
        return sb.toString();
    }
}