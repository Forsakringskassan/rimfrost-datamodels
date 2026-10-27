package se.fk.mimer.datamodel.handlaggning.uppgift.processbeskrivning;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.handlaggning.Handlaggningsspecifikation;

import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import java.util.List;

@Jacksonized
@Getter
@Setter
@Builder
public class AbstraktProcessbeskrivning implements DataModel
{
    private String id;
    private String bpmnUrl;
    private String namn;
    private String beskrivning;
    private List<Handlaggningsspecifikation> avserHandlaggningsspecifikation;
    private List<Aktivitet> harAktiviteter;

    public AbstraktProcessbeskrivning(String id, String bpmnUrl, String namn, String beskrivning, List<Handlaggningsspecifikation> avserHandlaggningsspecifikation, List<Aktivitet> harAktiviteter)
    {
        this.id = Objects.requireNonNull(id, "id can't be null");
        if(id.isBlank())
        {
            throw new IllegalArgumentException("id can't be blank");
        }
        this.bpmnUrl = Objects.requireNonNull(bpmnUrl, "bpmnUrl can't be null");
        if(bpmnUrl.isBlank())
        {
            throw new IllegalArgumentException("bpmnUrl can't be blank");
        }
        this.namn = Objects.requireNonNull(namn, "namn can't be null");
        if(namn.isBlank())
        {
            throw new IllegalArgumentException("namn can't be blank");
        }
        this.beskrivning = Objects.requireNonNull(beskrivning, "beskrivning can't be null");
        this.avserHandlaggningsspecifikation = Objects.requireNonNull( avserHandlaggningsspecifikation, "avserHandlaggningsspecifikation can't be null");
        if(avserHandlaggningsspecifikation.isEmpty())
        {
            throw new IllegalArgumentException("avserHandlaggningsspecifikation can't be blank");
        }
        this.harAktiviteter = harAktiviteter;
    }

    public boolean addAktivitet( String aktivitetId, String namn, String beskrivning )
    {
        try
        {
            harAktiviteter.add( Aktivitet.builder()
                    .aktivitetID( aktivitetId )
                    .namn( namn )
                    .beskrivning( beskrivning )
                    .build() );
            return true;
        }
        catch( Exception e )
        {
            throw new RuntimeException( e );
        }
    }

    public boolean removeAktivitet( String aktivitetId )
    {
        Optional<Aktivitet> toRemove = harAktiviteter.stream()
                .filter( a -> a.getAktivitetID().equals( aktivitetId ) )
                .findFirst();
        if( toRemove.isPresent() )
        {
            harAktiviteter.remove( toRemove.get() );
            return true;
        }
        return false;
    }

    public Collection<Aktivitet> getHarAktiviteter()
    {
        return List.copyOf( harAktiviteter );
    }
}
