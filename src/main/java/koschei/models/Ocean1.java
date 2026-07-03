package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Ocean1 {

    @Autowired
    private Island2 island;

    public String getRulesByDeth() {
        return "На море на океане есть остров" + island.getRulesByDeth();
    }
}
