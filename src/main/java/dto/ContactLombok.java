package dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
public class ContactLombok {
    String firstName;
    String lastName;
    String officePhone;
    String mobile;
    String jobTitle;
    String department;

    public static ContactLombok pashaLombok() {
        return new ContactLombok(
                "Pasha",
                "Hohlov",
                "123123",
                "213123",
                "Manager",
                "Sber"
        );
    }
}








