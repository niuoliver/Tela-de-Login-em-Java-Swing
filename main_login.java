package login;

public class main_login {
    public static void main(String[] args){
        id_password id_password = new id_password();

        loginScreen loginScreen = new loginScreen(id_password.getLoginInfo());
    }
}
