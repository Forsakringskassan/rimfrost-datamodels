package se.fk.mimer.datamodel.inkomst.ersattning;
import se.fk.mimer.datamodel.DataModel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.inkomst.anstallning.Anstallning;

import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Jacksonized
@Getter
@Setter
@Builder
public class SpecificeradErsattningsperiod implements DataModel
{
    private UUID id;
    private int version;
    private ZonedDateTime from;
    private ZonedDateTime tom;
    private Double ersattningsSummaForPeriod;
    private UtbetaldAllmanErsattning gallerForUtbetaldAllmanErsattning;
    private Anstallning gallerForAnstallning;

    public SpecificeradErsattningsperiod(UUID id, int version, ZonedDateTime from, ZonedDateTime tom, Double ersattningsSummaForPeriod, UtbetaldAllmanErsattning gallerForUtbetaldAllmanErsattning, Anstallning gallerForAnstallning)
    {
      this.id = Objects.requireNonNull(id, "id can't be null");
      this.version = version;
      this.from = Objects.requireNonNull(from, "from can't be null");
      this.tom = tom;
      this.ersattningsSummaForPeriod = Objects.requireNonNull(ersattningsSummaForPeriod, "ersattningsSummaForPeriod can't be null");
      this.gallerForUtbetaldAllmanErsattning = gallerForUtbetaldAllmanErsattning;
      this.gallerForAnstallning = gallerForAnstallning;
    }

    public Optional<ZonedDateTime> getTom()
    {
        return Optional.ofNullable( tom );
    }
    public Optional<UtbetaldAllmanErsattning> getGallerForUtbetaldAllmanErsattning()
    {
        return Optional.ofNullable( gallerForUtbetaldAllmanErsattning );
    }
    public Optional<Anstallning> getGallerForAnstallning()
    {
        return Optional.ofNullable( gallerForAnstallning );
    }
}
