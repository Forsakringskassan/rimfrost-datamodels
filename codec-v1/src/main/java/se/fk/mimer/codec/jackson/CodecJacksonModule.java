package se.fk.mimer.codec.jackson;

import com.fasterxml.jackson.databind.module.SimpleModule;
import se.fk.mimer.codec.jackson.polymorphism.JsonLdDeserializerModifier;
import se.fk.mimer.codec.jackson.polymorphism.VariantInjectingSerializerModifier;
import se.fk.mimer.codec.registry.TypeRegistry;
import se.fk.mimer.codec.registry.VariantRegistry;
import se.fk.mimer.datamodel.handlaggning.uppgift.Basuppgift;
import se.fk.mimer.datamodel.inkomst.Inkomst;
import se.fk.mimer.datamodel.inkomst.anstallning.Anstallning;
import se.fk.mimer.datamodel.person.adress.Adress;
import se.fk.mimer.datamodel.regel.Lagrum;
import se.fk.mimer.datamodel.sakfragastallningstagande.SakfragaStallningstagande;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.SakfragaIHandlaggningen;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagandeIHandlaggningen;

import java.io.Serial;
import java.util.Set;

public class CodecJacksonModule extends SimpleModule
{
    @Serial
    private static final long serialVersionUID = 1L;

    private final transient VariantRegistry variantRegistry;
    private final transient TypeRegistry typeRegistry;

    public CodecJacksonModule( VariantRegistry variantRegistry, TypeRegistry typeRegistry )
    {
        super( "codec-v1-variant-module" );
        this.variantRegistry = variantRegistry;
        this.typeRegistry = typeRegistry;
    }

    @Override
    public void setupModule( SetupContext context )
    {
        super.setupModule( context );

        // Encode: injicerar variant-fält för polymorfa typer
        context.addBeanSerializerModifier(
                new VariantInjectingSerializerModifier(
                        variantRegistry,
                        Set.of( Anstallning.class, SakfragaStallningstagande.class, Inkomst.class, Adress.class,
                                SakfragaIHandlaggningen.class, Basuppgift.class, Lagrum.class,
                                StallningstagandeIHandlaggningen.class )
                )
        );

        // Decode: hanterar @type-fältet för registrerade klasser
        context.addBeanDeserializerModifier(
                new JsonLdDeserializerModifier( typeRegistry )
        );
    }
}
