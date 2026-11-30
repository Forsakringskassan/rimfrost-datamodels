package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning;

import lombok.Getter;
import lombok.NonNull;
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
import java.util.Optional;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Ersattning extends SakfragaIHandlaggningen
{
    @NonNull
    private Double ersattningsBelopp;
    @NonNull
    private Beloppstyper beloppsTyp;
    @NonNull
    private Periodisering periodisering;
    private int omfattningProcent;
    @NonNull
    private List<Ersattning> samordnasMedErsattningar;
    private List<Berakningsgrunder> berakningsgrund;

    public Ersattning( @NonNull Double ersattningsBelopp, @NonNull Beloppstyper beloppsTyp,
                       @NonNull Periodisering periodisering, int omfattningProcent,
                       @NonNull List<Ersattning> samordnasMedErsattningar,
                       List<Berakningsgrunder> berakningsgrund )
    {
        this.ersattningsBelopp = Objects.requireNonNull( ersattningsBelopp, "ersattningsBelopp can't be null" );
        this.beloppsTyp = Objects.requireNonNull( beloppsTyp, "beloppsTyp can't be null" );
        this.periodisering = Objects.requireNonNull( periodisering, "periodisering can't be null" );
        this.omfattningProcent = omfattningProcent;
        this.samordnasMedErsattningar = Objects.requireNonNull( samordnasMedErsattningar, "samordnasMedErsattningar " +
                "can't be null" );
        this.berakningsgrund = berakningsgrund;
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
        if( berakningsgrund == null || berakningsgrund.isEmpty() )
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
}
