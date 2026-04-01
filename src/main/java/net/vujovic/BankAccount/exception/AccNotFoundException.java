package net.vujovic.BankAccount.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.io.Serial;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class AccNotFoundException extends RuntimeException{
    //IDE ne predlaze (kursor na ime klase -> Alt+Enter)
    //da se doda serialVersionUID jer RuntimException vec ima
    //implementiran @Serializable
    //Palimo inspekciju: File->Settings->Editor->Inspections->
    //->u pretrazi kucamo : serial -> Serializable class without serialVersionUID - cekiramo!
    //-> sada treba da je dodavanje serialVer.. prvo u poudi kada se
    //pritisne Alt+Enter: Create .. serialVer...
    //Metodu throws ne definisemo jer je sadrzana u RuntimeException-u
    //i moze se baciti bilo gdje u kodu
    @Serial
    private static final long serialVersionUID = 8113774064192777966L;
    private String resourceName;
    private String fieldName;
    private Object fieldValue;

    //Polja su korisna za debug, logovanje, API odgovore, frontend poruke

    public AccNotFoundException(String resourceName, String fieldName, Object fieldValue) {
        super(String.format("%s is not found within %s: '%s'",resourceName, fieldName, fieldValue));
        this.resourceName = resourceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }
    //Konstruktor kreira jasnu poruku greske i prosledjuje je RuntimeException klasi


    public String getResourceName() {
        return resourceName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public Object getFieldValue() {
        return fieldValue;
    }
    //Uloga ove klase je da definise specificnu gresku u aplikaciji,
    //signalizira da resurs ne postoji, vraca HTTP 404 i nosi
    //korisne informacije o gresci
    //Ovako rucno definisana obrada izuzetka je dobra praksa u Sb-u
}
