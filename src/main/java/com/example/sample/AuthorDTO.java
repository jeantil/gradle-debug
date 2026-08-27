package com.example.sample;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = NormalAuthorDTO.class, name = "NORMAL"),
        @JsonSubTypes.Type(value = AdminAuthorDTO.class, name = "Admin"),
        @JsonSubTypes.Type(value = SystemAuthorDTO.class, name = "SYSTEM")
})
public sealed class AuthorDTO {
}

final class NormalAuthorDTO extends AuthorDTO {
    private final String id;

    NormalAuthorDTO(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

final class AdminAuthorDTO extends AuthorDTO {

    private final String id;

    AdminAuthorDTO(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

final class SystemAuthorDTO extends AuthorDTO {

}
