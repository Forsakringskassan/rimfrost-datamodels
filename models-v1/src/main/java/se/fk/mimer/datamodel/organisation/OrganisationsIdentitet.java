package se.fk.mimer.datamodel.organisation;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.organisation.OrganisationsIdentitetsKoder;

import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class OrganisationsIdentitet
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private OrganisationsIdentitetsKoder kod;
    @NotNull
    private String varde;
}
