package koschei.models;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Needle7{

    private Deth8 deth;

    @Autowired
    public void setDeth(Deth8 deth) {
        this.deth = deth;
    }

    public String getRulesByDeth() {
        return ", в утке — яйцо" + deth.getRulesByDeth();
    }
}
