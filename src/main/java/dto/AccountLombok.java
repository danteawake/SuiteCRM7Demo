package dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
public class AccountLombok {
    String name;
    String phone;
    String fax;
    String website;
    String billingAddressStreet;
    String shippingAddressStreet;
    String billingAddressCity;
    String shippingAddressCity;
    String billingAddressState;
    String shippingAddressState;
    String dropdownChoice;

    public static AccountLombok oleg() {
        return new AccountLombok(
                "Olegush56721233",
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

    public static AccountLombok olegLombokWithFactory() {
        return AccountFactory.getAccountLombok("Analyst");
    }
}
