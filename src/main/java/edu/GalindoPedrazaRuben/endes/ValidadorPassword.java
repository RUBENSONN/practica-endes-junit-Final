package edu.GalindoPedrazaRuben.endes;
public class ValidadorPassword {

    public boolean validar(String password) {
        if (password == null) return false;

        return password.matches("^(?=.*[A-Z])(?=.*\\d).{8,}$");
    }
}