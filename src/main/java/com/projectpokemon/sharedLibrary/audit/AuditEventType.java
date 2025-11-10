package com.projectpokemon.sharedLibrary.audit;

import com.projectpokemon.sharedLibrary.audit.trainer.CreateTrainerAuditEvent;
import com.projectpokemon.sharedLibrary.audit.trainer.DeleteTrainerAuditEvent;
import com.projectpokemon.sharedLibrary.audit.trainer.UpdateTrainerAuditEvent;

public enum AuditEventType {

    //Trainer
    CREATE_TRAINER_AUDIT_EVENT(CreateTrainerAuditEvent.class),
    UPDATE_TRAINER_AUDIT_EVENT(UpdateTrainerAuditEvent.class),
    DELETE_TRAINER_AUDIT_EVENT(DeleteTrainerAuditEvent.class);

    AuditEventType(Class<?> clazz) {
    }

}
