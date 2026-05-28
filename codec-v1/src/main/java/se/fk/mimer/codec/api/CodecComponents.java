package se.fk.mimer.codec.api;

import lombok.Value;
import se.fk.mimer.codec.jsonld.extract.PayloadInspector;

@Value
public class CodecComponents
{
    Codec codec;
    PayloadInspector inspector;
}
