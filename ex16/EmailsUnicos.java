package ex16;

import java.util.HashSet;

public class EmailsUnicos {
    public static void main(String[] args) {
        HashSet<String> emails = new HashSet<>();
        emails.add("teste@teste.com");
        emails.add("contato@empresa.com");
        emails.add("teste@teste.com"); 
        
        System.out.println("total de emails unicos que entraram: " + emails.size());
    }
}
