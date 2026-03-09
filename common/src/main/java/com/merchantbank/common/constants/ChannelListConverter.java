package com.merchantbank.common.constants;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Converter
public class ChannelListConverter implements AttributeConverter<List<Channel>, String> {


    @Override
    public String convertToDatabaseColumn(List<Channel> channels) {
        if(channels == null || channels.isEmpty()) return "";

        return channels.stream()
                .map(Enum::name)
                .collect(Collectors.joining());

    }

    @Override
    public List<Channel> convertToEntityAttribute(String value) {
        if(value == null || value.isEmpty()) return new ArrayList<>();

        return Arrays.stream(value.split(","))
                .map(Channel::valueOf)
                .collect(Collectors.toList());
    }
}
