package ru.miit.lab2decoratorspring.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.miit.lab2decoratorspring.Service.FormatterBean;


@Service
public class AppStart {
    @Value("${inputText}")
    private String text;

    @Autowired
    private FormatterBean formatterBean;

    public void start() {
        System.out.println("---- Original text ----");
        System.out.println(text);
        System.out.println("\n---- Formatted text ----");
        System.out.println(formatterBean.formatText(text));
    }
}
