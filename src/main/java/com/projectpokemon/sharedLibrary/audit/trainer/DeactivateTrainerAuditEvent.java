package com.projectpokemon.sharedLibrary.audit.trainer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class DeactivateTrainerAuditEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
}
