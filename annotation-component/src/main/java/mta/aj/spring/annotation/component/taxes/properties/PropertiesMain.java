package mta.aj.spring.annotation.component.taxes.properties;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.env.MutablePropertySources;

import java.util.HashMap;
import java.util.Map;

public class PropertiesMain {

    public static void main(String[] args) {

        System.out.println("Java properties (System)");
        System.getProperties().list(System.out);

        System.out.println("\nOS properties (env)");
        System.out.println(System.getenv().keySet());

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();

        ConfigurableEnvironment environment = ctx.getEnvironment();

        System.out.println("\nUsing Spring Environment");
        System.out.println("Java Vendor: " + environment.getProperty("java.vendor"));
        System.out.println("NUMBER_OF_PROCESSORS: " + environment.getProperty("NUMBER_OF_PROCESSORS"));

        System.out.println("\nAdding custom properties");
        Map<String, Object> customProperties = new HashMap<>();
        customProperties.put("aProperty", "aValue");
        MutablePropertySources propertySources = environment.getPropertySources();
        propertySources.addLast(new MapPropertySource("customMap", customProperties));
        System.out.println("aProperty: " + environment.getProperty("aProperty"));

        System.out.println("\nAdding custom properties #2");
        customProperties = new HashMap<>();
        customProperties.put("aProperty", "aDifferentValue");
        customProperties.put("java.vendor", "NOT ORACLE");
        customProperties.put("NUMBER_OF_PROCESSORS", "80");
        propertySources.addFirst(new MapPropertySource("customMap2", customProperties));
        System.out.println("aProperty: " + environment.getProperty("aProperty"));
        System.out.println("Java Vendor: " + environment.getProperty("java.vendor"));
        System.out.println("NUMBER_OF_PROCESSORS: " + environment.getProperty("NUMBER_OF_PROCESSORS"));
    }
}
