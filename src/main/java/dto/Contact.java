package dto;

public record Contact(String firstName,
                      String lastName,
                      String officePhone,
                      String mobile,
                      String jobTitle,
                      String department) {

    public static Contact pasha() {
        return new Contact(
                "Pasha",
                "Hohlov",
                "123123",
                "213123",
                "Manager",
                "Sber"
        );
    }
}


