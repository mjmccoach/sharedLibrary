package com.projectpokemon.sharedLibrary.audit;

import com.projectpokemon.sharedLibrary.audit.trainer.CreateTrainerAuditEvent;
import com.projectpokemon.sharedLibrary.audit.trainer.DeactivateTrainerAuditEvent;
import com.projectpokemon.sharedLibrary.audit.trainer.UpdateTrainerAuditEvent;

public enum AuditEventType {

    //Trainer
    CREATE_TRAINER_AUDIT_EVENT(CreateTrainerAuditEvent.class),
    UPDATE_TRAINER_AUDIT_EVENT(UpdateTrainerAuditEvent.class),
    DEACTIVATE_TRAINER_AUDIT_EVENT(DeactivateTrainerAuditEvent.class);

    AuditEventType(Class<?> clazz) {
    }

}
