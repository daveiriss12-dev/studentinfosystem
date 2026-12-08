import storage.IDandPasswords;
import ui.LoginPage;

public class Main {
    
    public static void main(String[] args){
        
        IDandPasswords idandPasswords = new IDandPasswords();
        LoginPage loginPage = new LoginPage(new java.util.HashMap<>(idandPasswords.getLoginInfo()));
        
    }
}
