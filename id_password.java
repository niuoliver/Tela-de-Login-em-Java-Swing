package login;

import java.util.HashMap;

//essa classe só possui métodos a serem executados pelos actinon events.
public class id_password {

    //criando um HashMap.
    HashMap<String, String> loginInfo = new HashMap<String, String>();

    public id_password(){
        loginInfo.put("Oliver", "1234");
        loginInfo.put("bro", "pizza");
        loginInfo.put("prometeus", "sisifus");
    }

    protected HashMap<String, String> getLoginInfo() { //criando um getter para retornar valores do HashMap
        return loginInfo;
    }
}
