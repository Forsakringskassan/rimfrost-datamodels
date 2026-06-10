package se.fk.mimer.datamodel.handlaggning.uppgift;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.handlaggning.uppgift.regelutfall.Regelutfallstyp;

import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Objects;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Uppgift extends Basuppgift
{
    private UUID id;
    private int version;
    private ZonedDateTime planeradTillTS;
    private ZonedDateTime utfordTS;
    private Uppgiftsstatustyp uppgiftsstatus;
    private FSSAInformationstyp fssaInfo;
    private Uppgiftsspecifikation avserUppgiftsspecifikation;
    private String aktivitetId;
    private List<Uppgiftsdata> underlag;
    private List<Uppgiftsdata> resultat;
    private Regelutfall utfall;

    public Uppgift( UUID id, int version, ZonedDateTime planeradTillTS, ZonedDateTime utfordTS,
                    Uppgiftsstatustyp uppgiftsstatus,
                    FSSAInformationstyp fssaInfo, Uppgiftsspecifikation avserUppgiftsspecifikation,
                    String aktivitetId, List<Uppgiftsdata> underlag, List<Uppgiftsdata> resultat, Regelutfall utfall )
    {
        this.id = Objects.requireNonNull( id, "id can't be null" );
        this.version = version;
        if(version < 1)
        {
            throw new IllegalArgumentException("version can't be less than 1");
        }
        this.planeradTillTS = Objects.requireNonNull( planeradTillTS, "planeradTillTS can't be null" );
        this.utfordTS = utfordTS;
        this.uppgiftsstatus = Objects.requireNonNull( uppgiftsstatus, "uppgiftsstatus can't be null" );
        this.fssaInfo = Objects.requireNonNull( fssaInfo, "fssaInfo can't be null" );
        this.avserUppgiftsspecifikation = Objects.requireNonNull( avserUppgiftsspecifikation,
                "avserUppgiftsspecifikation can't be null" );
        this.aktivitetId = aktivitetId;
        this.underlag = underlag;
        this.resultat = resultat;
        this.utfall = utfall;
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
        if( getUtfall().isPresent() )
        {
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
