package Group6.Etiqa_eMoney.Domain;

import java.util.Map;

public record UserProfile(
        String fullName,
        String email,
        String phoneNumber,
        String idNumber,
        String role
    ) 
{
    public static final Map<String, UserProfile> MOCK_PROFILES = Map.of(
        "Customer", new UserProfile(
                "Nurul Aina binti Zulkifli",
                "nurul@yahoo.com",
                "013-7845120",
                "020815-10-5432",
                "Customer"
        ),
        "Finance", new UserProfile(
                "Muhammad Ali bin Hassan",
                "ali@etiqa-finance.com",
                "019-3321987",
                "STF-2041",
                "Finance"
        ),
        "Claims", new UserProfile(
                "Ahmad Fikri Nabil bin Zamri",
                "fikri@etiqa-claims.com",
                "012-3456789",
                "STF-1024",
                "Claims"
        )
    );

    public static UserProfile getByRole(String role) {
        return MOCK_PROFILES.getOrDefault(role, MOCK_PROFILES.get("Customer"));
    }
}