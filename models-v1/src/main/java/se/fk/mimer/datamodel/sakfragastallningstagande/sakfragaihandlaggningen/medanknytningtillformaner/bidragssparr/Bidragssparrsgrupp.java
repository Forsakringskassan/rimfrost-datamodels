package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.bidragssparr;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.organisation.Organisationsenhet;
import se.fk.mimer.datamodel.referensdata.formansspecifik.bidragssparr.Bsptyper;

import java.util.List;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class Bidragssparrsgrupp
{
    @NotNull
    private UUID id;
    @NotNull
    @Min(1)
    private int version;
    @NotNull
    @NotBlank
    private String bspnamn;
    @NotNull
    private String beskrivning;
    @NotNull
    private Organisationsenhet tillhorOrganisationsenhet;
    @NotNull
    @NotEmpty
    private List<Sakfragetyp> avserSakfragetyperna;
    @NotNull
    private Bsptyper bspgrupp;
}
