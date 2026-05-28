package se.fk.mimer.datamodel.yrkande;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.jackson.Jacksonized;
import se.fk.mimer.datamodel.referensdata.yrkande.YrkandeStatus;

import java.util.UUID;

@Jacksonized
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Yrkandestatus
{
    @NotNull
    private UUID id;
    @NotNull
    private int version;
    @NotNull
    private YrkandeStatus status;
}
