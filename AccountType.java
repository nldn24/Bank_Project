package _06_Proje.Bank_Project;

public enum AccountType {

    CHECKING,   // vadesiz hesap
    SAVINGS,    // tasarruf hesabı
    CREDIT      // kredi hesabı
    ;

    @Override
    public String toString() {
        return "AccountType{}";
    }
}

