package tech.yujimurasaki.securepassword.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class PasswordService {

    public List<String> validatePass(String pass){
        List<String> failures = new ArrayList<>();

        validateLength(pass, failures);

        validateUpperCase(pass,failures);

        validateLowerCase(pass,failures);

        validateNumber(pass,failures);

        validateSpecialChar(pass,failures);
        return failures;

    }



    private void validateLength(String pass, List<String> failures) {
        if (pass != null && pass.length() < 8){
            failures.add("A senha deve possuir pelo menos 08 caracteres.");
        }

    }

    private void validateUpperCase(String pass, List<String> failures) {
        if (!Pattern.matches(".*[A-Z].*",pass)){
            failures.add("A senha deve possuir pelo menos uma letra maiúscula.");
        }
    }
    private void validateLowerCase(String pass, List<String> failures) {
        if (!Pattern.matches(".*[a-z].*",pass)){
            failures.add("A senha deve possuir pelo menos uma letra minúscula.");
        }
    }
    private void validateNumber(String pass, List<String> failures) {
        if(!Pattern.matches(".*[0-9].*",pass)){
            failures.add("A senha deve possuir pelo menos um digito numérico.");
        }
    }
    private void validateSpecialChar(String pass, List<String> failures) {
        if(!Pattern.matches(".*[\\W].*",pass)){
            failures.add("A senha deve possuir pelo menos um caracter especial.");
        }
    }
}
