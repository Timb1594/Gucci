package org.gucci.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Country {
    INDIA ("India") ,
    US ("United States"),
    CANADA ("Canada"),
    AUSTRALIA ("Australia"),
    ISRAEL ("Israel"),
    NEW_ZEALAND ("New Zealand"),
    SINGAPORE ("Singapore");

    private final String country;
}
