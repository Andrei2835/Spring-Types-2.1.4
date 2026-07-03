package koschei;

import koschei.config.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        KoscheiTheDeathless koschei = context.getBean(KoscheiTheDeathless.class);
        System.out.println(koschei.getRulesByDeth());

        context.close();
    }
}
