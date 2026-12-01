package com.technehq.boot.jackson;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.technehq.boot.constants.TechneConstants;
import org.springframework.boot.jackson.JacksonComponent;
import tools.jackson.databind.ext.javatime.ser.InstantSerializerBase;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

/**
 * TechneInstantSerializer
 *
 * @author 七濑武【Nanase Takeshi】
 */
@JacksonComponent
public class TechneInstantSerializer extends InstantSerializerBase<Instant> {

    /**
     * 实例
     */
    public static final TechneInstantSerializer INSTANCE = new TechneInstantSerializer();

    /**
     * 构造方法
     */
    protected TechneInstantSerializer() {
        super(Instant.class, Instant::toEpochMilli, Instant::getEpochSecond, Instant::getNano, TechneConstants.INSTANT_FORMATTER);
    }

    /**
     * 构造方法
     *
     * @param base         base
     * @param useTimestamp useTimestamp
     * @param formatter    formatter
     * @param shape        shape
     */
    protected TechneInstantSerializer(TechneInstantSerializer base, DateTimeFormatter formatter, Boolean useTimestamp, JsonFormat.Shape shape) {
        super(base, formatter, useTimestamp, base._useNanoseconds, shape);
    }

    @Override
    protected InstantSerializerBase<Instant> withFormat(DateTimeFormatter formatter, Boolean useTimestamp, JsonFormat.Shape shape) {
        return new TechneInstantSerializer(this, formatter, useTimestamp, shape);
    }

}
