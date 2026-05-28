package se.fk.mimer.datamodel.person;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.person.adress.Adress;

import java.util.Optional;

@Jacksonized
@Getter
@Setter
@Builder
public class FysiskPerson
{
    @NotNull
    private String id;
    @NotNull
    @NotBlank
    private String efternamn;
    @NotNull
    @NotBlank
    private String fornamn;
    @NotNull
    @NotBlank
    private String kon;
    private Adress adress;

    public Optional<Adress> getAdress()
    {
        return Optional.ofNullable( adress );
    }
}
