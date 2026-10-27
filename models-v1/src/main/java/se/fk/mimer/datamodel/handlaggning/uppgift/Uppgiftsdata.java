package se.fk.mimer.datamodel.handlaggning.uppgift;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@Builder
public class Uppgiftsdata implements DataModel
{
    private String informationsobjektsId;
    private int informationsobjektsVersion;
    private Informationsobjekt avserInformationsobjekt;

    public Uppgiftsdata(String informationsobjektsId, int informationsobjektsVersion, Informationsobjekt avserInformationsobjekt)
    {
        this.informationsobjektsId = Objects.requireNonNull(informationsobjektsId,"informationsobjektsId can't be null");
        this.informationsobjektsVersion = informationsobjektsVersion;
        this.avserInformationsobjekt = Objects.requireNonNull(avserInformationsobjekt, "avserInformationsobjekt can't be null");
    }
}
