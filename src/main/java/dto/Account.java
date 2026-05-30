package dto;

public record Account(String name,
                      String phone,
                      String fax,
                      String website,
                      String billingAddressStreet,
                      String shippingAddressStreet,
                      String billingAddressCity,
                      String shippingAddressCity,
                      String billingAddressState,
                      String shippingAddressState,
                      String dropdownChoice) {

    public static Account oleg() {
        return new Account(
                "Oleg88",
                "937060",
                "93706016",
                "www.avito.ru",
                "Samara, Novo-Sadovaya",
                "Samara, Novo-Vokzalnaya",
                "Novo-Sadovaya",
                "Novo-Vokzalnaya",
                "4448",
                "4545",
                "Analyst"
        );
    }

    public static Account Masha() {
        return new Account(
                "Masha56721233",
                "93706023",
                "93706016123",
                "www.avito3.ru",
                "Moscow, Novo-Sadovaya",
                "Moscow, Novo-Vokzalnaya",
                "Novo-Sadovaya",
                "Novo-Vokzalnaya",
                "4448",
                "4545",
                "Analyst"
        );
    }

    public static Account olegRecordWithFactory() {
        return AccountFactory.getAccountRecord("Analyst");
    }
}
