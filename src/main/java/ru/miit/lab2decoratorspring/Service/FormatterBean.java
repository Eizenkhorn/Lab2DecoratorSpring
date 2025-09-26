package ru.miit.lab2decoratorspring.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

@Service
public class FormatterBean {
    @Value("${useDecoratorList}")
    private String useDecorators;

    private IFormatter formatter;

    @Autowired
    public void setFormatter(ApplicationContext context) {
        String[] beanNameList = useDecorators.split(",");
        formatter = (IFormatter) context.getBean("NoFormat");
        for (String beanName : beanNameList) {
            formatter = (IFormatter) context.getBean(beanName.trim(), formatter);
        }
    }

    public String formatText(String text) {
        return formatter.format(text);
    }
}
