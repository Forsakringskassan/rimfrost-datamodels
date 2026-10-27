package se.fk.mimer.datamodel.person.adress;
import se.fk.mimer.datamodel.DataModel;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.Objects;

@Jacksonized
@Getter
@Setter
@SuperBuilder
public class Folkbokforingsadress extends Adress
{
    private String careOf;
    private String utdelningsadress1;
    private String utdelningsadress2;
    private String postnummer;
    private String postort;

    public Folkbokforingsadress(String careOf, String utdelningsadress1, String utdelningsadress2, String postnummer, String postort)
    {
        this.careOf = careOf;
        this.utdelningsadress1 = Objects.requireNonNull(utdelningsadress1, "utdelningsadress1 can't be null");
        if(utdelningsadress1.isBlank())
        {
            throw new IllegalArgumentException("utdelningsadress1 can't be blank");
        }
        this.utdelningsadress2 = Objects.requireNonNull(utdelningsadress2, "utdelningsadress2 can't be null");
        if(utdelningsadress2.isBlank())
        {
            throw new IllegalArgumentException("utdelningsadress2 can't be blank");
        }
        this.postnummer = Objects.requireNonNull(postnummer, "postnummer can't be null");
        if(postnummer.isBlank())
        {
            throw new IllegalArgumentException("postnummer can't be blank");
        }
        this.postort = Objects.requireNonNull(postort, "postort can't be null");
        if(postort.isBlank())
        {
            throw new IllegalArgumentException("postort can't be blank");
        }
    }
}
