package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Rabbit4 {

    private Duck5 duck;

    @Autowired
    public void setHare(Duck5 duck) {
        this.duck = duck;
    }

    public String getRulesByDeth() {
        return ", под дубом сундук зарыт" + duck.getRulesByDeth();
    }
}
