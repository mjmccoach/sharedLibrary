package com.projectpokemon.sharedLibrary.audit;

import com.projectpokemon.sharedLibrary.audit.trainer.CreateTrainerAuditEvent;

public enum AuditEventType {

    CREATE_TRAINER_AUDIT_EVENT(CreateTrainerAuditEvent.class);

    AuditEventType(Class<?> clazz) {
    }

}
