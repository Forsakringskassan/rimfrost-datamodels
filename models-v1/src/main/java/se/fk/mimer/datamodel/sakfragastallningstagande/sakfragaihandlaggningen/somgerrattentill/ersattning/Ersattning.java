package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.Beloppstyp;
import se.fk.mimer.datamodel.Berakningsgrunder;

import java.util.ArrayList;
import java.util.Objects;
import java.util.List;
import java.util.UUID;
import java.util.Collection;
import java.util.Optional;



@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Ersattning extends SakfragaIHandlaggningen
{

    private Double ersattningsBelopp;
    private Beloppstyp beloppsTyp;
    private Periodisering periodisering;
    private int omfattningProcent;
    private List<Ersattning> samordnasMedErsattningar;
    private List<Berakningsgrund> berakningsgrunder;

    public Ersattning(Double ersattningsBelopp, Beloppstyp beloppsTyp, Periodisering periodisering, int omfattningProcent, List<Ersattning> samordnasMedErsattningar, List<Berakningsgrund> berakningsgrunder)
    {
        this.ersattningsBelopp = Objects.requireNonNull(ersattningsBelopp, "ersattningsBelopp can't be null");
        this.beloppsTyp = Objects.requireNonNull(beloppsTyp, "beloppsTyp can't be null");
        this.periodisering = Objects.requireNonNull(periodisering, "periodisering can't be null");
        this.omfattningProcent = omfattningProcent;
        this.samordnasMedErsattningar = Objects.requireNonNull(samordnasMedErsattningar, "samordnasMedErsattningar can't be null");
        this.berakningsgrunder = Objects.requireNonNull(berakningsgrunder, "berakningsgrunder can't be null");
    }

    public void addBerakningsgrund( UUID id, Berakningsgrunder berakningsgrund )
    {
        if( berakningsgrunder == null )
        {
            berakningsgrunder = new ArrayList<>();
        }
        Berakningsgrund nyGrund = Berakningsgrund.builder()
                .id(id)
                .version( 1 )
                .berakningsgrunder( berakningsgrund )
                .build();
        berakningsgrunder.add( nyGrund );
    }

    public boolean removeBerakningsgrund( UUID id )
    {
        if( berakningsgrunder == null || berakningsgrunder.isEmpty()  )
        {
            return false;
        }
        Optional<Berakningsgrund> toRemove = berakningsgrunder.stream()
                .filter( b -> b.getId().equals( id ) )
                .findFirst();
        if( toRemove.isPresent() )
        {
            berakningsgrunder.remove( toRemove.get() );
            return true;
        }
        return false;
    }

    public Collection<Berakningsgrund> getBerakningsgrunder()
    {
        return List.copyOf( berakningsgrunder );
    }
}
