package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Beloppstyper;
import se.fk.mimer.datamodel.referensdata.formansspecifik.ersattning.Berakningsgrunder;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;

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
    private Beloppstyper beloppsTyp;
    private Periodisering periodisering;
    private int omfattningProcent;
    private List<Ersattning> samordnasMedErsattningar;
    private List<Berakningsgrunder> berakningsgrund;

    public Ersattning(Double ersattningsBelopp, Beloppstyper beloppsTyp, Periodisering periodisering, int omfattningProcent, List<Ersattning> samordnasMedErsattningar, List<Berakningsgrunder> berakningsgrund )
    {
        this.ersattningsBelopp = Objects.requireNonNull(ersattningsBelopp, "ersattningsBelopp can't be null");
        this.beloppsTyp = Objects.requireNonNull(beloppsTyp, "beloppsTyp can't be null");
        this.periodisering = Objects.requireNonNull(periodisering, "periodisering can't be null");
        this.omfattningProcent = omfattningProcent;
        this.samordnasMedErsattningar = Objects.requireNonNull(samordnasMedErsattningar, "samordnasMedErsattningar can't be null");
        this.berakningsgrund = Objects.requireNonNull( berakningsgrund, "berakningsgrunder can't be null");
    }

    public void addBerakningsgrund( Berakningsgrunder berakningsgrund )
    {
        if( this.berakningsgrund == null )
        {
            this.berakningsgrund = new ArrayList<>();
        }
        this.berakningsgrund.add( berakningsgrund );
    }

    public boolean removeBerakningsgrund( String kod )
    {
        if( berakningsgrund == null || berakningsgrund.isEmpty()  )
        {
            return false;
        }
        Optional<Berakningsgrunder> toRemove = berakningsgrund.stream()
                .filter( b -> b.getKod().equals( kod ) )
                .findFirst();
        if( toRemove.isPresent() )
        {
            berakningsgrund.remove( toRemove.get() );
            return true;
        }
        return false;
    }

    public Collection<Berakningsgrunder> getBerakningsgrund()
    {
        return List.copyOf( berakningsgrund );
    }
}
