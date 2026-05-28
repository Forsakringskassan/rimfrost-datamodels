package se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.Periodisering;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.Beloppstyp;
import se.fk.mimer.datamodel.Berakningsgrunder;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Ersattning extends SakfragaIHandlaggningen
{

    @NotNull
    private Double ersattningsBelopp;
    @NotNull
    private Beloppstyp beloppsTyp;
    @NotNull
    private Periodisering periodisering;
    @NotNull
    private int omfattningProcent;
    @NotNull
    private List<Ersattning> samordnasMedErsattningar;
    @NotNull
    private List<Berakningsgrund> berakningsgrunder;

    public void addBerakningsgrund( Berakningsgrunder berakningsgrund )
    {
        Berakningsgrund nyGrund = Berakningsgrund.builder().berakningsgrunder( berakningsgrund ).build();
        berakningsgrunder.add( nyGrund );
    }

    public boolean removeBerakningsgrund( UUID id )
    {
        if( berakningsgrunder.isEmpty() )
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
