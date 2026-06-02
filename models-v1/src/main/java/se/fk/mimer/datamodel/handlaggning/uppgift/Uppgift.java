package se.fk.mimer.datamodel.handlaggning.uppgift;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.handlaggning.uppgift.regelutfall.Regelutfallstyp;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Uppgift extends Basuppgift
{
    private ZonedDateTime planeradTillTS;
    private ZonedDateTime utfordTS;
    private Uppgiftsstatustyp uppgiftsstatus;
    private FSSAInformationstyp fssaInfo;
    private Uppgiftsspecifikation avserUppgiftsspecifikation;
    private String aktivitetId;
    @Setter( AccessLevel.NONE )
    @JsonProperty( access = JsonProperty.Access.READ_ONLY)
    private final List<Uppgiftsdata> underlag = new ArrayList<>();
    @Setter( AccessLevel.NONE )
    @JsonProperty( access = JsonProperty.Access.READ_ONLY)
    private final List<Uppgiftsdata> resultat = new ArrayList<>();
    @Setter( AccessLevel.NONE )
    @JsonProperty( access = JsonProperty.Access.READ_ONLY)
    private Regelutfall utfall;

    public Uppgift(ZonedDateTime planeradTillTS, Uppgiftsstatustyp uppgiftsstatus, FSSAInformationstyp fssaInfo, Uppgiftsspecifikation avserUppgiftsspecifikation)
    {
        this.planeradTillTS = Objects.requireNonNull(planeradTillTS, "planeradTillTS can't be null");
        this.uppgiftsstatus = Objects.requireNonNull(uppgiftsstatus, "uppgiftsstatus can't be null");
        this.fssaInfo = Objects.requireNonNull(fssaInfo, "fssaInfo can't be null");
        this.avserUppgiftsspecifikation = Objects.requireNonNull(avserUppgiftsspecifikation, "avserUppgiftsspecifikation can't be null");
    }

    public Optional<ZonedDateTime> getUtfordTS()
    {
        return Optional.ofNullable( utfordTS );
    }

    public Optional<Regelutfall> getUtfall()
    {
        return Optional.ofNullable( utfall );
    }

    public Optional<String> getAktivitetID()
    {
        return Optional.ofNullable( aktivitetId );
    }

    public boolean addUnderlag( String infoObjId, int infoObjVer, Informationsobjekt infoObj )
    {
        try
        {
            underlag.add( createUppgiftsdata( infoObjId, infoObjVer, infoObj ) );
            return true;
        }
        catch( Exception e )
        {
            throw new RuntimeException( e );
        }
    }

    public boolean addResultat( String infoObjId, int infoObjVer, Informationsobjekt infoObj )
    {
        try
        {
            resultat.add( createUppgiftsdata( infoObjId, infoObjVer, infoObj ) );
            return true;
        }
        catch( Exception e )
        {
            throw new RuntimeException( e );
        }
    }

    public boolean addUtfall( Regelutfallstyp regelutfallstyp )
    {
        if( getUtfall().isPresent() )
        {
            throw new RuntimeException( "Ett utfall för denna uppgift existerar redan. Ersätt eller ta bort den gamla" +
                    " innan en ny skapas." );
        }
        try
        {
            this.utfall = createRegelutfall( regelutfallstyp );
            return true;
        }
        catch( Exception e )
        {
            throw new RuntimeException( e );
        }
    }

    public void updateUtfall( Regelutfallstyp regelutfallstyp )
    {
        this.utfall = createRegelutfall( regelutfallstyp );
    }

    public void removeUtfall()
    {
        if( getUtfall().isPresent() ){
            this.utfall = null;
        }
    }

    public boolean removeUnderlag( String infoObjId )
    {
        Optional<Uppgiftsdata> toRemove = findUppgiftsdata( underlag, infoObjId );
        if( toRemove.isPresent() )
        {
            underlag.remove( toRemove.get() );
            return true;
        }
        return false;
    }

    public boolean removeResultat( String infoObjId )
    {
        Optional<Uppgiftsdata> toRemove = findUppgiftsdata( resultat, infoObjId );
        if( toRemove.isPresent() )
        {
            resultat.remove( toRemove.get() );
            return true;
        }
        return false;
    }

    public Collection<Uppgiftsdata> getUnderlag()
    {
        return List.copyOf( underlag );
    }

    public Collection<Uppgiftsdata> getResultat()
    {
        return List.copyOf( resultat );
    }

    private Optional<Uppgiftsdata> findUppgiftsdata( Collection<Uppgiftsdata> collection, String infoObjId )
    {
        return collection.stream()
                .filter( u -> u.getInformationsobjektsId().equals( infoObjId ) )
                .findFirst();
    }

    private Uppgiftsdata createUppgiftsdata( String infoObjId, int infoObjVer, Informationsobjekt infoObj )
    {
        return Uppgiftsdata.builder()
                .informationsobjektsId( infoObjId )
                .informationsobjektsVersion( infoObjVer )
                .avserInformationsobjekt( infoObj )
                .build();
    }

    private Regelutfall createRegelutfall( Regelutfallstyp regelutfallstyp )
    {
        return Regelutfall.builder()
                .typ( regelutfallstyp )
                .build();
    }
}
