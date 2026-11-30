package se.fk.mimer.datamodel.handlaggning.uppgift;

import lombok.NonNull;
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
    @NonNull
    private String informationsobjektsId;
    private int informationsobjektsVersion;
    @NonNull
    private Informationsobjekt avserInformationsobjekt;

    public Uppgiftsdata( @NonNull String informationsobjektsId, int informationsobjektsVersion,
                         @NonNull Informationsobjekt avserInformationsobjekt )
    {
        this.informationsobjektsId = Objects.requireNonNull( informationsobjektsId, "informationsobjektsId can't be " +
                "null" );
        if( informationsobjektsVersion < 1 )
        {
            throw new IllegalArgumentException( "informationsobjektsVersion can't be less than 1" );
        }
        this.informationsobjektsVersion = informationsobjektsVersion;
        this.avserInformationsobjekt = Objects.requireNonNull( avserInformationsobjekt, "avserInformationsobjekt " +
                "can't be null" );
    }
}
